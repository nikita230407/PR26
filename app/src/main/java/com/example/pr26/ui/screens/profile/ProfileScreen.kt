package com.example.pr26.ui.screens.profile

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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.automirrored.rounded.ReceiptLong
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CreditCard
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.Notifications
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.pr26.ui.components.AppTextField
import com.example.pr26.ui.components.BottomBar
import com.example.pr26.ui.components.AppButton
import com.example.pr26.ui.theme.Accent
import com.example.pr26.ui.theme.Background
import com.example.pr26.ui.theme.CardBackground
import com.example.pr26.ui.theme.Primary
import com.example.pr26.ui.theme.SoftBlue
import com.example.pr26.ui.theme.TextPrimary
import com.example.pr26.ui.theme.TextSecondary
import com.example.pr26.ui.theme.White
import com.example.pr26.viewmodel.AuthViewModel
import com.example.pr26.viewmodel.ProfileViewModel

@Composable
fun ProfileScreen(
    navController: NavController,
    authViewModel: AuthViewModel = viewModel(),
    profileViewModel: ProfileViewModel = viewModel()
) {
    val authState by authViewModel.uiState.collectAsState()
    val profileState by profileViewModel.uiState.collectAsState()

    LaunchedEffect(authState.user) {
        val u = authState.user ?: return@LaunchedEffect
        profileViewModel.setUser(u.email, u.password)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
            .safeDrawingPadding()
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 18.dp)
        ) {
            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "Профиль",
                fontSize = 30.sp,
                fontWeight = FontWeight.SemiBold,
                color = TextPrimary
            )

            Spacer(modifier = Modifier.height(14.dp))

            ProfileHeader(
                name = profileState.name,
                email = profileState.email.ifBlank { "guest@sneakers.ru" },
                bonusPoints = profileState.bonusPoints
            )

            Spacer(modifier = Modifier.height(14.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                StatCard(
                    title = "Заказы",
                    value = profileState.ordersCount.toString(),
                    icon = Icons.AutoMirrored.Rounded.ReceiptLong,
                    modifier = Modifier.weight(1f)
                )
                StatCard(
                    title = "Бонусы",
                    value = profileState.bonusPoints.toString(),
                    icon = Icons.Rounded.CreditCard,
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(18.dp))

            SectionTitle(text = "Контакты")

            Spacer(modifier = Modifier.height(10.dp))

            AppTextField(
                value = profileState.name,
                onValueChange = profileViewModel::updateName,
                label = "Имя"
            )

            Spacer(modifier = Modifier.height(12.dp))

            AppTextField(
                value = profileState.phone,
                onValueChange = profileViewModel::updatePhone,
                label = "Телефон"
            )

            Spacer(modifier = Modifier.height(18.dp))

            SectionTitle(text = "Аккаунт")

            Spacer(modifier = Modifier.height(10.dp))

            AppTextField(
                value = profileState.email,
                onValueChange = { profileViewModel.setUser(it, profileState.password) },
                label = "Email"
            )

            Spacer(modifier = Modifier.height(12.dp))

            AppTextField(
                value = profileState.password,
                onValueChange = { profileViewModel.setUser(profileState.email, it) },
                label = "Пароль"
            )

            Spacer(modifier = Modifier.height(18.dp))

            SectionTitle(text = "Настройки")

            Spacer(modifier = Modifier.height(10.dp))

            SettingRow(
                icon = Icons.Rounded.Notifications,
                title = "Push-уведомления",
                subtitle = "Статус заказа и доставка",
                checked = profileState.pushEnabled,
                onClick = profileViewModel::togglePush
            )

            Spacer(modifier = Modifier.height(10.dp))

            SettingRow(
                icon = Icons.Rounded.CreditCard,
                title = "Скидки и бонусы",
                subtitle = "Персональные акции",
                checked = profileState.saleAlertsEnabled,
                onClick = profileViewModel::toggleSaleAlerts
            )

            Spacer(modifier = Modifier.height(18.dp))

            if (profileState.isEditingAddress) {
                AddressEditor(
                    value = profileState.addressDraft,
                    onValueChange = profileViewModel::updateAddress,
                    onSave = profileViewModel::saveAddress,
                    onCancel = profileViewModel::cancelAddressEdit
                )
            } else {
                QuickAction(
                    icon = Icons.Rounded.LocationOn,
                    title = "Изменить адрес",
                    subtitle = profileState.address,
                    onClick = profileViewModel::startAddressEdit
                )
            }

            Spacer(modifier = Modifier.height(24.dp))
        }

        BottomBar(navController = navController)
    }
}

