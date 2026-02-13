package com.example.smartfood

import android.app.Activity
import android.content.Context

object ThemePrefs {
    private const val PREF = "smartfood_prefs"
    private const val KEY_DARK = "dark_mode"


    fun isDark(context: Activity?): Boolean {
        return context?.getSharedPreferences(PREF, Context.MODE_PRIVATE)
            ?.getBoolean(KEY_DARK, false) ?: false
    }

    fun setDark(context: Activity?, value: Boolean) {
        context?.getSharedPreferences(PREF, Context.MODE_PRIVATE)
            ?.edit()
            ?.putBoolean(KEY_DARK, value)
            ?.apply()
    }
}
