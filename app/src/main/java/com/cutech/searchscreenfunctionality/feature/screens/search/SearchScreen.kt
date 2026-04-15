package com.cutech.searchscreenfunctionality.feature.screens.search

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsTopHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBox
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.cutech.searchscreenfunctionality.R
import com.cutech.searchscreenfunctionality.ui.theme.blueColor
import com.cutech.searchscreenfunctionality.ui.theme.whiteColor

/**
 * To prepare the screen for search bar and list of searched items
 */
@Composable
fun SearchScreen(viewModel: SearchScreenViewModel, innerPadding: PaddingValues) {

    val searchText = viewModel.searchedText.collectAsState()
    val userList = viewModel.users.collectAsState()
    val isLoading = viewModel.isLoading.collectAsState()

    // Set background of your screen
    Box(modifier = Modifier.fillMaxSize()) {
        // Use Image as background
        Image(
            modifier = Modifier.fillMaxSize(),
            painter = painterResource(R.drawable.background),
            contentDescription = "Background Image",
            contentScale = ContentScale.FillBounds
        )

        // Add here other components on top of your background
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 10.dp, vertical = 10.dp)
        ) {
            Spacer(Modifier.windowInsetsTopHeight(WindowInsets.systemBars))
            SearchBar(searchText.value, onValueChange = viewModel::searchTextQuery)
            Spacer(modifier = Modifier.height(10.dp))
            if (isLoading.value){
                LinearProgressIndicator(
                    color = blueColor
                )
            } else {
                LazyColumn {
                    items(userList.value) {
                        SearchListItem(it)
                    }
                }
            }
        }

    }
}

/**
 * To prepare search bar for typing searched text
 */
@Composable
fun SearchBar(searchText: String, onValueChange: (String) -> Unit) {
    // Here, we are using OutlineTextField for search view
    OutlinedTextField(
        modifier = Modifier.fillMaxWidth(),
        value = searchText,
        onValueChange = { onValueChange(it) },
        textStyle = TextStyle(
            fontSize = 20.sp, fontWeight = FontWeight.SemiBold, fontFamily = FontFamily.SansSerif
        ),
        leadingIcon = {
            Icon(
                imageVector = Icons.Filled.Search,
                contentDescription = "Search Icon",
                tint = blueColor.copy(alpha = 0.5f)
            )
        },
        trailingIcon = {
            Icon(
                imageVector = Icons.Filled.Clear,
                contentDescription = "Clear Text",
                tint = blueColor
            )
        })

}

/**
 * To prepare the list item using card view for searched items
 */
@Composable
fun SearchListItem(user: User) {
    // Using card for list item
    Spacer(modifier = Modifier.height(10.dp))
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(50.dp),
        shape = RoundedCornerShape(5.dp),
        colors = CardDefaults.cardColors(
            containerColor = blueColor, contentColor = whiteColor
        ),
    ) {
        Box(
            contentAlignment = Alignment.CenterStart,
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 10.dp)
        ) {
            Row {
                Icon(
                    imageVector = Icons.Filled.AccountBox, contentDescription = "User"
                )
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                    text = "${user.firstName} ${user.lastName}", style = TextStyle(
                        fontSize = 20.sp,
                        fontWeight = FontWeight.SemiBold,
                        fontStyle = FontStyle.Normal
                    )
                )
            }
        }
    }

}

