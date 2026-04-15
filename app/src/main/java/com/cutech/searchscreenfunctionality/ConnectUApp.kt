package com.cutech.searchscreenfunctionality

import android.app.Application
import android.content.Context
import com.cutech.searchscreenfunctionality.utils.LocaleHelper

class ConnectUApp: Application() {

    companion object {
        var currentLang = "en"
    }

    override fun attachBaseContext(base: Context) {
        super.attachBaseContext(LocaleHelper.setLocale(base, currentLang))
    }

}