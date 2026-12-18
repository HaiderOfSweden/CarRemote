package com.carremote.app

class CommandEngine(
    private val appLauncher: AppLauncher,
    private val eventLogger: EventLogger,
) {
    val testConnection = RemoteCommand("test_connection", "Test Connection")
    val launchChatGpt = RemoteCommand("launch_chatgpt", "Launch ChatGPT")

    fun execute(command: RemoteCommand): CommandResult {
        eventLogger.log("BUTTON_PRESS command=${command.id}")
        eventLogger.log("EXECUTION_START command=${command.id}")

        val result = when (command.id) {
            testConnection.id -> {
                eventLogger.log("CONNECTION_TEST success=true")
                Result.success(Unit)
            }
            launchChatGpt.id -> appLauncher.launchChatGpt()
            else -> Result.failure(IllegalArgumentException("Unknown command: ${command.id}"))
        }

        return if (result.isSuccess) {
            val successMessage = if (command.id == launchChatGpt.id) {
                "ChatGPT launched. Activate voice mode manually; no public voice-mode launch intent is currently available."
            } else {
                "Connection test completed successfully"
            }
            eventLogger.log("EXECUTION_SUCCESS command=${command.id}")
            CommandResult(command, CommandStatus.SUCCESS, errorMessage = null).also {
                eventLogger.log("SUCCESS $successMessage")
            }
        } else {
            val error = result.exceptionOrNull()?.message ?: "Unknown execution error"
            eventLogger.log("EXECUTION_FAILED command=${command.id} error=$error")
            CommandResult(command, CommandStatus.FAILED, errorMessage = error)
        }
    }
}
