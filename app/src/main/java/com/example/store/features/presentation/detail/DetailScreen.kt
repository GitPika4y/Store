package com.example.store.features.presentation.detail

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.store.features.presentation.Screens

@Composable
fun DetailScreen(
    args: Screens.Detail,
    state: DetailState,
    onInit: (dishId: Int) -> Unit,
    onEvent: (event: DetailEvent) -> Unit,
    navController: NavController,
    modifier: Modifier = Modifier,
) {

    LaunchedEffect(args.dishId) {
        onInit(args.dishId)
    }

    Box(modifier = modifier){

        //Exit Button
        FloatingActionButton(
            onClick = { navController.popBackStack() },
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(16.dp)
        ) {
            Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
        }

        //Content
        DetailContent(
            state,
            onEvent,
            Modifier.fillMaxSize()
        )
    }

}

