package com.example.store.features.presentation.listing.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.store.features.domain.model.dish.Dish
import com.example.store.features.presentation.dev_tools.compoents.LoadImage

@Composable
fun DishesList(
    dishes: List<Dish>,
    onSelect: (Int) -> Unit
) {

    val background = MaterialTheme.colorScheme.surface
    val lightShadow = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.2f) // светлый
    val darkShadow = Color.Black.copy(alpha = 0.3f) // тёмный

    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        verticalArrangement = Arrangement.spacedBy(10.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {

        items(dishes){dish ->
            DishItem(
                item = dish,
                modifier = Modifier
                    .aspectRatio(3/4f)
                    .clip(RoundedCornerShape(8.dp))
                    .drawBehind {
                        val shadowSize = 200.dp.toPx()
                        // верхний левый "свет"
                        drawRect(
                            brush = Brush.radialGradient(
                                colors = listOf(lightShadow, Color.Transparent),
                                center = Offset(0f, 0f),
                                radius = shadowSize
                            )
                        )
                        // нижний правый "тень"
                        drawRect(
                            brush = Brush.radialGradient(
                                colors = listOf(darkShadow, Color.Transparent),
                                center = Offset(size.width, size.height),
                                radius = shadowSize
                            )
                        )
                    }
                    .padding(10.dp),
                onSelect = onSelect
            )
        }
    }
}

@Composable
fun DishItem(
    item: Dish,
    onSelect: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
    ) {
        //ImageBox
        Box(modifier = Modifier.weight(0.6f)){
            LoadImage(model = item.imageUrl, modifier = Modifier.fillMaxSize())
        }
        //ContentBox
        Column(
            modifier = Modifier.weight(0.4f)
        ) {
            Text(item.title, fontWeight = FontWeight.SemiBold, fontSize = 24.sp)
            Text(item.price.toString(), fontWeight = FontWeight.Bold)
            Button(
                onClick = { onSelect(item.id) },
                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(16.dp))
            ) {
                Text("Подробнее")
            }
        }
    }
}
