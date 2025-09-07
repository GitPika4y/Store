package com.example.store.features.presentation.dev_tools.compoents

import androidx.compose.foundation.LocalIndication
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.store.features.domain.model.dish.DishCategory
import com.example.store.features.presentation.dev_tools.DevToolsEvent
import kotlin.math.exp

@Composable
fun CategoriesDropdown(
    items: List<DishCategory>,
    onSelect: (DishCategory)->Unit,
    selected: DishCategory,
    itemPreview: @Composable (DishCategory)->Unit,
    modifier: Modifier = Modifier
) {
    var expanded by remember { mutableStateOf(false) }

    Box(modifier = modifier) {
        // Кнопка/текст, показывающий выбранную категорию
        Text(
            text = selected.categoryName.ifEmpty { "Выберите категорию" },
            modifier = Modifier
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = LocalIndication.current
                ) { expanded = true }
        )

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
        ) {
            items.forEach { dishCategory ->
                DropdownMenuItem(
                    text = { itemPreview(dishCategory) },
                    onClick = {
                        onSelect(dishCategory)
                        expanded = false
                    }
                )
            }
        }
    }
}