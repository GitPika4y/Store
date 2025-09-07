package com.example.store.features.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import com.example.store.features.presentation.Screens

@Composable
fun BottomBar(
    navController: NavController,
    modifier: Modifier = Modifier
) {
    Row(
        horizontalArrangement = Arrangement.SpaceAround,
        modifier = Modifier.fillMaxWidth()
    ) {
        //--LISTING--
        IconButton(
            onClick = { navController.navigate(Screens.Listing) },
        ) {
            Icon(imageVector = Icons.Default.Home, contentDescription = "Home")
        }
        //--CART--
        IconButton(
            onClick = { navController.navigate(Screens.Cart)}
        ) {
            Icon(imageVector = Icons.Default.ShoppingCart, contentDescription = "Cart")
        }
        //--DEVTOOLS--
        IconButton(
            onClick = {navController.navigate(Screens.DevTools)}
        ) {
            Icon(imageVector = Icons.Default.Build, contentDescription = "Devtools")
        }
    }
}