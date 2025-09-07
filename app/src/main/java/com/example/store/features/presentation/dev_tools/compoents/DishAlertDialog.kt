package com.example.store.features.presentation.dev_tools.compoents

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.store.features.domain.model.dish.Dish
import com.example.store.features.domain.model.dish.DishCategory
import com.example.store.features.presentation.dev_tools.DevToolsEvent
import com.example.store.features.presentation.dev_tools.DevToolsState

@Composable
fun DishAlertDialog(
    dish: Dish? = null,
    state: DevToolsState,
    onEvent: (DevToolsEvent) -> Unit,
    onDismiss:()->Unit
) {

    AlertDialog(
        onDismissRequest = { onDismiss() },
        confirmButton = {
            Button(
                onClick = {
                    onEvent(DevToolsEvent.UpsertDish(dish?.id))
                    onDismiss()
                }
            ) {
                Text(if(dish == null) "Добавить" else "Изменить")
            }
        },
        title = { Text(text = if (dish != null) "Редактировать блюдо" else "Добавить блюдо")},
        text = {
            DishForm(
                dish = dish,
                state = state,
                onEvent = onEvent
            )
        }
    )
}