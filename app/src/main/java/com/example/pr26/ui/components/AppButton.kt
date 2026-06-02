package com.example.pr26.ui.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.pr26.ui.theme.Primary
import com.example.pr26.ui.theme.White

@Composable
fun AppButton(
    text: String,
    enabled: Boolean = true,
    onClick: () -> Unit
) {

    Button(
        onClick = onClick,

        enabled = enabled,

        shape = RoundedCornerShape(18.dp),

        colors = ButtonDefaults.buttonColors(
            containerColor = Primary,
            contentColor = White
        ),

        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp)
    ) {

        Text(text = text)
    }
}
