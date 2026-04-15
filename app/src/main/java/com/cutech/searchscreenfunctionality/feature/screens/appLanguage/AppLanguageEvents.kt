package com.cutech.searchscreenfunctionality.feature.screens.appLanguage

sealed class AppLanguageEvents {
    data class OnUpdateLanguage(val lang: Int) : AppLanguageEvents()
}