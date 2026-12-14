<div align="center">

<img src="docs/banner.png" alt="YoutubeDownloader Android Banner" width="100%" />

<br />
<br />

<img src="docs/icon.png" alt="YoutubeDownloader App Icon" width="110" />

# YoutubeDownloader — Android Edition

**Fast, clean, Material 3 YouTube video, playlist, channel & audio downloader for Android 9+ (API 28+)**  
*Ported and crafted for mobile from the desktop YoutubeDownloader workflow.*

<p>
  <img src="https://img.shields.io/badge/Android-9.0%2B%20(API%2028%2B)-3DDC84?style=for-the-badge&logo=android&logoColor=white" alt="Android 9+" />
  <img src="https://img.shields.io/badge/Kotlin-2.1.20-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white" alt="Kotlin" />
  <img src="https://img.shields.io/badge/Jetpack%20Compose-Material%203-4285F4?style=for-the-badge&logo=jetpackcompose&logoColor=white" alt="Jetpack Compose" />
  <img src="https://img.shields.io/badge/Made%20By-mexxz-F9A825?style=for-the-badge" alt="designed and madeby mexxz" />
</p>

<p>
  <a href="https://github.com/mexxz-01/YoutubeDownloader-Android/releases/latest">
    <img src="https://img.shields.io/badge/Download-Signed%20APK%20v1.0.0-FF3358?style=for-the-badge&logo=android&logoColor=white" alt="Download APK" />
  </a>
</p>

> **`designed and madeby mexxz`**

</div>

---

## ✨ Key Features

| Feature | Details |
| :--- | :--- |
| 🎯 **Flexible Input** | Paste single video links, Shorts, Playlists, Channels (`@handle`), plain search keywords, or multi-line batch queries |
| 📲 **Android Share Sheet** | Tap **Share → YoutubeDownloader** directly inside the YouTube app or mobile browser |
| 🎞️ **Adaptive & Muxed Formats** | Download **MP4** (`H.264 + AAC`), **WEBM** (`VP9 + Opus`), **M4A** audio, or **WEBM/Opus** audio |
| ⚙️ **Built-in Native Muxer** | Uses Android's native `MediaExtractor` + `MediaMuxer` (API 28+) to merge HD/4K adaptive video + audio on-device with zero bloated binaries |
| 📋 **Playlist & Batch Selection** | Select/deselect individual items from playlists, channels, or search results and apply a preferred container + max quality cap |
| 🔔 **Background Queue** | Configurable parallel download limit (`1–5`), live progress notification via Foreground Service, pause/cancel/retry, and instant Open/Share |
| 🏷️ **Templates & Subtitles** | Customizable filename templates (`$title`, `$author`, `$id`, `$uploadDate`, `$numc`), duplicate skipping, and optional subtitle sidecars |
| 🔐 **Optional YouTube Auth** | Built-in WebView cookie session manager for age-restricted or member-only media |
| 🎨 **Material 3 Theme** | Charcoal & Amber Gold dark/light/system themes with a custom adaptive vector icon and persistent `designed and madeby mexxz` watermark |

---

## 📱 Compatibility & Storage

- **Minimum Android Version:** **Android 9.0 Pie (API 28)** through **Android 15+ (API 35+)**
- **Output Directory:** `Downloads/YoutubeDownloader/`
  - **Android 10+ (API 29+):** Saved natively via `MediaStore.Downloads` (no legacy storage permission required)
  - **Android 9 (API 28):** Saved directly to public `Downloads/YoutubeDownloader` and indexed via `MediaScannerConnection`

---

## 🎨 Custom App Icon

Designed specifically for this release using a dark studio squircle (`#12141B` → `#28221D`), amber orbital ring (`#FBBF24`), crimson media badge (`#FF3358`), and white download chevron — packaged both as an Android Adaptive Vector Icon (`mipmap-anydpi-v26`) and high-resolution raster assets (`docs/icon.png`).

---

## 📦 Installation (APK)

1. Download the latest signed APK from [**Releases**](https://github.com/mexxz-01/YoutubeDownloader-Android/releases/latest).
2. Open the `.apk` file on your Android 9+ device and allow **Install unknown apps** if prompted.
3. Grant notification permission (Android 13+) or storage permission (Android 9) when requested.

---

## 🛠️ Build From Source

```bash
git clone https://github.com/mexxz-01/YoutubeDownloader-Android.git
cd YoutubeDownloader-Android
./gradlew assembleRelease
```

The signed APK is generated at:
`app/build/outputs/apk/release/app-release.apk`

---

## 🧩 Tech Stack

- **Language & UI:** Kotlin, Jetpack Compose, Material 3, Coil
- **Extraction:** NewPipeExtractor (`v0.27.1`) + OkHttp 4
- **Media Processing:** Native Android `MediaExtractor` & `MediaMuxer` + `MediaStore`
- **Minimum SDK:** `28` (Android 9.0) · **Target SDK:** `35` · **Compile SDK:** `36`

---

<div align="center">

### `designed and madeby mexxz`

`#Android` `#AndroidApp` `#Android9Plus` `#YouTubeDownloader` `#VideoDownloader` `#AudioDownloader` `#Kotlin` `#JetpackCompose` `#Material3` `#OpenSource` `#NewPipeExtractor` `#MobileApp` `#APK` `#mexxz`

</div>
