package io.verify.helpers

import android.content.Context
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey

open class BasePreferenceManagerHelper(
    context: Context,
    prefName: String = "app_preferences"
) {
    private val sharedPreferences = createEncryptedPrefs(context, prefName)

    private fun createEncryptedPrefs(context: Context, prefName: String) =
        EncryptedSharedPreferences.create(
            context,
            prefName,
            MasterKey.Builder(context)
                .setKeyScheme(MasterKey.KeyScheme.AES256_GCM)
                .build(),
            EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
            EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
        )

    private val editor
        get() = sharedPreferences.edit()

    // Generic put methods
    fun putString(key: String, value: String?) {
        editor.putString(key, value).apply()
    }

    fun putInt(key: String, value: Int) {
        editor.putInt(key, value).apply()
    }

    fun putBoolean(key: String, value: Boolean) {
        editor.putBoolean(key, value).apply()
    }

    fun putLong(key: String, value: Long) {
        editor.putLong(key, value).apply()
    }

    // Generic get methods
    fun getString(key: String, default: String? = null): String? =
        sharedPreferences.getString(key, default)

    fun getInt(key: String, default: Int = 0): Int =
        sharedPreferences.getInt(key, default)

    fun getBoolean(key: String, default: Boolean = false): Boolean =
        sharedPreferences.getBoolean(key, default)

    fun getLong(key: String, default: Long = 0L): Long =
        sharedPreferences.getLong(key, default)

    // Clear specific or all
    fun remove(key: String) {
        editor.remove(key).apply()
    }

    fun clearAll() {
        editor.clear().apply()
    }
}