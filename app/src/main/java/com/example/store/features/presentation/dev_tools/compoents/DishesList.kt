package com.example.store.features.presentation.dev_tools.compoents

import androidx.compose.foundation.Image
import androidx.compose.foundation.LocalIndication
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalAccessibilityManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import coil3.compose.rememberAsyncImagePainter
import coil3.request.ImageRequest
import coil3.request.ImageResult
import coil3.request.crossfade
import coil3.size.Scale
import com.example.store.R
import com.example.store.features.domain.model.dish.Dish
import com.example.store.features.domain.model.dish.DishCategory
import com.example.store.features.domain.model.dish.DishWithCategory
import com.example.store.features.presentation.dev_tools.DevToolsEvent
import com.example.store.features.presentation.dev_tools.DevToolsState
import java.io.File

@Composable
fun DishesList(
    items: List<DishWithCategory>,
    state: DevToolsState,
    onEvent: (DevToolsEvent) -> Unit,
    modifier: Modifier = Modifier
) {

    var editingDish by remember { mutableStateOf<Dish?>(null) }

    LazyColumn(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        items(items) { categoryWithDishes ->

            categoryWithDishes.dishes.forEach { dish ->
                DishItem(
                    item = dish,
                    onCLick = { editingDish = dish },
                    modifier = Modifier.aspectRatio(16 / 9f),
                    category = categoryWithDishes.dishCategory,
                )
            }
        }
    }

    editingDish?.let { dish ->
        DishAlertDialog(
            dish = dish,
            state = state,
            onEvent = onEvent,
            onDismiss = { editingDish = null },
        )
    }
}

@Composable
fun DishItem(
    item: Dish,
    category: DishCategory,
    onCLick:() -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.clickable(
            interactionSource = remember { MutableInteractionSource() },
            indication = LocalIndication.current
        ) { onCLick() }
    ){

        //ImageBox
        Box(modifier = Modifier.weight(0.5f)){
            LoadImage(model = item.imageUrl, modifier = Modifier.fillMaxSize())
        }
        //ContentBox
        Column(
            modifier = Modifier.weight(0.5f)
        ) {
            Text(text = category.categoryName, fontWeight = FontWeight.Light)
            Text(text = item.title, fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Text(text = item.description, fontSize = 14.sp)
            Text(text = item.price.toString(), fontWeight = FontWeight.W600)
        }
    }
}