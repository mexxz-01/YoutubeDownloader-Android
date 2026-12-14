package com.mexxz.youtubedownloader.core

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.schabi.newpipe.extractor.Image
import org.schabi.newpipe.extractor.InfoItem
import org.schabi.newpipe.extractor.ListExtractor
import org.schabi.newpipe.extractor.ServiceList
import org.schabi.newpipe.extractor.channel.ChannelInfo
import org.schabi.newpipe.extractor.channel.tabs.ChannelTabInfo
import org.schabi.newpipe.extractor.linkhandler.LinkHandlerFactory
import org.schabi.newpipe.extractor.playlist.PlaylistInfo
import org.schabi.newpipe.extractor.search.SearchInfo
import org.schabi.newpipe.extractor.stream.StreamInfo
import org.schabi.newpipe.extractor.stream.StreamInfoItem

object QueryResolver {

    fun extractIncomingQuery(sharedText: String): String {
        val trimmed = sharedText.trim()
        val ytUrl = Regex("""https?://(?:www\.|m\.|music\.)?(?:youtube\.com|youtu\.be)/\S+""", RegexOption.IGNORE_CASE)
            .find(trimmed)
            ?.value
            ?.trimEnd(',', '.', ')', ']', '"', '\'')
        if (!ytUrl.isNullOrBlank()) return ytUrl

        val anyUrl = Regex("""https?://\S+""", RegexOption.IGNORE_CASE)
            .find(trimmed)
            ?.value
            ?.trimEnd(',', '.', ')', ']', '"', '\'')
        return if (!anyUrl.isNullOrBlank()) anyUrl else trimmed
    }

    suspend fun resolve(rawQuery: String): QueryResult = withContext(Dispatchers.IO) {
        val lines = rawQuery
            .lines()
            .map { it.trim() }
            .filter { it.isNotEmpty() }

        require(lines.isNotEmpty()) { "Enter a YouTube URL or search query." }

        if (lines.size == 1) {
            return@withContext resolveSingleQuery(lines.first())
        }

        val aggregatedVideos = mutableListOf<VideoItem>()
        val seenIds = HashSet<String>()
        for (line in lines) {
            val result = resolveSingleQuery(line)
            for (video in result.videos) {
                if (seenIds.add(video.id)) {
                    aggregatedVideos += video
                }
            }
        }
        QueryResult(
            kind = QueryResultKind.AGGREGATE,
            title = "${lines.size} queries (${aggregatedVideos.size} videos)",
            videos = aggregatedVideos
        )
    }

    private fun resolveSingleQuery(query: String): QueryResult {
        val youtube = ServiceList.YouTube
        val trimmed = query.trim()

        // Explicit "Search: ..." prefix or non-URL search term
        if (trimmed.startsWith("Search:", ignoreCase = true)) {
            val term = trimmed.substringAfter(":").trim()
            return resolveSearch(term)
        }

        val normalizedUrl = normalizeYoutubeUrl(trimmed)
        if (normalizedUrl != null) {
            // Check playlist first if URL has list= without watch or is /playlist
            if (isLikelyPlaylistUrl(normalizedUrl)) {
                return resolvePlaylist(normalizedUrl)
            }
            if (isAcceptedBy(youtube.streamLHFactory, normalizedUrl)) {
                return resolveVideo(normalizedUrl)
            }
            if (isAcceptedBy(youtube.playlistLHFactory, normalizedUrl)) {
                return resolvePlaylist(normalizedUrl)
            }
            if (isAcceptedBy(youtube.channelLHFactory, normalizedUrl)) {
                return resolveChannel(normalizedUrl)
            }
        }

        return resolveSearch(trimmed)
    }

    private fun normalizeYoutubeUrl(input: String): String? {
        if (input.startsWith("http://", ignoreCase = true) ||
            input.startsWith("https://", ignoreCase = true)
        ) {
            return input
        }
        if (input.contains("youtube.com/", ignoreCase = true) ||
            input.contains("youtu.be/", ignoreCase = true)
        ) {
            return "https://$input"
        }
        if (input.startsWith("@") && !input.contains(" ")) {
            return "https://www.youtube.com/$input"
        }
        return null
    }

    private fun isLikelyPlaylistUrl(url: String): Boolean {
        val lower = url.lowercase()
        return lower.contains("/playlist?") ||
            (lower.contains("list=") && !lower.contains("watch?v=") && !lower.contains("youtu.be/"))
    }

    private fun isAcceptedBy(factory: LinkHandlerFactory, url: String): Boolean {
        return runCatching { factory.acceptUrl(url) }.getOrDefault(false)
    }

