package com.cutech.searchscreenfunctionality.utils

import android.app.Activity
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringArrayResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.PopupProperties
import com.cutech.searchscreenfunctionality.R
import com.cutech.searchscreenfunctionality.ui.theme.ConnectUAppTheme

@Composable
fun ComponentDropDownWithListIcon(
    modifier: Modifier, list: List<String>, selectedLanguage: Int, onChange: (Int) -> Unit
) {

    val isDropDownExpended = remember { mutableStateOf(false) }
    val itemPosition = remember { mutableIntStateOf(0) }

    Column(
        modifier = modifier.fillMaxWidth()
    ) {
        OutlinedCard(
            modifier = Modifier.fillMaxWidth(),
            border = BorderStroke(1.dp, Color.White.copy(alpha = 0.5f)),
            shape = RoundedCornerShape(5.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.onSecondary
            )
        ) {
            Column(modifier = Modifier.fillMaxWidth().padding(10.dp)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .clickable { isDropDownExpended.value = true }
                        .fillMaxWidth()
                        .padding(start = 2.dp)) {

                    Text(
                        text = list[selectedLanguage],
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Medium,
                        fontSize = 12.sp,
                        modifier = Modifier.weight(1f),
                    )

                    Icon(
                        painter = painterResource(R.drawable.ic_arrow_down),
                        contentDescription = "Search Icon",
                        tint = MaterialTheme.colorScheme.primary
                    )
                }

                DropdownMenu(
                    properties = PopupProperties(
                        usePlatformDefaultWidth = true
                    ),
                    expanded = isDropDownExpended.value,
                    modifier = Modifier.fillMaxWidth()
                        .background(
                            MaterialTheme.colorScheme.onSecondary
                        ),
                    onDismissRequest = {
                        isDropDownExpended.value = false
                    }) {
                    list.forEachIndexed { index, listItem ->
                        DropdownMenuItem(text = {
                            Row( verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = listItem,
                                    color = Color.Black,
                                    fontWeight = FontWeight.Normal,
                                    fontSize = 12.sp,
                                    modifier = Modifier.fillMaxWidth().weight(1f)
                                )

                                if (selectedLanguage == index) {
                                    Image(
                                        painter = painterResource(R.drawable.ic_check_24),
                                        contentDescription = "",
                                        modifier = Modifier
                                            .height(24.dp)
                                            .width(24.dp)
                                            .padding(start = 5.dp)
                                    )
                                }
                            }
                        }, modifier = Modifier.fillMaxWidth().height(35.dp), onClick = {
                            isDropDownExpended.value = false
                            itemPosition.intValue = index
                            onChange(index)
                        })
                    }
                }
            }
        }
    }
}

@CuPreviews
@Composable
fun ComponentDropDownWithListIconPreview() {
    val selectedLanguage by remember { mutableIntStateOf(0) }
    val language = stringArrayResource(R.array.str_language_menu_list)
    val context = LocalContext.current
    ConnectUAppTheme {
        ComponentDropDownWithListIcon(
            modifier = Modifier.fillMaxWidth(),
            list = language.toList(), selectedLanguage = selectedLanguage, onChange = {
                LocaleHelper.setLocale(context, language[selectedLanguage])
                (context as? Activity)?.recreate()
            })
    }
}