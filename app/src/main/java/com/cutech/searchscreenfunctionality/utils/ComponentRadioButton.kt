package com.cutech.searchscreenfunctionality.utils

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.cutech.searchscreenfunctionality.R
import com.cutech.searchscreenfunctionality.ui.theme.blueColor
import com.cutech.searchscreenfunctionality.ui.theme.whiteColor

@Preview
@Composable
fun ShowPreviewCustomRadioButton() {
    Column {
        ComponentRadioButton(
            isChecked = true,
            onCheckedChange = {}
        )

        ComponentRadioButton(
            isChecked = false,
            onCheckedChange = {}
        )
    }
}

@Composable
fun ComponentRadioButton(
    isChecked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {

    Box(
        modifier = Modifier
            .size(18.dp)
            .clip(CircleShape)
            .background(if (isChecked) blueColor else whiteColor)
            .border(
                width = 1.dp,
                color = if (isChecked) blueColor else whiteColor,
                CircleShape
            )
            .clickable { onCheckedChange(!isChecked) },
        contentAlignment = Alignment.Center
    ) {
        if (isChecked){
            Image(
                painter = painterResource(R.drawable.ic_checked_circle_24),
                contentDescription = "",
                modifier = Modifier
                    .height(18.dp)
                    .width(18.dp)
            )
        }
    }

}