# Privacy Policy for TeamsLite

**Last Updated:** December 14, 2026  
**Developer:** HeroNikoStudios / Gabriele N.  
**Contact:** heronikostudios@gmail.com  
**Source Code:** [https://github.com/GabryDX/TeamsLite](https://github.com/GabryDX/TeamsLite)

---

## 1. Overview & Core Commitment

**TeamsLite** (`com.heronikostudios.teams`) is an open-source Android WebView wrapper for the **Microsoft Teams web app** (`https://teams.microsoft.com/`).

**TeamsLite's native shell does not collect, track, profile, store remotely, or sell any personal data, telemetry, or usage analytics.** All native features (notifications, incoming call UI, audio routing, and background keep-alive) run strictly on your device.

---

## 2. Data Handled by the Application

### 2.1 Microsoft Teams Web Session
* TeamsLite loads `https://teams.microsoft.com/` inside Android's system WebView.
* Your Microsoft account credentials, messages, files, and call media are transmitted directly between your device and Microsoft's servers under Microsoft's and your organization's privacy policies. HeroNikoStudios has no access to your credentials, messages, or calls.
* Session cookies, WebView cache, and `localStorage` are stored locally in the app's private Android sandbox.

### 2.2 In-Page Notification & Call Bridging
* The injected script (`inject.js`) observes in-page toast notifications and call controls solely to mirror message alerts to native Android notifications and trigger the native incoming-call screen.
* Message titles, previews, and caller names are passed locally over the `@JavascriptInterface` bridge to Android's `NotificationManager` and are never logged remotely or persisted outside Android's standard notification shade.

### 2.3 Downloads & File Uploads
* When you choose to upload or download files in Teams, TeamsLite uses Android's standard file chooser (`onShowFileChooser`) and system `DownloadManager` solely at your explicit action.

---

## 3. Device Permissions

TeamsLite declares only the permissions needed to run Teams Web with native notifications, calls, and background keep-alive:

| Permission | Purpose |
| :--- | :--- |
| `INTERNET` & `ACCESS_NETWORK_STATE` | Connects to `https://teams.microsoft.com/` over HTTPS. |
| `RECORD_AUDIO` & `CAMERA` | Enables voice and video calls via WebRTC. |
| `MODIFY_AUDIO_SETTINGS` | Switches audio to `MODE_IN_COMMUNICATION` and manages speakerphone during calls. |
| `POST_NOTIFICATIONS` & `VIBRATE` | Displays native message notifications and incoming call alerts. |
| `USE_FULL_SCREEN_INTENT` | Shows the full-screen incoming call UI over the lock screen. |
| `FOREGROUND_SERVICE`, `FOREGROUND_SERVICE_MEDIA_PLAYBACK`, `FOREGROUND_SERVICE_MICROPHONE`, `FOREGROUND_SERVICE_CAMERA` | Keeps the background WebView connection and active call audio alive on Android 10–15+. |
| `WAKE_LOCK`, `RECEIVE_BOOT_COMPLETED`, `REQUEST_IGNORE_BATTERY_OPTIMIZATIONS` | Maintains the Teams WebSocket connection in the background and restarts `TeamsService` after device reboot. |

---

## 4. Third-Party Sharing & Tracking

* **No Analytics or Ads:** TeamsLite contains zero advertising SDKs, zero analytics trackers, and zero crash-reporting services.
* **No Data Sharing:** HeroNikoStudios never receives, collects, or shares any user data.

---

## 5. Open Source Verification

TeamsLite's full source code is available for independent inspection at [https://github.com/GabryDX/TeamsLite](https://github.com/GabryDX/TeamsLite).
