# Security Policy

The **TeamsLite** project (`com.heronikostudios.teams`) takes application security and user trust seriously. TeamsLite is an open-source Android WebView wrapper around Microsoft Teams Web designed for reliable work communication.

---

## Supported Versions

Only the latest release version receives security fixes and updates.

| Version | Supported |
| :--- | :--- |
| `1.0.x` | :white_check_mark: |

---

## Reporting a Vulnerability

If you discover a security vulnerability (such as a WebView bridge exposure, intent-redirection issue, or deep-link bypass) in TeamsLite, please report it responsibly so a fix can be prepared before public disclosure.

### Preferred Reporting Method

- **GitHub Private Vulnerability Reporting:**  
  Submit a confidential report via GitHub's [Private Vulnerability Reporting](https://github.com/GabryDX/TeamsLite/security/advisories/new).

### Alternative Contact

If you cannot use GitHub Advisories, contact the maintainer directly:
- **Email:** `heronikostudios@gmail.com`
- **Subject:** `[SECURITY] TeamsLite Vulnerability Report`

### What to Include in Your Report

1. **Description:** Clear explanation of the issue and its potential security impact.
2. **Steps to Reproduce:** Reproduction steps or a minimal proof of concept.
3. **Affected Version & Environment:** TeamsLite version and Android OS / API level.
4. **Expected vs. Actual Behavior:** What should happen versus what was observed.

### Response Process

- **Acknowledgement:** Within 48 hours of receipt.
- **Triage & Remediation:** Assessment, reproduction, and patch development on a private branch.
- **Disclosure:** Coordinated release and advisory publication once a fix is verified.

---

## Security Architecture & Hardening

TeamsLite implements the following safeguards in its Android shell:

1. **HTTPS-Only Transport:** `android:usesCleartextTraffic="false"` is enforced in `AndroidManifest.xml`, and `WebSettings.MIXED_CONTENT_NEVER_ALLOW` is set on the WebView.
2. **In-App Navigation Containment:** `shouldOverrideUrlLoading` keeps `http`/`https` navigation inside the WebView and swallows `msteams://`, `msauth://`, and `intent:` URIs to prevent unintended external app launches.
3. **Minimal Exported Surface:** `IncomingCallActivity`, `TeamsService`, and `CallActionReceiver` are explicitly `android:exported="false"`. Only `MainActivity` (launcher) and `BootReceiver` (`BOOT_COMPLETED`) are exported.
4. **Minimized JS Bridge (`WebAppInterface`):** Only strictly scoped methods (`onMessage`, `onIncomingCall`, `onCallEnded`, `onCallStateChanged`, `micGranted`, `cameraGranted`, `log`) are exposed via `@JavascriptInterface`.
5. **Debug Tooling Scoped to Debug Builds:** `WebView.setWebContentsDebuggingEnabled(true)` is gated behind `BuildConfig.DEBUG`.

---

## Related Documentation

- **[FOSS Compliance Audit](FOSS_AUDIT.md):** Verification of FOSS dependencies and assets.
- **[Privacy Policy](PRIVACY_POLICY.md):** Overview of data handling and Android permissions.
