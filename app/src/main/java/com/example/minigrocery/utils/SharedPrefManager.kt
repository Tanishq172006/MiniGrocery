package com.example.minigrocery.utils

import android.content.Context

class SharedPrefManager(context: Context) {

    private val prefs =
        context.getSharedPreferences(
            "mini_grocery",
            Context.MODE_PRIVATE
        )

    fun setLoggedIn(isLoggedIn: Boolean) {

        prefs.edit()
            .putBoolean("logged_in", isLoggedIn)
            .apply()
    }

    fun isLoggedIn(): Boolean {

        return prefs.getBoolean(
            "logged_in",
            false
        )
    }

    fun logout() {

        prefs.edit()
            .clear()
            .apply()
    }
}