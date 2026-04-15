package com.cutech.searchscreenfunctionality

import android.content.Context
import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.cutech.searchscreenfunctionality.ConnectUApp.Companion.currentLang
import com.cutech.searchscreenfunctionality.feature.screens.appLanguage.AppLanguageScreen
import com.cutech.searchscreenfunctionality.feature.screens.appLanguage.AppLanguageScreenViewModel
import com.cutech.searchscreenfunctionality.ui.theme.ConnectUAppTheme
import com.cutech.searchscreenfunctionality.utils.LocaleHelper

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ConnectUAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()
                    .padding(20.dp)) { innerPadding ->
                    val viewModel = viewModel<AppLanguageScreenViewModel>()
                    AppLanguageScreen(viewModel, innerPadding)
                }
            }
        }
    }

    override fun attachBaseContext(base: Context) {
        super.attachBaseContext(LocaleHelper.setLocale(base, currentLang))
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!", modifier = modifier
    )
}

@Preview(name = "Light Mode")
@Preview(
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    showBackground = true,
    name = "Dark Mode"
)
@Composable
fun GreetingPreview() {
    ConnectUAppTheme {
        Greeting("Android")
    }
}