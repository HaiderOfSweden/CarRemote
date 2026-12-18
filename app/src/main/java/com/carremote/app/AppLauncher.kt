package com.carremote.app

import android.content.Context
import android.content.Intent

class AppLauncher(private val context: Context) {
    fun isInstalled(packageName: String): Boolean =
        try {
            context.packageManager.getLaunchIntentForPackage(packageName) != null
        } catch (_: Exception) {
            false
        }

    fun launchChatGpt(): Result<Unit> {
        val packageName = "com.openai.chatgpt"
        val launchIntent = context.packageManager.getLaunchIntentForPackage(packageName)
            ?: return Result.failure(
                IllegalStateException("ChatGPT is not installed. Install it, then try again.")
            )

        return try {
            launchIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            context.startActivity(launchIntent)
            Result.success(Unit)
        } catch (exception: Exception) {
            Result.failure(exception)
        }
    }
}
