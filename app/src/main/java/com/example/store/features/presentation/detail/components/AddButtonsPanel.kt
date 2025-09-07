package com.example.store.features.presentation.detail.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.store.features.presentation.detail.DetailEvent
import com.example.store.features.presentation.detail.DetailState

@Composable
fun AddButtonsPanel(
    state: DetailState,
    onEvent: (DetailEvent) -> Unit,
    modifier: Modifier = Modifier
) {

    if(state.cartItem == null){
        Button(
            onClick = { onEvent(DetailEvent.AddToCart) },
            modifier = modifier
        ) {
            Text("Добавить в корзину")
        }
    } else {
        Row(
            modifier = modifier,
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Button(
                onClick = { onEvent(DetailEvent.DecreaseQuantity)},
                enabled = state.canDecrease
            ) {
                Text("-")
            }
            Text("${state.cartItem.quantity}", Modifier.padding(horizontal = 10.dp))
            Button(
                onClick = { onEvent(DetailEvent.IncreaseQuantity)}
            ) {
                Text("+")
            }
        }
    }
}
