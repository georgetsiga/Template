package io.verify.helpers

import android.content.Context

class SettingsPrefHelper(context: Context) : BasePreferenceManagerHelper(context, "settings_prefs") {

    companion object {
        private const val KEY_DARK_MODE = "dark_mode"
    }

    fun setDarkMode(enabled: Boolean) = putBoolean(KEY_DARK_MODE, enabled)
    fun isDarkModeEnabled(): Boolean = getBoolean(KEY_DARK_MODE, false)
}