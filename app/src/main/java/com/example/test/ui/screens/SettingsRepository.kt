package com.example.test.ui.screens

import android.content.Context

class SettingsRepository(context: Context) {

    private val prefs = context.getSharedPreferences("settings", Context.MODE_PRIVATE)

    fun saveFontSize(size: Float) {
        prefs.edit().putFloat("fontSize", size).apply()
    }

    fun getFontSize(): Float = prefs.getFloat("fontSize", 16f)

    fun saveDarkMode(on: Boolean) {
        prefs.edit().putBoolean("darkMode", on).apply()
    }

    fun isDarkMode(): Boolean = prefs.getBoolean("darkMode", false)
}
