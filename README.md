# CarRemote v0.1.0

CarRemote is a small, local Android proof of concept for controlling a smartphone from a vehicle interface. It launches ChatGPT and provides a shared command engine for future Android Auto and configurable remote buttons.

## Requirements

- Android 8.0 (API 26) or newer
- Android Studio is not required
- GitHub Actions builds the APK
- A device can be Pixel 9 Pro XL or another compatible Android phone

## Smartphone build

The supported build is:

```bash
./gradlew testDebugUnitTest
./gradlew lintDebug
./gradlew assembleDebug
```

The APK is written to `app/build/outputs/apk/debug/app-debug.apk`.

## Download and install from GitHub Actions

1. Open the repository on GitHub.
2. Select **Actions**.
3. Open the latest successful **Android CI** run.
4. Download the **CarRemote-v0.1.0-debug** artifact.
5. On the Pixel 9 Pro XL, open the downloaded ZIP, install `CarRemote-v0.1.0-debug.apk`, and approve **Install unknown apps** for the app used to open it.
6. Open CarRemote.

GitHub Actions artifacts are retained for seven days.

## Smartphone testing

- Tap **Test Connection**. This only tests local command execution; it does not test whether Android Auto is connected. The status and event log explain this distinction.
- Tap **Launch ChatGPT**. The app launches when ChatGPT is installed. If it is absent, an informative error is displayed.
- Open **Event log** to inspect and copy diagnostics.

## ChatGPT voice mode

CarRemote uses the public Android package launcher for `com.openai.chatgpt`. There is currently no official public Android intent in the Android SDK that guarantees opening ChatGPT's voice mode directly. ChatGPT must be opened, then voice mode activated in the app. A package-specific or UI-driven shortcut would be undocumented and is intentionally not used.

## Android Auto compatibility investigation

Android Auto does not permit arbitrary activity launching or background task control through an unofficial intent. The implementation uses the official Android for Cars App Library template API and is marked as a template-based app in `AndroidManifest.xml`. Its manifest now declares the required minimum Car API level and the official `TESTING` category. This category is only for local development/testing; it does not qualify CarRemote for production distribution or Play Store approval.

The `TESTING` category is intended for Desktop Head Unit development and does not make the app eligible for the regular Android Auto launcher in a car. Thus, not seeing this build in the vehicle's app list is expected and cannot be fixed by reinstalling or toggling **Unknown sources**. The project currently has no legitimate production Android Auto category: a general-purpose phone remote that launches another app does not fit the supported driving app categories. Do not relabel it as navigation, media, messaging or another category to get it listed.

The experimental vehicle screen contains:

- Test Connection
- Launch ChatGPT

Compatibility is not yet confirmed and the app must be admitted by Android Auto's app category/quality validation. Driver-distraction rules restrict interaction and app availability.

### Developer mode

1. Install the latest debug APK on the phone and connect Android Auto to the car or a Desktop Head Unit.
2. Open Android Auto phone settings.
3. Open **Version and permission info**.
4. Tap **Version** repeatedly until developer mode is enabled; confirm the prompt.
5. Open the Android Auto overflow menu → **Developer settings**.
6. Enable **Unknown sources**. The setting names/availability can vary by Android Auto release.
7. Test the `TESTING` app in DHU. Do not expect it in the regular car launcher.

Developer mode and **Unknown sources** do not override app-category eligibility or distribution policies. Never use the phone UI or DHU while driving.

### Desktop Head Unit

Android Studio's Desktop Head Unit (DHU) is also available from Google with Android Studio/SDK tooling. This project is command-line buildable, but DHU testing may require Android Studio components. Install the debug APK on the connected phone, enable Android Auto developer mode and unknown sources, connect the phone to DHU over USB, and launch the DHU using the Android SDK's `desktop-head-unit` tool. If DHU is not available, use a supported Android emulator or a physical Android Auto connection while parked.

### Private distribution and sideloading

Debug APKs may be incompatible with Play Store/Android Auto approval. Private distribution may require Google Play registration and Android for Cars app validation. Development restrictions can prevent a sideloaded app from appearing in Android Auto. Do not bypass app-category or vehicle lock restrictions.

## Known limitations

- Smartphone button and ChatGPT launch were manually tested successfully; see `TEST_REPORT.md`.
- The app did not appear in the tested vehicle's Android Auto app list. This is expected for the `TESTING` category; DHU testing remains pending.
- A production Android Auto category appropriate for this remote-control use case has not been identified.
- ChatGPT direct voice activation is not currently available through a documented official intent.
- Android locks, background launch limits and chat app behavior may block or delay app launches.
- There is no arbitrary package launcher UI in v0.1.
- The service currently uses `HostValidator.ALLOW_ALL_HOSTS_VALIDATOR` for development only. Replace it with trusted host certificate validation before any production distribution.
- The `TESTING` app category is not suitable for public release; a production use case must fit a legitimate Android Auto category and pass the associated review.

## Automated build

The `.github/workflows/android.yml` workflow runs on push, pull request and `workflow_dispatch`. It installs JDK 17 and Android SDK API 35, runs unit tests and lint, assembles the debug APK and uploads it for seven days.
