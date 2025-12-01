package com.example.test.ui.screens

import android.content.Context

class UserRepository(context: Context) {

    private val prefs = context.getSharedPreferences("user", Context.MODE_PRIVATE)

    fun login(user: User, stayLoggedIn: Boolean): Boolean {
        if (user.username.isBlank() || user.password.isBlank()) return false
        if (stayLoggedIn) {
            prefs.edit().apply {
                putString("username", user.username)
                putBoolean("stay", true)
                apply()
            }
        } else {
            prefs.edit().apply {
                remove("username")
                putBoolean("stay", false)
                apply()
            }
        }
        return true
    }

    fun isLoggedIn(): Boolean {
        return prefs.getBoolean("stay", false)
    }

    fun getName(): String? = if (isLoggedIn()) prefs.getString("username", null) else null

    fun logout() {
        prefs.edit().apply {
            putBoolean("stay", false)
            remove("username")
            apply()
        }
    }
}
