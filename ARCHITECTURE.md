# Architecture

## Responsibilities

- `MainActivity`: smartphone UI, status and log controls.
- `LogViewerActivity`: readable persistent log and clipboard export.
- `CarRemoteService`: Android for Cars service entry point.
- `CarRemoteSession`: creates vehicle screens for a Cars host session.
- `RemoteScreen`: Android Auto template UI.
- `CommandEngine`: UI-independent command dispatch and result recording.
- `AppLauncher`: Android package launch operations.
- `EventLogger`: append-only persistent local diagnostics.
- `SettingsRepository`: SharedPreferences foundation for future configuration.
- `RemoteCommand`/`CommandResult`: command metadata and execution status.

Both smartphone and vehicle interfaces call `CommandEngine`, not application-launch code directly.

## Command lifecycle

1. A button logs a button press.
2. `CommandEngine` logs execution start.
3. It dispatches the stable command identifier.
4. `AppLauncher` or another executor performs the operation.
5. The engine returns `SUCCESS` or `FAILED` with an optional error.
6. `EventLogger` persists the outcome.

Future buttons can be configured by adding a command ID and a new executor implementation without changing UI code beyond binding.

## Android Auto

The app includes the official `androidx.car.app` library and a `CarAppService`. It exposes a `ListTemplate` with two rows. Android Auto host approval, app category eligibility and distribution requirements remain external.

The manifest declares `androidx.car.app.category.TESTING` so the app is clearly marked as a test-only app and can be investigated with Android Auto developer mode/DHU where supported. This is not a production category and must not be used to misrepresent the remote-control use case. A future release needs a legitimate supported category and review. The declared minimum Car API level is 1.

The app does not use screen mirroring and does not bypass Android or vehicle driving restrictions.
