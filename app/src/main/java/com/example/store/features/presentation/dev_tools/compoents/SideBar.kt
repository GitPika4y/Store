package com.example.store.features.presentation.dev_tools.compoents

import androidx.compose.foundation.LocalIndication
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color

@Composable
fun <T> SideBar(
    items: List<T>,
    selectedItem: T,
    onSelect: (T) -> Unit,
    itemPreview: @Composable (T) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier
    ) {
        items(items) { item ->
           Box(
               modifier = Modifier
                   .fillMaxWidth()
                   .clickable(
                       interactionSource = remember { MutableInteractionSource() },
                       indication = LocalIndication.current
                   ) { onSelect(item) }
                   .background(
                       if(item == selectedItem) Color.Gray else Color.Transparent
                   )
           ){
               itemPreview(item)
           }
        }
    }
}