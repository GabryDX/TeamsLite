<p align="center">
  <img src="https://img.shields.io/badge/Platform-Android%2010%2B%20(API%2029--37)-3DDC84?logo=android&logoColor=white" alt="Platform Android 10+"/>
  <img src="https://img.shields.io/badge/Package-com.heronikostudios.teams-4B53BC" alt="Package ID"/>
  <img src="https://img.shields.io/badge/Version-1.0-blue" alt="Version 1.0"/>
  <img src="https://img.shields.io/badge/Kotlin-AGP%209.5.3-7F52FF?logo=kotlin&logoColor=white" alt="Kotlin"/>
</p>

# TeamsLite

**TeamsLite** is a lightweight, native Android WebView wrapper for the **Microsoft Teams web app** (`https://teams.cloud.microsoft/`), built for reliable day-to-day work use. It keeps all messaging and calling powered by Teams Web while adding native Android notifications, full-screen incoming call handling, background keep-alive, and communication audio routing.

## Key Features

- **💬 Native Message Notifications:** Observes Teams' in-page toast notifications (with `Notification` and `ServiceWorkerRegistration.showNotification` fallbacks) and mirrors them to native Android notifications in both foreground and background.
- **📞 Full-Screen Incoming Calls:** Detects incoming calls in real time and launches a native lock-screen-capable call UI (`IncomingCallActivity`) with ringtone, vibration, and **Answer / Decline** actions directly from the screen or notification shade.
- **🔔 Tap-to-Open Chat Routing:** Tapping a message notification jumps directly to the matching conversation in-page without opening an external browser or reloading the session.
- **🎙️ Native Call Audio Routing:** Automatically switches `AudioManager` to `MODE_IN_COMMUNICATION`, acquires voice-communication audio focus, and routes call audio cleanly when a call connects.
- **🔙 In-Page Back Navigation:** Intercepts the Android back gesture/button inside a conversation to trigger Teams' in-page back navigation instead of closing the app.
- **🪟 Cleaner Mobile WebView UI:** Hides redundant in-page Teams toast banners, prevents the desktop draggable header from blocking call-toolbar controls, and removes WebView tap-highlight flashes.
- **🔋 Background Keep-Alive:** Combines a persistent foreground service (`TeamsService`) with `PARTIAL_WAKE_LOCK`, boot auto-start (`BootReceiver`), `KeepAliveWebView` (preventing Chromium timer throttling and renderer freezing), and `RENDERER_PRIORITY_IMPORTANT`.
- **🔐 WebRTC & Permission Shims:** Bridges real OS `RECORD_AUDIO` and `CAMERA` permissions into `navigator.permissions.query()`, backfills `enumerateDevices`, and automatically retries `getUserMedia` on `OverconstrainedError`.
- **🔒 In-App Navigation Containment:** Keeps all `http`/`https` navigation and Teams-host popups inside the WebView, opens external `window.open()` / `target="_blank"` links in the default mobile browser, and blocks `msteams://`, `msauth://`, and `intent:` deep links from kicking you out to other apps.

## Permissions & Privacy

TeamsLite only requests permissions required for messaging, calls, and background reliability:

- **Internet & Network State:** Loads `https://teams.cloud.microsoft/` over HTTPS (`usesCleartextTraffic="false"`).
- **Microphone & Camera:** Required for voice and video calls via WebRTC.
- **Notifications & Full-Screen Intent:** Displays native message notifications and lock-screen incoming call alerts.
- **Foreground Service, Wake Lock, Boot Completed & Battery Optimization Exemption:** Keeps the Teams WebSocket session alive in the background on a best-effort basis.

No third-party analytics, crash reporters, or ad SDKs are included.

## Security, Privacy & Transparency

- **[Security Policy](docs/SECURITY_POLICY.md):** Vulnerability reporting, supported versions, and WebView hardening details.
- **[Privacy Policy](docs/PRIVACY_POLICY.md):** Data handling overview and permission breakdown.
- **[FOSS Compliance Audit](docs/FOSS_AUDIT.md):** Audit of all dependencies, native components, and bundled assets.

## Known Limitations

- **WebView Platform Ceiling:** In-meeting screen sharing, background blur, and multi-party video layouts may be limited or unavailable inside Android WebView.
- **In-Page Output Device Picker:** The web audio output selector is disabled because Android WebView does not support `setSinkId`; call audio routing is handled natively.
- **Best-Effort Background Delivery:** Without FCM push integration, background notifications depend on keeping the WebView alive. On devices with aggressive battery management (MIUI, EMUI, ColorOS, etc.), enable **Auto-start / Background lock / Unrestricted battery**.
- **DOM Selector Dependency:** Notification capture, call detection, and back navigation rely on Teams Web DOM selectors in [`app/src/main/assets/inject.js`](app/src/main/assets/inject.js) and may need updates after Microsoft Teams Web UI changes.

## Getting Started

### Prerequisites

- **JDK 21**
- **Android SDK** (Compile SDK `37.2`, Min SDK `29`, Target SDK `37`)
- **Gradle 9.9.3** (via included Gradle Wrapper) & **AGP 9.5.3**

### Build & Install

1. **Clone this repository:**
   ```bash
   git clone https://github.com/GabryDX/TeamsLite.git
   cd TeamsLite
   ```
2. **Open in Android Studio** (or set `sdk.dir=/path/to/Android/Sdk` in `local.properties` for CLI builds).
3. **Build the APK:**
   ```bash
   ./gradlew :app:assembleDebug     # -> app/build/outputs/apk/debug/TeamsLite-v1.0-debug.apk
   ./gradlew :app:assembleRelease   # -> app/build/outputs/apk/release/TeamsLite-v1.0.apk
   ```
4. **Install on your Android device:**
   ```bash
   adb install -r app/build/outputs/apk/debug/TeamsLite-v1.0-debug.apk
   ```

On first launch, grant **Notifications, Microphone, Camera**, and **Battery Optimization exemption**, then sign in with your Microsoft Teams account.

### Signing

- If `app/release.keystore` is present locally, both `debug` and `release` builds share it so updates preserve your WebView login session.
- `app/release.keystore` is excluded in `.gitignore`. When absent, `release` falls back to debug signing.
- Credentials can be overridden via `KEYSTORE_PASSWORD`, `KEY_ALIAS`, and `KEY_PASSWORD`.

## Maintenance

If notifications, incoming call detection, or back navigation break after a Teams Web update, inspect the live WebView DOM using `chrome://inspect` (enabled in debug builds) and update the selectors in [`app/src/main/assets/inject.js`](app/src/main/assets/inject.js).

---

**Personal/work-use project.** Not an official Microsoft product.