@Composable
private fun ProfileHeader(
    name: String,
    email: String,
    bonusPoints: Int
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(28.dp))
            .background(TextPrimary)
            .padding(18.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(64.dp)
                .clip(CircleShape)
                .background(Primary),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Rounded.Person,
                contentDescription = null,
                tint = White,
                modifier = Modifier.size(34.dp)
            )
        }

        Column(
            modifier = Modifier
                .weight(1f)
                .padding(start = 14.dp)
        ) {
            Text(
                text = name.ifBlank { "Покупатель" },
                style = MaterialTheme.typography.titleLarge,
                color = White,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(3.dp))
            Text(
                text = email,
                style = MaterialTheme.typography.bodyMedium,
                color = White.copy(alpha = 0.72f)
            )
        }

        Column(
            modifier = Modifier
                .clip(RoundedCornerShape(18.dp))
                .background(Accent)
                .padding(horizontal = 12.dp, vertical = 9.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = bonusPoints.toString(),
                style = MaterialTheme.typography.titleMedium,
                color = White,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "баллов",
                style = MaterialTheme.typography.labelSmall,
                color = White.copy(alpha = 0.86f)
            )
        }
    }
}

@Composable
private fun SectionTitle(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.titleMedium,
        color = TextPrimary,
        fontWeight = FontWeight.SemiBold
    )
}

@Composable
private fun StatCard(
    title: String,
    value: String,
    icon: ImageVector,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .shadow(8.dp, RoundedCornerShape(22.dp), clip = false)
            .clip(RoundedCornerShape(22.dp))
            .background(CardBackground)
            .padding(14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = Primary,
            modifier = Modifier
                .clip(RoundedCornerShape(14.dp))
                .background(SoftBlue)
                .padding(8.dp)
                .size(24.dp)
        )
        Column(modifier = Modifier.padding(start = 10.dp)) {
            Text(
                text = value,
                style = MaterialTheme.typography.titleLarge,
                color = TextPrimary,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = title,
                style = MaterialTheme.typography.bodySmall,
                color = TextSecondary
            )
        }
    }
}

@Composable
private fun SettingRow(
    icon: ImageVector,
    title: String,
    subtitle: String,
    checked: Boolean,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(22.dp))
            .background(CardBackground)
            .clickable(onClick = onClick)
            .padding(14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = Primary,
            modifier = Modifier
                .clip(RoundedCornerShape(14.dp))
                .background(SoftBlue)
                .padding(8.dp)
                .size(24.dp)
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .padding(start = 12.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = TextPrimary,
                fontWeight = FontWeight.SemiBold
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = TextSecondary
            )
        }

        Switch(
            checked = checked,
            onCheckedChange = { onClick() },
            colors = SwitchDefaults.colors(
                checkedThumbColor = White,
                checkedTrackColor = Primary
            )
        )
    }
}

@Composable
private fun QuickAction(
    icon: ImageVector,
    title: String,
    subtitle: String,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(22.dp))
            .background(Primary.copy(alpha = 0.1f))
            .clickable(onClick = onClick)
            .padding(14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = Primary,
            modifier = Modifier
                .clip(RoundedCornerShape(14.dp))
                .background(White)
                .padding(8.dp)
                .size(24.dp)
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .padding(start = 12.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = TextPrimary,
                fontWeight = FontWeight.SemiBold
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = TextSecondary
            )
        }

        Icon(
            imageVector = Icons.Rounded.Edit,
            contentDescription = null,
            tint = Primary,
            modifier = Modifier.size(22.dp)
        )
    }
}

@Composable
private fun AddressEditor(
    value: String,
    onValueChange: (String) -> Unit,
    onSave: () -> Unit,
    onCancel: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(22.dp))
            .background(CardBackground)
            .padding(14.dp)
    ) {
        Text(
            text = "Адрес доставки",
            style = MaterialTheme.typography.titleMedium,
            color = TextPrimary,
            fontWeight = FontWeight.SemiBold
        )

        Spacer(modifier = Modifier.height(10.dp))

        AppTextField(
            value = value,
            onValueChange = onValueChange,
            label = "Новый адрес"
        )

        Spacer(modifier = Modifier.height(12.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            Text(
                text = "Отмена",
                style = MaterialTheme.typography.labelLarge,
                color = TextSecondary,
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(16.dp))
                    .background(Background)
                    .clickable(onClick = onCancel)
                    .padding(vertical = 16.dp),
                textAlign = androidx.compose.ui.text.style.TextAlign.Center
            )

            Box(modifier = Modifier.weight(1f)) {
                AppButton(
                    text = "Сохранить",
                    enabled = value.isNotBlank(),
                    onClick = onSave
                )
            }
        }
    }
}
