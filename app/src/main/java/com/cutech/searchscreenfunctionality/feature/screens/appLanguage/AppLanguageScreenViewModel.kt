package com.cutech.searchscreenfunctionality.feature.screens.appLanguage

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class AppLanguageScreenViewModel : ViewModel() {
    private val _screenState = MutableStateFlow(AppLanguageScreenState())
    val screenState = _screenState.asStateFlow()

    fun onEvent(events: AppLanguageEvents) {
        when (events) {
            is AppLanguageEvents.OnUpdateLanguage -> {
                _screenState.value = _screenState.value.copy(selectedLanguage = events.lang)
            }
        }
    }
}