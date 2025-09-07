package com.example.store.features.presentation.dev_tools.compoents

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import com.example.store.features.domain.model.dish.DishCategory
import com.example.store.features.presentation.dev_tools.DevToolsEvent
import com.example.store.features.presentation.dev_tools.DevToolsState

@Composable
fun CategoryAdd(
    state: DevToolsState,
    onEvent: (DevToolsEvent)->Unit
) {
    Column {
        Text("Добавить категорию товара")

        TextField(
            value = state.categoryName,
            onValueChange = {onEvent(DevToolsEvent.SetCategoryName(it))}
        )

        Button(
            onClick = {onEvent(DevToolsEvent.UpsertCategory)}
        ) {
            Text("Добавить")
        }
    }
}
