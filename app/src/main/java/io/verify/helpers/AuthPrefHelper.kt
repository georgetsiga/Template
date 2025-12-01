package io.verify.helpers

import android.content.Context

class AuthPrefHelper(context: Context) : BasePreferenceManagerHelper(context, "auth_prefs") {

    companion object {
        private const val KEY_TOKEN = "auth_token"
        private const val KEY_USER_ID = "user_id"
        private const val KEY_USER_STATUS = "user_status"


        const val USER_STATUS = "loggedIn"
    }

    fun saveUserStatus(status: String) = putString(KEY_USER_STATUS, status)
    fun getUserStatus(): String? = getString(KEY_USER_STATUS)

    fun saveToken(token: String) = putString(KEY_TOKEN, token)
    fun getToken(): String? = getString(KEY_TOKEN)

    fun saveUserId(userId: String) = putString(KEY_USER_ID, userId)
    fun getUserId(): String? = getString(KEY_USER_ID)

    fun clearAuth() {
        remove(KEY_TOKEN)
        remove(KEY_USER_ID)
    }
}