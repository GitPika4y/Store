package com.example.store.features.presentation.listing.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.store.features.domain.model.dish.DishCategory

@Composable
fun FiltersElement(
    filterItems: List<DishCategory>,
    selectedCategoryId: Int?,
    onSelect: (Int?)->Unit,
    modifier: Modifier = Modifier
) {

    LazyVerticalGrid(
        columns = GridCells.Fixed(3),
        modifier = modifier
    ) {
        item {
            FilterItem(
                filterItem = DishCategory(-1,"All"),
                isSelected = selectedCategoryId == null,
                onSelect = {onSelect(null)},
            )
        }
        items(filterItems){ categoryItem ->
            FilterItem(
                filterItem = categoryItem,
                onSelect = onSelect,
                isSelected = categoryItem.id == selectedCategoryId,
            )
        }
    }
}

@Composable
fun FilterItem(
    filterItem: DishCategory,
    isSelected: Boolean,
    onSelect: (Int) -> Unit,
    modifier: Modifier = Modifier
) {

    Box(
        modifier = modifier
            .background(if(!isSelected) Color.Gray.copy(0.6f) else Color.Red)
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null
            ) {
                onSelect(filterItem.id)
            }
    ){
        Text(
            text = filterItem.categoryName,
            modifier = Modifier.align(Alignment.Center).padding(vertical = 8.dp),
            fontSize = 18.sp,
            color = if(!isSelected) Color.Black else Color.White,
        )
    }
}