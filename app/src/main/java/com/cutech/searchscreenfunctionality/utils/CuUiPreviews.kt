package com.cutech.searchscreenfunctionality.utils

import android.content.res.Configuration
import androidx.compose.ui.tooling.preview.Preview

@Preview(
    name = DARK_MODE,
    group = UI_MODE,
    showBackground = true,
    backgroundColor = 0xFF000000,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Preview(
    name = LIGHT_MODE,
    group = UI_MODE,
    showBackground = true,
    backgroundColor = 0xFFFFFFFF,
    uiMode = Configuration.UI_MODE_NIGHT_NO
)
/**
 * Annotation for previewing the composable in both dark and light UI modes
 *
 * Usage example:
 * @Composable
 * fun MyScreenPreview() { ... }
 */
annotation class CuPreviews

private const val DARK_MODE = "Dark Mode"
private const val LIGHT_MODE = "Light Mode"
private const val UI_MODE = "Ui mode"