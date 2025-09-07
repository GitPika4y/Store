package com.example.store.features.presentation.dev_tools

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.focusModifier
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.store.features.domain.model.dish.DishWithCategory
import com.example.store.features.presentation.dev_tools.DevToolsAction
import com.example.store.features.presentation.dev_tools.DevToolsEvent
import com.example.store.features.presentation.dev_tools.DevToolsState
import com.example.store.features.presentation.dev_tools.compoents.CategoryAdd
import com.example.store.features.presentation.dev_tools.compoents.DishAdd
import com.example.store.features.presentation.dev_tools.compoents.DishesList
import com.example.store.features.presentation.dev_tools.compoents.SideBar


@Composable
fun DevToolsContent(
    state: DevToolsState,
    onEvent: (DevToolsEvent) -> Unit,
    modifier: Modifier = Modifier
) {

    Column(
        modifier = modifier
            .fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {

        SideBar(
            items = state.actions,
            selectedItem = state.selectedAction,
            onSelect = { onEvent(DevToolsEvent.ChangeAction(it)) },
            itemPreview = { Text(it.displayName, fontSize = 24.sp, fontStyle = FontStyle.Italic) },
        )

        Box{
            when(state.selectedAction){
                DevToolsAction.DISH_ADD -> {
                    DishAdd(
                        state = state,
                        onEvent = onEvent
                    )
                }
                DevToolsAction.CATEGORY_ADD -> {
                    CategoryAdd(
                        state = state,
                        onEvent = onEvent
                    )
                }
                DevToolsAction.DISHES_LIST -> {
                    DishesList(
                        items = state.dishes,
                        state = state,
                        onEvent = onEvent,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }
    }
}




