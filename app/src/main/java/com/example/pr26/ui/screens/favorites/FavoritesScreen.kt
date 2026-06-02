package com.example.pr26.ui.screens.favorites

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.LocalMall
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.pr26.data.fake.FakeData
import com.example.pr26.ui.components.BottomBar
import com.example.pr26.ui.components.EmptyState
import com.example.pr26.ui.components.ProductGrid
import com.example.pr26.ui.theme.Accent
import com.example.pr26.ui.theme.Background
import com.example.pr26.ui.theme.CardBackground
import com.example.pr26.ui.theme.Primary
import com.example.pr26.ui.theme.TextPrimary
import com.example.pr26.ui.theme.TextSecondary
import com.example.pr26.ui.theme.White
import com.example.pr26.viewmodel.CartViewModel
import com.example.pr26.viewmodel.FavoritesViewModel

@Composable
fun FavoritesScreen(
    navController: NavController,
    favoritesViewModel: FavoritesViewModel = viewModel(),
    cartViewModel: CartViewModel = viewModel()
) {
    val favorites = favoritesViewModel.favorites.toSet()
    val products = FakeData.products.filter { favorites.contains(it.id) }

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
                text = "Избранное",
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
            )

            Spacer(modifier = Modifier.height(14.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(28.dp))
                    .background(Primary)
                    .padding(18.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Rounded.Favorite,
                    contentDescription = null,
                    tint = White,
                    modifier = Modifier
                        .clip(RoundedCornerShape(18.dp))
                        .background(Accent)
                        .padding(12.dp)
                        .size(30.dp)
                )

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .padding(start = 14.dp)
                ) {
                    Text(
                        text = "${products.size} сохранено",
                        style = MaterialTheme.typography.titleLarge,
                        color = White,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Любимые товары всегда под рукой",
                        style = MaterialTheme.typography.bodyMedium,
                        color = White.copy(alpha = 0.76f)
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(20.dp))
                    .background(CardBackground)
                    .padding(14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Rounded.LocalMall,
                    contentDescription = null,
                    tint = Primary,
                    modifier = Modifier.size(24.dp)
                )
                Text(
                    text = if (products.isEmpty()) "Добавьте товары с главной или из каталога" else "Можно быстро добавить в корзину прямо отсюда",
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextSecondary,
                    modifier = Modifier.padding(start = 10.dp)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            if (products.isEmpty()) {
                EmptyState(
                    text = "Пока ничего нет в избранном",
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(24.dp))
                        .background(CardBackground)
                )
            } else {
                ProductGrid(
                    products = products,
                    isFavorite = favoritesViewModel::isFavorite,
                    inCart = cartViewModel::inCart,
                    onToggleFavorite = favoritesViewModel::toggle,
                    onAddToCart = cartViewModel::add,
                    modifier = Modifier.fillMaxSize()
                )
            }
        }

        BottomBar(navController = navController)
    }
}
