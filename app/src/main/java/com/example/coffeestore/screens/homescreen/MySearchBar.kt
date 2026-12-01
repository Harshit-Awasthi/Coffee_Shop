package com.example.coffeestore.screens.homescreen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.coffeestore.R
import com.example.coffeestore.ui.theme.CoffeeBrown

@Preview(showBackground = true)
@Composable
fun MySearchBar()
{
    var searchText by remember { mutableStateOf("") }

    Row()
    {
        TextField(
            value="",
            onValueChange = {}
        )

        IconButton(onClick = {},
            modifier = Modifier.background(
                color = CoffeeBrown,
                shape= RoundedCornerShape(topStart = 0.dp, topEnd = 16.dp, bottomStart = 0.dp, bottomEnd = 16.dp)
            )) {
            Icon(painter = painterResource(R.drawable.regular_outline_filter),
                contentDescription = "filter")
        }
    }
}