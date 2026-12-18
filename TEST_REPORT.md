# Test Report

## Automated validation

The following checks are configured:

- JUnit unit tests via `testDebugUnitTest`
- Android lint via `lintDebug`
- Debug APK assembly via `assembleDebug`

## Build status

GitHub Actions run [50412160247](https://github.com/HaiderOfSweden/CarRemote/actions/runs/50412160247) completed successfully after the Android Auto testing metadata update. It provisioned JDK 17 and Android SDK 35, ran unit tests, ran Android lint and assembled the debug APK.

The artifact `CarRemote-v0.1.0-debug` contains `CarRemote-v0.1.0-debug.apk` and is approximately 6.2 MB. It is retained for seven days.

Do not interpret automated build success as evidence that the APK or vehicle integration has been physically tested.

## Smartphone testing pending

- Install on a Pixel 9 Pro XL
- Verify light and dark themes
- Verify Test Connection status and log entries
- Verify ChatGPT installation detection
- Verify successful ChatGPT launch
- Verify voice mode manual activation limitation

## Android Auto testing pending

- Enable Android Auto developer mode
- Enable **Unknown sources** and check whether the test-category app appears in the launcher
- Test in Desktop Head Unit
- Test in a Volvo EX40 or another supported vehicle
- Verify app category admission
- Verify lock-screen/background restrictions
- Verify both vehicle buttons

## Implementation status

The v0.1 implementation is complete on this branch. GitHub Actions is the source of truth for compile, test and lint results.
