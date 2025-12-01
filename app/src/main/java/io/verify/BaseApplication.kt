package io.verify

import android.app.Application
import io.verify.helpers.AuthPrefHelper
import io.verify.helpers.SettingsPrefHelper

class BaseApplication: Application() {


    override fun onCreate() {
        super.onCreate()
        prefsAuthHelper = AuthPrefHelper(applicationContext)
        prefsSettingsHelper = SettingsPrefHelper(applicationContext)
    }

    companion object {
        lateinit var prefsAuthHelper: AuthPrefHelper
            private set

        lateinit var prefsSettingsHelper: SettingsPrefHelper
            private set
    }
}