package com.example.store.features.presentation.listing

import androidx.compose.foundation.gestures.snapping.SnapPosition
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.store.features.domain.model.dish.Dish
import com.example.store.features.presentation.Screens
import com.example.store.features.presentation.listing.components.DishesList
import com.example.store.features.presentation.listing.components.FiltersElement

@Composable
fun ListingContent(
    state: ListingState,
    onEvent: (ListingEvent) -> Unit,
    navController: NavController,
) {

    Column(
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {

        Text(
            text = "A REALLY cool store",
            fontSize = 28.sp,
            fontWeight = FontWeight.SemiBold,
            letterSpacing = 5.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )

        Text(
            text = "Product's categories",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            fontStyle = FontStyle.Italic
        )

        FiltersElement(
            filterItems = state.categories,
            selectedCategoryId = state.selectedCategoryId,
            onSelect = { onEvent(ListingEvent.SetCategoryFilter(it)) },
            modifier = Modifier
                .padding(16.dp)
                .clip(RoundedCornerShape(16.dp))
        )

        Text(
            text = "Products",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            fontStyle = FontStyle.Italic
        )

        DishesList(
            dishes = state.dishes,
            onSelect = {navController.navigate(Screens.Detail(it))}
        )
    }
}

