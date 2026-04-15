package com.cutech.searchscreenfunctionality.feature.screens.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.stateIn

/**
 * View Model class for search screen
 */
@OptIn(FlowPreview::class)
class SearchScreenViewModel : ViewModel() {

    private val _searchedText = MutableStateFlow(EMPTY_STRING)
    val searchedText = _searchedText.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()

    private val _users = MutableStateFlow(allUsers)

    /**
     * Adding Search query and filtering data as per updated query
     */
    val users = _searchedText.debounce(500).onEach { _isLoading.value = true }
        .combine(_users) { text, list ->
            if (text.isBlank()){
                list
            } else {
                list.filter { it.doesMatchQuery(text) }
            }
        }.distinctUntilChanged().onEach { _isLoading.value = false }.stateIn(
            viewModelScope, SharingStarted.WhileSubscribed(5000), _users.value
        )

    /**
     * To updated the searched query
     */
    fun searchTextQuery(query: String){
        _searchedText.value = query
    }


}

/**
 * To hold the User related data
 */
data class User(
    val firstName: String, val lastName: String
) {
    fun doesMatchQuery(query: String): Boolean {
        /**
         * To check the query to matched the below mentioned queries
         */
        val matchCombination = listOf(
            "$firstName$lastName",
            "$firstName $lastName",
            "${firstName.first()} ${lastName.first()}"
        )

        return matchCombination.any { it.contains(query, ignoreCase = true) }
    }
}

private val allUsers = listOf(
    User("ConnectU", "Edutech"),
    User("Satnam", "Singh"),
    User("Gurtej", "Singh"),
    User("Gurnam", "Singh"),
    User("Vishal", "Singh"),
    User("Vijay", "Singh"),
    User("Ayush", "Singh"),
    User("Ankur", "Bhardwaj"),
    User("Naveen", "Singh")
)

private const val EMPTY_STRING = ""