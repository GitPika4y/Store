package com.example.store.features.presentation.dev_tools.compoents

import android.media.MediaDrm.OnEventListener
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.store.features.domain.model.dish.Dish
import com.example.store.features.domain.model.dish.DishCategory
import com.example.store.features.presentation.dev_tools.DevToolsEvent
import com.example.store.features.presentation.dev_tools.DevToolsState

@Composable
fun DishForm(
    dish: Dish? = null,
    state: DevToolsState,
    onEvent: (DevToolsEvent) -> Unit
) {
    LaunchedEffect(dish) {
        onEvent(DevToolsEvent.SetDishTitle(dish?.title ?: ""))
        onEvent(DevToolsEvent.SetDishDescription(dish?.description ?: ""))
        onEvent(DevToolsEvent.SetDishPrice(dish?.price ?: 0.0))
        onEvent(DevToolsEvent.SetDishImageUrl(dish?.imageUrl ?: ""))

        val selectedCategory = state.categories.find { it.id == dish?.categoryId } //Если нашли по Id
            ?: state.categories.firstOrNull() //Если не нашли, то первый что есть

        selectedCategory?.let {
            onEvent(DevToolsEvent.SetCategory(it))
        }
    }

    Column {
        TextField(
            value = state.dishTitle,
            onValueChange = { onEvent(DevToolsEvent.SetDishTitle(it))},
            label = {Text("Название")}
        )
        TextField(
            value = state.dishDescription,
            onValueChange = { onEvent(DevToolsEvent.SetDishDescription(it))},
            label = {Text("Описание")}
        )
        TextField(
            value = state.dishPrice.toString(),
            onValueChange = { onEvent(DevToolsEvent.SetDishPrice(it.toDoubleOrNull() ?: 0.0))},
            label = {Text("Цена")}
        )
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            ImagePickerButton(
                onImageSelected = { localPath ->
                    onEvent(DevToolsEvent.SetDishImageUrl(localPath))},
                modifier = Modifier.weight(0.6f)
            )
            LoadImage(model = state.dishImageUrl, modifier = Modifier.aspectRatio(1f).weight(0.4f))
        }
        CategoriesDropdown(
            items = state.categories,
            onSelect = { onEvent(DevToolsEvent.SetCategory(it)) },
            selected = state.category,
            itemPreview = { Text(it.categoryName) },
        )
    }
}