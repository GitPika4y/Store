package com.example.store.features.presentation.detail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil3.compose.AsyncImage
import com.example.store.features.domain.model.dish.Dish
import com.example.store.features.presentation.detail.components.AddButtonsPanel
import com.example.store.features.presentation.dev_tools.compoents.LoadImage

@Composable
fun DetailContent(
    state: DetailState,
    onEvent: (event: DetailEvent) -> Unit,
    modifier: Modifier = Modifier
) {

    val dish = state.currentDish

    dish?.let { dishInfo ->

        Box(
            modifier = modifier
        ){
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.Center
            ) {
                LoadImage(model = dishInfo.imageUrl, Modifier.fillMaxWidth().aspectRatio(16/9f))
                Text(text = dishInfo.title, fontSize = 26.sp, fontWeight = FontWeight.SemiBold)
                Text(text = dishInfo.price.toString(), fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Text(text = dishInfo.description, fontSize = 18.sp)
            }

            AddButtonsPanel(
                state,
                onEvent,
                Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
            )
        }
    }

}