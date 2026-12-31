# Contributing

Thanks for your interest in Dynamic Island! This is a small, dependency-free Kotlin Android app, and contributions of all sizes are welcome.

## Prerequisites

- JDK 17
- Android SDK platform 35 and build-tools 35.0.0
- Gradle 8.9 (CI installs it automatically; locally, `gradle` on your PATH works)

## Build & test

```bash
gradle assembleDebug      # build the debug APK
gradle testDebugUnitTest  # run JVM unit tests
gradle lintDebug          # run Android lint
```

All three run in CI on every pull request — please make sure they pass before opening one.

## Guidelines

- Keep the app dependency-free: it talks only to Android framework APIs. New logic should prefer the pure helpers in `IslandState` so it stays unit-testable.
- Follow the official Kotlin code style (`kotlin.code.style=official`).
- Keep pull requests focused: one change per PR, with a clear description of what changed and why.
- Never request the `INTERNET` permission — user data stays on-device, and that is a core promise of this app.

## Testing on a device

Install the debug APK from the PR's CI artifacts (Actions tab → latest run → **Artifacts**), grant the overlay + notification-access permissions, and start the island from the app.

Found a bug? Please open an issue using the bug report template.
