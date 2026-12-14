# FOSS Compliance Audit

This document summarizes the dependency and asset audit for **TeamsLite** (`com.heronikostudios.teams`) to verify that all native wrapper components and build dependencies are Free and Open Source Software (FOSS).

## Dependency Audit

| Library | Group / Artifact | Version | License | Type |
| :--- | :--- | :--- | :--- | :--- |
| **AndroidX Core KTX** | `androidx.core:core-ktx` | `1.19.1` | Apache 2.0 | FOSS |
| **AndroidX AppCompat** | `androidx.appcompat:appcompat` | `1.8.0` | Apache 2.0 | FOSS |
| **AndroidX WebKit** | `androidx.webkit:webkit` | `1.18.0` | Apache 2.0 | FOSS |
| **AndroidX Lifecycle Runtime KTX** | `androidx.lifecycle:lifecycle-runtime-ktx` | `2.11.1` | Apache 2.0 | FOSS |
| **Material Components for Android** | `com.google.android.material:material` | `1.14.0` | Apache 2.0 | FOSS |

## Native Wrapper & Bridge Audit

- **Zero Proprietary SDKs:** TeamsLite contains no Google Play Services, Firebase, AdMob, crash-reporting daemons, or third-party analytics SDKs.
- **Native Shell:** All native Android components (`MainActivity`, `IncomingCallActivity`, `TeamsService`, `NotificationHelper`, `CallController`, `CallAudio`, `KeepAliveWebView`, `BootReceiver`, `CallActionReceiver`, `WebAppInterface`) are written in Kotlin using standard Android SDK and AndroidX APIs.
- **Injected Script (`app/src/main/assets/inject.js`):** Plain, human-readable JavaScript bundled directly in `assets/` with zero obfuscated or minified third-party blobs.
- **Packaging Hygiene:** `dependenciesInfo { includeInApk = false; includeInBundle = false }` and `vcsInfo.include = false` are enabled in `app/build.gradle.kts` to omit proprietary dependency metadata and VCS details from release builds.

## Project Assets Audit

- **Icons & Drawables:** Vector drawables (`ic_call.xml`, `ic_call_end.xml`, `ic_chat.xml`, `ic_launcher_foreground.xml`, `ic_launcher_background.xml`, `bg_answer.xml`, `bg_decline.xml`) are standard XML vector/shape resources.
- **Fonts:** Uses system default fonts; no proprietary font binaries are bundled.

## Runtime Web Content Note

While the **TeamsLite** Android application and all of its dependencies are 100% FOSS, TeamsLite is a WebView wrapper that loads the external **Microsoft Teams web application** (`https://teams.microsoft.com/`), which is a proprietary web service operated by Microsoft.

## Conclusion

All native code, build dependencies, and bundled assets in the TeamsLite repository are **100% FOSS-compliant**.
