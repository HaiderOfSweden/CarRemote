# Test Report

## Automated validation

The following checks are configured:

- JUnit unit tests via `testDebugUnitTest`
- Android lint via `lintDebug`
- Debug APK assembly via `assembleDebug`

## Build status

The implementation is ready for GitHub-hosted validation. This environment could initialize the Gradle Wrapper, but local Android SDK/Google Maven resolution was unavailable. The GitHub Actions workflow provisions JDK 17 and Android SDK 35, then runs tests, lint and APK assembly.

Do not interpret this as evidence that the APK or vehicle integration has been physically tested.

## Smartphone testing pending

- Install on a Pixel 9 Pro XL
- Verify light and dark themes
- Verify Test Connection status and log entries
- Verify ChatGPT installation detection
- Verify successful ChatGPT launch
- Verify voice mode manual activation limitation

## Android Auto testing pending

- Enable Android Auto developer mode
- Test in Desktop Head Unit
- Test in a Volvo EX40 or another supported vehicle
- Verify app category admission
- Verify lock-screen/background restrictions
- Verify both vehicle buttons

## Implementation status

The v0.1 implementation is complete on this branch. GitHub Actions is the source of truth for compile, test and lint results.
