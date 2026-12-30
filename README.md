# Auralis (Internal ID: Project Nova)

Premium AMOLED Glassmorphism Android Music Player built with **Kotlin**, **Jetpack Compose**, **Material 3**, **Media3 ExoPlayer**, **Room**, **DataStore**, **Hilt**, **Coil**, and native C++ **JNI/CMake** DSP scaffold.

## Modules (16)
- `:app` — MainActivity, SplashScreen, Navigation (`NovaAppShell`), Home-Screen Widget
- `:core` — AMOLED Palette, Theme, Glassmorphism Engine (`GlassSurface`, `GlassPanel`, `AmbientBackground`), Reusable Components
- `:domain` — Pure Kotlin models & repository interfaces
- `:data` — Room database (`auralis_music.db`), MediaStore scanner, M3U8 playlist codec
- `:playback` — Media3 ExoPlayer, `MediaSessionService`, lock-screen & notification controls, DataStore preferences
- `:audio-dsp` — Real Android `audiofx` (`Equalizer`, `BassBoost`, `Virtualizer`, `PresetReverb`, `LoudnessEnhancer`), 8D stereo panning oscillator, JNI C++ scaffold
- `:feature-library`, `:feature-player`, `:feature-audio-studio`, `:feature-lyrics`, `:feature-canvas`, `:feature-playlists`, `:feature-statistics`, `:feature-settings`, `:feature-home`
- `:testing` — Shared JUnit / Coroutines test rules

## How to Change the App Name
Edit a single line in `gradle.properties`:
```properties
nova.appName=Auralis
```

## How to Build the APK (Android Studio)
1. Unzip this folder and open `project-nova/` in **Android Studio** (JDK 17, Android SDK 35, NDK, and CMake `3.22.1`).
2. Click **Sync Project with Gradle Files**.
3. Run unit tests:
   ```bash
   ./gradlew testDebugUnitTest
   ```
4. Build Debug APK:
   ```bash
   ./gradlew :app:assembleDebug
   ```
   Output: `app/build/outputs/apk/debug/app-debug.apk`
5. Build Signed Release APK: Use **Build → Generate Signed Bundle / APK** in Android Studio.

## Hybrid Local + Online Search (Phase 11)
- `INTERNET` permission + `OkHttp` + `Media3 HLS / DASH` streaming support enabled.
- **Online tab:** Searches and streams open music via `AudiusMusicProvider` (pluggable `OnlineMusicProvider` interface).
- **Local tab:** Instant Room database search across songs saved on device.
