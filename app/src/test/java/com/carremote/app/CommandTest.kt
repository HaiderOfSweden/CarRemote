package com.carremote.app

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Test

class CommandTest {
    @Test
    fun commands_have_stable_unique_ids() {
        val testConnection = RemoteCommand("test_connection", "Test Connection")
        val chatGpt = RemoteCommand("launch_chatgpt", "Launch ChatGPT")

        assertEquals("test_connection", testConnection.id)
        assertEquals("launch_chatgpt", chatGpt.id)
        assertNotEquals(testConnection.id, chatGpt.id)
    }

    @Test
    fun command_result_records_status_and_error() {
        val command = RemoteCommand("test_connection", "Test Connection")
        val failure = CommandResult(command, CommandStatus.FAILED, errorMessage = "Unavailable")

        assertEquals(CommandStatus.FAILED, failure.status)
        assertEquals("Unavailable", failure.errorMessage)
    }
}
