package com.example.store.features.presentation.dev_tools

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.store.features.domain.model.dish.DishWithCategory

@Composable
fun DevToolsScreen(
    state: DevToolsState,
    onEvent: (DevToolsEvent) -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
    ) {
        DevToolsContent(
            state = state,
            onEvent = onEvent
        )
    }
}


