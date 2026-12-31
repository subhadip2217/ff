# Dynamic Island

[![Build Android APK](https://github.com/subhadip2217/ff/actions/workflows/build-apk.yml/badge.svg)](https://github.com/subhadip2217/ff/actions/workflows/build-apk.yml)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](LICENSE)

Native Kotlin Android Dynamic Island overlay for Motorola G45 5G and other Android phones.

## Features
- Expandable AMOLED floating pill
- Notification previews (Notification Access required)
- Media controls for active notification-backed sessions
- Charging and battery status
- In-app music volume slider
- Incoming-call state indicator
- No analytics, ads, accounts, or Internet permission

## Download
Every push to `main` builds a debug APK using GitHub Actions. Open **Actions → Build Android APK → latest run → Artifacts → DynamicIsland-debug-apk** and download the ZIP. Extract it and install the APK.

> Workflow artifacts expire after 30 days. If the link is gone, trigger a fresh build via **Actions → Build Android APK → Run workflow**, download the latest version from [Releases](https://github.com/subhadip2217/ff/releases), or build locally (see Development).

## Setup
1. Install the APK and open Dynamic Island.
2. Allow Display over other apps.
3. Enable Dynamic Island Notification Access.
4. Grant phone permission for call-state indicators.
5. Tap Start Dynamic Island.

Android shows a persistent foreground-service notification while the overlay is active.

Notification text and media metadata are processed locally. The app does not request Internet access.

## Permissions explained
| Permission | Used for |
| --- | --- |
| Display over other apps | Drawing the floating island pill |
| Notification access | Notification previews + media session controls |
| Phone (`READ_PHONE_STATE`) | Incoming-call indicator only |
| Notifications | The foreground-service status notification (Android 13+) |
| Modify audio settings | The in-app music volume slider |

## Troubleshooting
- **Island doesn't appear:** re-check that "Display over other apps" is ON, and exclude Dynamic Island from battery optimization so Android doesn't kill the service.
- **No notification previews:** Notification Access must be enabled for Dynamic Island in system Settings.
- **Media row says "Nothing playing":** media controls only work for sessions backed by notifications — start playback in your music app first, then expand the island.

## Development
Prerequisites: JDK 17, Android SDK platform 35 + build-tools 35.0.0, Gradle 8.9.

```bash
gradle assembleDebug      # build the APK
gradle testDebugUnitTest  # run JVM unit tests
gradle lintDebug          # run Android lint
```

Core logic lives in `IslandState` with unit tests in `IslandStateTest` — CI runs build, tests and lint on every pull request. Contributions welcome; see [CONTRIBUTING.md](CONTRIBUTING.md).

## License
[MIT](LICENSE)
