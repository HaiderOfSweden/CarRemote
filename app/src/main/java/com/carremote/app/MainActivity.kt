package com.carremote.app

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.carremote.app.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var eventLogger: EventLogger
    private lateinit var commandEngine: CommandEngine

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        eventLogger = EventLogger(this)
        commandEngine = CommandEngine(AppLauncher(this), eventLogger)
        eventLogger.log("APP_START package=$packageName version=0.1.0")

        binding.testConnectionButton.setOnClickListener {
            execute(commandEngine.testConnection)
        }
        binding.launchChatGptButton.setOnClickListener {
            execute(commandEngine.launchChatGpt)
        }
        binding.openLogButton.setOnClickListener {
            startActivity(Intent(this, LogViewerActivity::class.java))
        }
        binding.clearLogButton.setOnClickListener {
            eventLogger.clear()
            binding.statusText.text = "Event log cleared"
            Toast.makeText(this, "Event log cleared", Toast.LENGTH_SHORT).show()
        }
    }

    private fun execute(command: RemoteCommand) {
        val result = commandEngine.execute(command)
        binding.statusText.text = if (result.status == CommandStatus.SUCCESS) {
            if (command.id == commandEngine.launchChatGpt.id) {
                "Success: ChatGPT launched. Activate voice mode manually."
            } else {
                "Command engine test passed. Android Auto connection was not checked."
            }
        } else {
            "Error: ${result.errorMessage ?: "Unknown error"}"
        }
    }
}
