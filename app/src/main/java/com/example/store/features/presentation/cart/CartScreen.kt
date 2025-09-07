package com.example.store.features.presentation.cart

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavController

@Composable
fun CartScreen(
    state: CartState,
    onEvent: (CartEvent)->Unit,
    navController: NavController,
    modifier: Modifier = Modifier
) {

    Box(
        modifier = modifier
    ){
        CartContent(
            state,
            onEvent,
            navController = navController,
            modifier = Modifier.fillMaxSize()
        )
    }
}