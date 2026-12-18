package com.carremote.app

import android.content.Context
import java.io.File
import java.time.Instant

class EventLogger(context: Context) {
    private val logFile: File = File(context.filesDir, "carremote-events.log")

    @Synchronized
    fun log(event: String) {
        val safeEvent = event.replace("\n", "\\n").replace("\r", "\\r")
        logFile.appendText("${Instant.now()} $safeEvent\n")
    }

    @Synchronized
    fun read(): String =
        if (logFile.exists()) logFile.readText().trimEnd() else ""

    @Synchronized
    fun clear() {
        if (logFile.exists()) {
            logFile.writeText("")
        }
    }
}
