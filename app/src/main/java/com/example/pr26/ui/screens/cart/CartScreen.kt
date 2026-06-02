package com.example.pr26.ui.screens.cart

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.LocalShipping
import androidx.compose.material.icons.rounded.ShoppingCart
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.pr26.ui.components.AppButton
import com.example.pr26.ui.components.BottomBar
import com.example.pr26.ui.components.EmptyState
import com.example.pr26.ui.components.QuantitySelector
import com.example.pr26.ui.theme.Accent
import com.example.pr26.ui.theme.Background
import com.example.pr26.ui.theme.CardBackground
import com.example.pr26.ui.theme.Primary
import com.example.pr26.ui.theme.SoftBlue
import com.example.pr26.ui.theme.TextPrimary
import com.example.pr26.ui.theme.TextSecondary
import com.example.pr26.ui.theme.White
import com.example.pr26.viewmodel.CartViewModel

@Composable
fun CartScreen(
    navController: NavController,
    cartViewModel: CartViewModel = viewModel()
) {
    val items = cartViewModel.items
    val totalItems = items.sumOf { it.quantity }
    val totalPrice = cartViewModel.totalPrice()
    val deliveryPrice = if (totalPrice >= 300.0 || items.isEmpty()) 0 else 25
    val finalPrice = totalPrice.toInt() + deliveryPrice

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
            .safeDrawingPadding()
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 18.dp)
        ) {
            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "Корзина",
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
            )

            Spacer(modifier = Modifier.height(14.dp))

            CartHero(
                totalItems = totalItems,
                totalPrice = totalPrice.toInt()
            )

            Spacer(modifier = Modifier.height(14.dp))

            if (items.isEmpty()) {
                EmptyState(
                    text = "Корзина пустая. Добавьте товары из каталога",
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(24.dp))
                        .background(CardBackground)
                )
            } else {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    items(items, key = { it.product.id }) { item ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .shadow(8.dp, RoundedCornerShape(24.dp), clip = false)
                                .clip(RoundedCornerShape(24.dp))
                                .background(CardBackground)
                                .padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(82.dp)
                                    .clip(RoundedCornerShape(22.dp))
                                    .background(SoftBlue),
                                contentAlignment = Alignment.Center
                            ) {
                                Image(
                                    painter = painterResource(item.product.imageRes),
                                    contentDescription = item.product.title,
                                    modifier = Modifier.size(68.dp)
                                )
                            }

                            Column(
                                modifier = Modifier
                                    .weight(1f)
                                    .padding(start = 12.dp)
                            ) {
                                Text(
                                    text = item.product.title,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = TextPrimary,
                                    fontWeight = FontWeight.SemiBold
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = item.product.category,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = TextSecondary
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = "${(item.product.price * item.quantity).toInt()} ₽",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = Primary,
                                    fontWeight = FontWeight.Bold
                                )
                            }

                            Column(horizontalAlignment = Alignment.End) {
                                Icon(
                                    imageVector = Icons.Rounded.DeleteOutline,
                                    contentDescription = "Удалить",
                                    tint = Accent,
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(13.dp))
                                        .background(Accent.copy(alpha = 0.12f))
                                        .clickable { cartViewModel.remove(item.product.id) }
                                        .padding(8.dp)
                                        .size(21.dp)
                                )
                                Spacer(modifier = Modifier.height(12.dp))
                                QuantitySelector(
                                    quantity = item.quantity,
                                    onMinus = { cartViewModel.decrease(item.product.id) },
                                    onPlus = { cartViewModel.increase(item.product.id) }
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(26.dp))
                        .background(CardBackground)
                        .padding(16.dp)
                ) {
                    SummaryLine(label = "Товары", value = "${totalPrice.toInt()} ₽")
                    Spacer(modifier = Modifier.height(8.dp))
                    SummaryLine(
                        label = "Доставка",
                        value = if (deliveryPrice == 0) "Бесплатно" else "$deliveryPrice ₽",
                        highlighted = deliveryPrice == 0
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "Итого",
                            style = MaterialTheme.typography.titleLarge,
                            color = TextPrimary,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.weight(1f))
                        Text(
                            text = "$finalPrice ₽",
                            style = MaterialTheme.typography.headlineSmall,
                            color = Primary,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(18.dp))
                            .background(SoftBlue)
                            .padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.LocalShipping,
                            contentDescription = null,
                            tint = Primary,
                            modifier = Modifier.size(22.dp)
                        )
                        Text(
                            text = if (deliveryPrice == 0) "Доставка уже бесплатная" else "До бесплатной доставки осталось ${(300 - totalPrice).toInt()} ₽",
                            style = MaterialTheme.typography.bodyMedium,
                            color = TextSecondary,
                            modifier = Modifier.padding(start = 10.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    AppButton(
                        text = "Оформить заказ",
                        onClick = cartViewModel::clear
                    )
                }
            }
        }

        BottomBar(navController = navController)
    }
}

@Composable
private fun CartHero(
    totalItems: Int,
    totalPrice: Int
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(28.dp))
            .background(Primary)
            .padding(18.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = Icons.Rounded.ShoppingCart,
            contentDescription = null,
            tint = White,
            modifier = Modifier
                .clip(RoundedCornerShape(18.dp))
                .background(Color.White.copy(alpha = 0.16f))
                .padding(12.dp)
                .size(32.dp)
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .padding(start = 14.dp)
        ) {
            Text(
                text = if (totalItems == 0) "Пока пусто" else "$totalItems товаров",
                style = MaterialTheme.typography.titleLarge,
                color = White,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = if (totalItems == 0) "Соберите свой заказ" else "Сумма товаров: $totalPrice ₽",
                style = MaterialTheme.typography.bodyMedium,
                color = White.copy(alpha = 0.76f)
            )
        }
    }
}

@Composable
private fun SummaryLine(
    label: String,
    value: String,
    highlighted: Boolean = false
) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyLarge,
            color = TextSecondary
        )
        Spacer(modifier = Modifier.weight(1f))
        Text(
            text = value,
            style = MaterialTheme.typography.bodyLarge,
            color = if (highlighted) Primary else TextPrimary,
            fontWeight = FontWeight.SemiBold
        )
    }
}
