package com.example.store.features.presentation.cart

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.store.features.presentation.cart.components.CartItemsList

@Composable
fun CartContent(
    state: CartState,
    onEvent: (CartEvent)->Unit,
    navController: NavController,
    modifier: Modifier = Modifier
) {

    Column(
        modifier = modifier
    ) {

        Text(
            text = "Cart",
            fontSize = 24.sp,
            fontStyle = FontStyle.Italic,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )

        CartItemsList(
            itemsList = state.cartItems,
            onEvent = onEvent,
            navController = navController,
            modifier = Modifier.fillMaxSize()
        )
    }
}

