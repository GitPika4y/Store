package com.example.store.features.presentation.cart.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.BitmapPainter
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.store.features.domain.model.cart.CartItem
import com.example.store.features.domain.model.cart.CartWithDish
import com.example.store.features.presentation.Screens
import com.example.store.features.presentation.cart.CartEvent
import com.example.store.features.presentation.dev_tools.compoents.LoadImage

@Composable
fun CartItemsList(
    itemsList: List<CartWithDish>,
    onEvent: (CartEvent) -> Unit,
    navController: NavController,
    modifier: Modifier = Modifier
) {

    if(itemsList.isEmpty()){
        Text("There is empty for now")
    }

    LazyColumn(
        modifier = modifier
    ) {
        items(itemsList){cwd->
            CartItem(
                item = cwd,
                onEvent = onEvent,
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(
                        interactionSource = remember { MutableInteractionSource()},
                        indication = null
                ) {
                    navController.navigate(Screens.Detail(cwd.dish.id))
                }
                    .padding(10.dp)
            )
            HorizontalDivider()
        }
    }
}

@Composable
fun CartItem(
    item: CartWithDish,
    onEvent: (CartEvent) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {

        //ImageBox
        Box(modifier = Modifier.aspectRatio(1f).weight(0.25f).clip(RoundedCornerShape(10.dp))){
            LoadImage(item.dish.imageUrl, Modifier.fillMaxSize())
        }

        //ItemInfo
        Column(modifier = Modifier.weight(0.4f)) {
            Text(item.dish.title, fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
            Text(item.dish.description, fontSize = 12.sp, maxLines = 2, overflow = TextOverflow.Ellipsis)
            Text("${item.dish.price} x ${item.cartItem.quantity}", fontSize = 12.sp, fontWeight = FontWeight.Bold)
        }

        //FunctionButtons
        Column (modifier = Modifier.weight(0.35f)) {
            //Total Price
            Text("Total: ${item.dish.price * item.cartItem.quantity}", fontWeight = FontWeight.Bold, fontSize = 12.sp)
            //QuantitySelector
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth())
            {
                Button(
                    onClick = { onEvent(CartEvent.DecreaseQuantity(item.dish.id))},
                    enabled = item.cartItem.quantity > 1,
                    shape = CircleShape,
                    modifier = Modifier.weight(1f)
                ) {
                    Text("-", textAlign = TextAlign.Center)
                }
                Text(item.cartItem.quantity.toString(), textAlign = TextAlign.Center, modifier = Modifier.weight(1f).padding(horizontal = 10.dp))
                Button(
                    onClick = { onEvent(CartEvent.IncreaseQuantity(item.dish.id))},
                    shape = CircleShape,
                    modifier = Modifier.weight(1f)
                ) {
                    Text("+", textAlign = TextAlign.Center)
                }
            }

            //RemoveFromCartButton
            Button(
                onClick = { onEvent(CartEvent.RemoveFromCart(item.cartItem))},
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Red
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Удалить", maxLines = 2, fontSize = 14.sp, textAlign = TextAlign.Center)
            }
        }
    }
}
