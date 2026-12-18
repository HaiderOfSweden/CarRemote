package com.carremote.app

import android.content.ClipData
import android.content.ClipboardManager
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.carremote.app.databinding.ActivityLogBinding

class LogViewerActivity : AppCompatActivity() {
    private lateinit var binding: ActivityLogBinding
    private lateinit var eventLogger: EventLogger

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLogBinding.inflate(layoutInflater)
        setContentView(binding.root)
        eventLogger = EventLogger(this)
        refreshLog()

        binding.copyLogButton.setOnClickListener {
            val text = eventLogger.read()
            val clipboard = getSystemService(CLIPBOARD_SERVICE) as ClipboardManager
            clipboard.setPrimaryClip(ClipData.newPlainText("CarRemote diagnostics", text))
            Toast.makeText(this, "Diagnostic information copied", Toast.LENGTH_SHORT).show()
        }
        binding.clearLogButton.setOnClickListener {
            eventLogger.clear()
            refreshLog()
            Toast.makeText(this, "Event log cleared", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onResume() {
        super.onResume()
        if (::binding.isInitialized) refreshLog()
    }

    private fun refreshLog() {
        binding.logText.text = eventLogger.read().ifBlank { "No events recorded." }
    }
}
