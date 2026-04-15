package com.cutech.searchscreenfunctionality.feature.screens.appLanguage

data class AppLanguageScreenState(
    var selectedLanguage: Int = 0,
    var languageList: HashMap<Int, String> = hashMapOf(0 to ENGLISH, 1 to ITALY, 2 to PUNJABI)
)

private const val ENGLISH = "en"
private const val ITALY = "it"
private const val PUNJABI = "pa"
