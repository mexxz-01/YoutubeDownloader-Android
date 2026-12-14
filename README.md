<div align="center">

<img src="docs/banner.png" alt="YoutubeDownloader Android Banner" width="100%" />

<br />
<br />

<img src="docs/icon.png" alt="YoutubeDownloader App Icon" width="112" />

# YoutubeDownloader — Android Edition

**Fast, full-screen, Material 3 YouTube video, playlist, channel & audio downloader for Android 9+ (API 28+)**  
*Animated UI, live notification panel progress, unrestricted background downloads, and direct `0/Download/ytdownlodeder` storage.*

<p>
  <img src="https://img.shields.io/badge/Version-1.4.0-38BDF8?style=for-the-badge" alt="Version 1.4.0" />
  <img src="https://img.shields.io/badge/Android-9.0%2B%20(API%2028%2B)-3DDC84?style=for-the-badge&logo=android&logoColor=white" alt="Android 9+" />
  <img src="https://img.shields.io/badge/Kotlin-2.1.20-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white" alt="Kotlin" />
  <img src="https://img.shields.io/badge/Jetpack%20Compose-Material%203-4285F4?style=for-the-badge&logo=jetpackcompose&logoColor=white" alt="Jetpack Compose" />
  <img src="https://img.shields.io/badge/MADE%20BY-MEXXZ%20%E2%9D%A4%EF%B8%8F-FF2E54?style=for-the-badge" alt="MADE BY MEXXZ ❤️" />
</p>

<p>
  <a href="https://github.com/mexxz-01/YoutubeDownloader-Android/releases/latest">
    <img src="https://img.shields.io/badge/Download-YoutubeDownloader--v1.4.0--By--Mexxz.apk-FF2E54?style=for-the-badge&logo=android&logoColor=white" alt="Download APK" />
  </a>
</p>

> ### **`MADE BY MEXXZ ❤️`**

</div>

---

## ✨ Key Features

| Feature | Details |
| :--- | :--- |
| 🎬 **Built-in MX-Style Video Player** | Fullscreen Media3 ExoPlayer with swipe brightness/volume gestures, double-tap ±10s seek, playback speed (`0.5x–2.0x`), Fit/Zoom/Stretch modes & lock controls |
| 🖥️ **Immersive Fullscreen UI** | Midnight Navy-Slate + Crimson + Sky-Cyan theme with high-contrast text, drifting aurora glow, spring animations & hidden status bar |
| 🔄 **Forced GitHub Auto-Updater** | Automatically scans GitHub Releases on startup; if a newer version exists, requires **Update Now** (downloads APK & opens installer directly) or **Exit App** |
| 🌀 **3D Obsidian + Neon Icon** | Custom 3D obsidian/crimson play-triangle & amber download emblem with smooth 60fps in-app animations and Android 12+ splash animation |
| 🔔 **Live Notification Panel Progress** | Requests notification permission and displays real-time `%`, byte progress, Cancel action, and completion tap-to-open alerts |
| 🔋 **Unrestricted Background Downloads** | Requests `REQUEST_IGNORE_BATTERY_OPTIMIZATIONS` + holds a foreground `PARTIAL_WAKE_LOCK` so long downloads never pause in the background |
| 📁 **Direct `0/Download/ytdownlodeder` Storage** | Requests storage permissions and saves directly to `0/Download/ytdownlodeder` on Android 9 through Android 15+ |
| 🎯 **Flexible Input & Share Sheet** | Video links, Shorts, Playlists, `@channel`, search keywords, multi-line batch queries, and **Share → YoutubeDownloader** |
| 🎞️ **Adaptive & Muxed Formats** | **MP4** (`H.264 + AAC`), **WEBM** (`VP9 + Opus`), **M4A**, and **WEBM/Opus** audio with native `MediaExtractor` + `MediaMuxer` |
| 📋 **Batch Queue & Settings** | Select items from playlists/channels, configure parallel downloads (`1–5`), filename templates (`$title`, `$author`, `$id`, `$uploadDate`, `$numc`), subtitles, and optional WebView YouTube Auth |

---

## 📱 Compatibility & Permissions

- **Minimum Android Version:** **Android 9.0 Pie (API 28)** through **Android 15+ (API 35+)**
- **Output Path:** `0/Download/ytdownlodeder`
- **Requested Permissions:**
  - **Notifications (`POST_NOTIFICATIONS`):** Live background progress & completion alerts in the notification panel
  - **Storage (`WRITE_EXTERNAL_STORAGE` / `READ_MEDIA_VIDEO` & `READ_MEDIA_AUDIO`):** Saving media cleanly into `0/Download/ytdownlodeder`
  - **Unrestricted Battery (`REQUEST_IGNORE_BATTERY_OPTIMIZATIONS`):** Prevents Android Doze from killing continuous background downloads

---

## 📦 Installation (APK)

1. Download the latest signed APK from [**Releases**](https://github.com/mexxz-01/YoutubeDownloader-Android/releases/latest).
2. Open the `.apk` file on your Android 9+ device and allow **Install unknown apps** if prompted.
3. Allow **Notifications**, **Storage**, and **Unrestricted Battery** when prompted (or via the quick setup pills inside the app).

---

## 🛠️ Build From Source

```bash
git clone https://github.com/mexxz-01/YoutubeDownloader-Android.git
cd YoutubeDownloader-Android
./gradlew assembleRelease
```

The signed APK is generated at:
`app/build/outputs/apk/release/YoutubeDownloader-v1.4.0-By-Mexxz.apk`

---

## 🧩 Tech Stack

- **Language & UI:** Kotlin, Jetpack Compose, Material 3, AnimatedVectorDrawable, Coil
- **Extraction & Networking:** NewPipeExtractor (`v0.27.1`) + OkHttp 4
- **Media & Background:** `MediaExtractor`, `MediaMuxer`, `MediaStore`, Foreground Service + `WakeLock`
- **Minimum SDK:** `28` (Android 9.0) · **Target SDK:** `35` · **Compile SDK:** `36`

---

<div align="center">

### `MADE BY MEXXZ ❤️`

`#Android` `#AndroidApp` `#Android9Plus` `#YouTubeDownloader` `#VideoDownloader` `#AudioDownloader` `#Kotlin` `#JetpackCompose` `#Material3` `#FullScreen` `#BackgroundDownload` `#OpenSource` `#NewPipeExtractor` `#APK` `#MEXXZ`

</div>
