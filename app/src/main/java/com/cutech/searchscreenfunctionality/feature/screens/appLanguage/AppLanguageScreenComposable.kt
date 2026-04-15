package com.cutech.searchscreenfunctionality.feature.screens.appLanguage

import android.app.Activity
import android.content.Context
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.windowInsetsTopHeight
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringArrayResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.cutech.searchscreenfunctionality.R
import com.cutech.searchscreenfunctionality.ui.theme.ConnectUAppTheme
import com.cutech.searchscreenfunctionality.ui.theme.blueColor
import com.cutech.searchscreenfunctionality.utils.ComponentDropDownWithListIcon
import com.cutech.searchscreenfunctionality.utils.CuPreviews
import com.cutech.searchscreenfunctionality.utils.LocaleHelper

@Composable
fun AppLanguageScreen(
    viewModel: AppLanguageScreenViewModel, innerPadding: PaddingValues
) {
    val screenState = viewModel.screenState.collectAsState()
    val language = stringArrayResource(R.array.str_language_menu_list)
    val context = LocalContext.current

    AllLanguageMainContent(
        selectedLanguage = screenState.value.selectedLanguage,
        languageList = screenState.value.languageList,
        language = language,
        innerPadding = innerPadding,
        context = context,
        onChange = {
            viewModel.onEvent(AppLanguageEvents.OnUpdateLanguage(it))
        })

}

@Composable
fun AllLanguageMainContent(
    selectedLanguage: Int,
    languageList: HashMap<Int, String>,
    language: Array<String>,
    innerPadding: PaddingValues,
    context: Context,
    onChange: (Int) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(innerPadding)
    ) {
        Spacer(Modifier.fillMaxWidth().windowInsetsTopHeight(WindowInsets.systemBars))

        ComponentDropDownWithListIcon(
            modifier = Modifier.fillMaxWidth(),
            list = language.toList(), selectedLanguage = selectedLanguage, onChange = {
                LocaleHelper.setLocale(context, languageList.getValue(it))
                (context as? Activity)?.recreate()
                onChange(it)
            })

        Text(
            text = context.getString(R.string.selected_text),
            color = blueColor,
            fontWeight = FontWeight.Medium,
            fontSize = 22.sp,
            modifier = Modifier.fillMaxWidth().padding(top = 20.dp)
        )
    }
}

@CuPreviews
@Composable
fun AppLanguageScreenComposablePreview() {
    val viewModel = viewModel<AppLanguageScreenViewModel>()
    val language = stringArrayResource(R.array.str_language_menu_list)
    val context = LocalContext.current
    ConnectUAppTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp)
        ) {
            AllLanguageMainContent(
                selectedLanguage = 0,
                languageList = hashMapOf(),
                language = language,
                innerPadding = PaddingValues(),
                context = context
            ) {
                viewModel.onEvent(AppLanguageEvents.OnUpdateLanguage(it))
            }
        }
    }
}

