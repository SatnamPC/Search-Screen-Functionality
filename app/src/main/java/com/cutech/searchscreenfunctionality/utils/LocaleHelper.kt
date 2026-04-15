package com.cutech.searchscreenfunctionality.utils

import android.app.LocaleManager
import android.content.Context
import android.os.Build
import android.os.LocaleList
import androidx.annotation.RequiresApi
import com.cutech.searchscreenfunctionality.ConnectUApp
import java.util.Locale

object LocaleHelper {
    fun setLocale(context: Context, language: String): Context {
        ConnectUApp.currentLang = language
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            updateResourceAppLocale(context, language)
            context
        } else {
            updateResourceAppLegacy(context, language)
        }
    }

    @RequiresApi(Build.VERSION_CODES.TIRAMISU)
    private fun updateResourceAppLocale(context: Context, language: String){
        val localeList = LocaleList(Locale(language))
        context.applicationContext
            ?.getSystemService(LocaleManager::class.java)
            ?.applicationLocales = localeList
    }

    private fun updateResourceAppLegacy(context: Context, language: String): Context{
        val locale = Locale(language)
        Locale.setDefault(locale)
        val configuration = context.resources.configuration
        configuration.setLocale(locale)
        configuration.setLayoutDirection(locale)
        return context.createConfigurationContext(configuration)
    }
}