package com.carremote.app

import java.time.Instant

enum class CommandStatus {
    SUCCESS,
    FAILED,
    RUNNING
}

data class RemoteCommand(
    val id: String,
    val displayName: String,
)

data class CommandResult(
    val command: RemoteCommand,
    val status: CommandStatus,
    val executedAt: Instant = Instant.now(),
    val errorMessage: String? = null,
)
