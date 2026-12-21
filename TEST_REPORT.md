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

## Smartphone testing completed by user (2026-12-21)

- `Test Connection` completed, and the corresponding command execution events were recorded.
- `Launch ChatGPT` completed successfully.
- Logs confirm that voice mode still needs to be activated manually.
- Theme behavior, exact handset model and missing-app error behavior were not reported as tested.

## Android Auto testing pending

- The user reports that CarRemote does not appear in the vehicle's Android Auto app list.
- This build declares the `TESTING` category, intended for DHU development, not regular vehicle launcher distribution.
- Test in Desktop Head Unit
- Test in a Volvo EX40 or another supported vehicle
- Verify lock-screen/background restrictions
- Verify both vehicle buttons

The phone's successful `Test Connection` command does not indicate an Android Auto connection; it only verifies that the local command engine executed.

## Implementation status

The v0.1 implementation is complete on this branch. GitHub Actions is the source of truth for compile, test and lint results.