    private fun resolveVideo(url: String): QueryResult {
        val info = StreamInfo.getInfo(ServiceList.YouTube, url)
        val item = VideoItem(
            id = info.id,
            url = info.url,
            title = info.name ?: "YouTube Video",
            author = info.uploaderName ?: "Unknown",
            durationSeconds = info.duration,
            thumbnailUrl = bestThumbnailUrl(info.thumbnails) ?: fallbackThumb(info.id),
            uploadDate = info.textualUploadDate,
            viewCount = info.viewCount
        )
        return QueryResult(
            kind = QueryResultKind.VIDEO,
            title = item.title,
            videos = listOf(item)
        )
    }

    private fun resolvePlaylist(url: String): QueryResult {
        val info = PlaylistInfo.getInfo(ServiceList.YouTube, url)
        val videos = mutableListOf<VideoItem>()
        collectStreamItems(info.relatedItems, videos)

        var nextPage = info.nextPage
        var pageGuard = 0
        while (nextPage != null && videos.size < 250 && pageGuard < 8) {
            val page: ListExtractor.InfoItemsPage<StreamInfoItem> =
                PlaylistInfo.getMoreItems(ServiceList.YouTube, url, nextPage)
            collectStreamItems(page.items, videos)
            nextPage = page.nextPage
            pageGuard++
        }

        return QueryResult(
            kind = QueryResultKind.PLAYLIST,
            title = info.name ?: "Playlist",
            videos = videos
        )
    }

    private fun resolveChannel(url: String): QueryResult {
        val info = ChannelInfo.getInfo(ServiceList.YouTube, url)
        val videos = mutableListOf<VideoItem>()
        val firstTab = info.tabs.firstOrNull()
        if (firstTab != null) {
            val tabInfo = ChannelTabInfo.getInfo(ServiceList.YouTube, firstTab)
            collectInfoItems(tabInfo.relatedItems, videos)
            var nextPage = tabInfo.nextPage
            var pageGuard = 0
            while (nextPage != null && videos.size < 150 && pageGuard < 4) {
                val page = ChannelTabInfo.getMoreItems(ServiceList.YouTube, firstTab, nextPage)
                collectInfoItems(page.items, videos)
                nextPage = page.nextPage
                pageGuard++
            }
        }
        return QueryResult(
            kind = QueryResultKind.CHANNEL,
            title = info.name ?: "Channel",
            videos = videos
        )
    }

    private fun resolveSearch(term: String): QueryResult {
        val qh = ServiceList.YouTube.searchQHFactory.fromQuery(term)
        val info = SearchInfo.getInfo(ServiceList.YouTube, qh)
        val videos = mutableListOf<VideoItem>()
        collectInfoItems(info.relatedItems, videos)
        return QueryResult(
            kind = QueryResultKind.SEARCH,
            title = "Search: $term",
            videos = videos.take(40)
        )
    }

    private fun collectStreamItems(items: List<StreamInfoItem>?, out: MutableList<VideoItem>) {
        if (items == null) return
        for (item in items) {
            out += item.toVideoItem()
        }
    }

    private fun collectInfoItems(items: List<InfoItem>?, out: MutableList<VideoItem>) {
        if (items == null) return
        for (item in items) {
            if (item is StreamInfoItem) {
                out += item.toVideoItem()
            }
        }
    }

    private fun StreamInfoItem.toVideoItem(): VideoItem {
        val vidId = extractVideoId(url)
        return VideoItem(
            id = vidId,
            url = url,
            title = name ?: "YouTube Video",
            author = uploaderName ?: "Unknown",
            durationSeconds = duration,
            thumbnailUrl = bestThumbnailUrl(thumbnails) ?: fallbackThumb(vidId),
            uploadDate = textualUploadDate,
            viewCount = viewCount
        )
    }

    private fun extractVideoId(url: String): String {
        val vParam = Regex("""[?&]v=([A-Za-z0-9_-]{6,})""").find(url)?.groupValues?.getOrNull(1)
        if (!vParam.isNullOrBlank()) return vParam
        val shortMatch = Regex("""youtu\.be/([A-Za-z0-9_-]{6,})""").find(url)?.groupValues?.getOrNull(1)
        if (!shortMatch.isNullOrBlank()) return shortMatch
        val shortsMatch = Regex("""/shorts/([A-Za-z0-9_-]{6,})""").find(url)?.groupValues?.getOrNull(1)
        if (!shortsMatch.isNullOrBlank()) return shortsMatch
        return url.hashCode().toString()
    }

    private fun bestThumbnailUrl(images: List<Image>?): String? {
        if (images.isNullOrEmpty()) return null
        return images.maxByOrNull { it.width * it.height }?.url ?: images.firstOrNull()?.url
    }

    private fun fallbackThumb(videoId: String): String? {
        return if (videoId.length in 8..20 && !videoId.startsWith("-")) {
            "https://i.ytimg.com/vi/$videoId/hqdefault.jpg"
        } else null
    }
}
