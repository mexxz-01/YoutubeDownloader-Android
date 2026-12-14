<div align="center">

<img src="docs/banner.png" alt="YoutubeDownloader Android Banner" width="100%" />

<br />
<br />

<img src="docs/icon.png" alt="YoutubeDownloader App Icon" width="112" />

# YoutubeDownloader — Android 13+ Edition

**Ultra-fast parallel YouTube video, 4K/2K, playlist, channel & audio downloader for Android 13+ (API 33+)**  
*Multi-thread chunk downloader, 100% Liquid Glass theme, Built-in MX-Style Player, and direct `0/Download/ytdownlodeder` storage.*

<p>
  <img src="https://img.shields.io/badge/Version-1.6.1-38BDF8?style=for-the-badge" alt="Version 1.6.1" />
  <img src="https://img.shields.io/badge/Android-13%2B%20(API%2033%2B)-3DDC84?style=for-the-badge&logo=android&logoColor=white" alt="Android 13+" />
  <img src="https://img.shields.io/badge/Kotlin-2.1.20-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white" alt="Kotlin" />
  <img src="https://img.shields.io/badge/Jetpack%20Compose-Material%203-4285F4?style=for-the-badge&logo=jetpackcompose&logoColor=white" alt="Jetpack Compose" />
  <img src="https://img.shields.io/badge/MADE%20BY-MEXXZ%20%E2%9D%A4%EF%B8%8F-FF2E54?style=for-the-badge" alt="MADE BY MEXXZ ❤️" />
</p>

<p>
  <a href="https://github.com/mexxz-01/YoutubeDownloader-Android/releases/latest">
    <img src="https://img.shields.io/badge/Download-YoutubeDownloader--v1.6.1--By--Mexxz.apk-FF2E54?style=for-the-badge&logo=android&logoColor=white" alt="Download APK" />
  </a>
</p>

> ### **`MADE BY MEXXZ ❤️`**

</div>

---

## ✨ Key Features

| Feature | Details |
| :--- | :--- |
| ⚡ **16-Thread Parallel Speed** | **16 concurrent HTTP Range chunk threads per stream** + simultaneous Video/Audio downloads with tuned HTTP/2 `OkHttp` connection pool for maximum bandwidth |
| 🐞 **Crash Detector & Bug Reporter** | Automatically captures uncaught crashes with exact timestamp, device specs, & stack trace, plus **Settings → Report a Bug** (attaches device details to `mehfoozalamx01@gmail.com` with blank email body) |
| 🎬 **4K (`2160p60`) & 2K (`1440p60`)** | Full support for `2160p60`, `1440p60`, `1080p60`, `720p60`, and audio (`M4A` / `OPUS`) with AV1/H.264/VP9 muxing |
| 🧊 **100% Pure Liquid Glass UI** | Selectable **System**, **Dark**, **Light**, and **Liquid Glass** (native Android 13+ GPU `RenderEffect` refraction) themes |
| 🎞️ **Built-in MX-Style Video Player** | Fullscreen Media3 ExoPlayer with swipe brightness/volume gestures, double-tap ±10s seek, playback speed (`0.5x–2.0x`), Fit/Zoom/Stretch modes & lock controls |
| 📜 **Persistent Download History** | Dedicated **History** tab tracking past downloads with quality, format, size, date & instant replay/share |
| 🔄 **Forced GitHub Auto-Updater** | Automatically scans GitHub Releases on startup & in background; notifies or prompts **Update Now** (downloads APK & opens installer directly) or **Exit App** |
| 🔔 **Live Notification Progress** | Native Android 13+ notification panel updates with live speed (`MB/s`), `%`, Cancel action, and tap-to-play alerts |
| 🔋 **Unrestricted Background Downloads** | Requests `REQUEST_IGNORE_BATTERY_OPTIMIZATIONS` + holds foreground `PARTIAL_WAKE_LOCK` so downloads never pause |
| 📁 **Direct `0/Download/ytdownlodeder` Storage** | Clean Scoped Storage (`MediaStore.Downloads`) directly into `0/Download/ytdownlodeder` on Android 13+ |
| 🎯 **Share Sheet Integration** | Tap **Share → YoutubeDownloader** in YouTube or any browser to auto-paste and open the download panel immediately |

---

## 📱 Compatibility & Permissions

- **Minimum Android Version:** **Android 13 (API 33)** through **Android 15+ (API 35+)**
- **Output Path:** `0/Download/ytdownlodeder`
- **Requested Permissions:**
  - **Notifications (`POST_NOTIFICATIONS`):** Live background progress, speed & completion alerts
  - **Media Storage (`READ_MEDIA_VIDEO` & `READ_MEDIA_AUDIO`):** Clean `MediaStore` access & built-in playback
  - **Unrestricted Battery (`REQUEST_IGNORE_BATTERY_OPTIMIZATIONS`):** Prevents Doze throttling during background transfers

---

## 📦 Installation (APK)

1. Download the latest signed APK from [**Releases**](https://github.com/mexxz-01/YoutubeDownloader-Android/releases/latest).
2. Open the `.apk` file on your Android 13+ device and allow **Install unknown apps** if prompted.
3. Grant **Notifications**, **Media**, and **Unrestricted Battery** when prompted.

---

## 🛠️ Build From Source

```bash
git clone https://github.com/mexxz-01/YoutubeDownloader-Android.git
cd YoutubeDownloader-Android
./gradlew assembleRelease
```

The signed APK is generated at:
`app/build/outputs/apk/release/YoutubeDownloader-v1.6.1-By-Mexxz.apk`

---

## 🧩 Tech Stack

- **Language & UI:** Kotlin, Jetpack Compose, Material 3, Android 13+ `RenderEffect`, Coil
- **Extraction & Networking:** NewPipeExtractor (`v0.27.1`) + Tuned OkHttp 4 Parallel Range Engine
- **Media & Background:** Media3 ExoPlayer, `MediaExtractor`, `MediaMuxer`, `MediaStore`, Foreground Service + `WakeLock`
- **Minimum SDK:** `33` (Android 13) · **Target SDK:** `35` · **Compile SDK:** `36`

---

<div align="center">

### `MADE BY MEXXZ ❤️`

</div>
