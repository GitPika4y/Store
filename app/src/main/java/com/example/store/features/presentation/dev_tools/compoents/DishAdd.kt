package com.example.store.features.presentation.dev_tools.compoents

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.rememberGraphicsLayer
import androidx.room.util.TableInfo
import com.example.store.features.presentation.dev_tools.DevToolsEvent
import com.example.store.features.presentation.dev_tools.DevToolsState

@Composable
fun DishAdd(
    state: DevToolsState,
    onEvent: (DevToolsEvent)->Unit
) {

    Column {
        DishForm(
            state = state,
            onEvent = onEvent,
        )
        Button(
            onClick = { onEvent(DevToolsEvent.UpsertDish()) }
        ) {
            Text("Добавить")
        }
    }
}

