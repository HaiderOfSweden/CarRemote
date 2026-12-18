package com.carremote.app

import android.content.Context

class SettingsRepository(context: Context) {
    private val preferences = context.getSharedPreferences("carremote_settings", Context.MODE_PRIVATE)

    fun isTestConnectionEnabled(): Boolean =
        preferences.getBoolean("test_connection_enabled", true)

    fun setTestConnectionEnabled(enabled: Boolean) {
        preferences.edit().putBoolean("test_connection_enabled", enabled).apply()
    }
}
