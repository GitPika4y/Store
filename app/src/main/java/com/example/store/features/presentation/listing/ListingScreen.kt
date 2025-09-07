package com.example.store.features.presentation.listing

import androidx.compose.foundation.layout.Box
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavController

@Composable
fun ListingScreen(
    state: ListingState,
    onEvent: (ListingEvent) -> Unit,
    navController: NavController,
    modifier: Modifier = Modifier
) {

    Box(modifier = modifier){
        ListingContent(
            state,
            onEvent,
            navController
        )
    }

}

