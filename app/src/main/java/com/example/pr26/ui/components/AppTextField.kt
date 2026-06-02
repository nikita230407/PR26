package com.example.pr26.ui.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.pr26.ui.theme.Border
import com.example.pr26.ui.theme.Primary

@Composable
fun AppTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    error: String? = null
) {

    OutlinedTextField(
        value = value,

        onValueChange = onValueChange,

        label = {
            Text(text = label)
        },

        singleLine = true,

        shape = RoundedCornerShape(18.dp),

        colors = OutlinedTextFieldDefaults.colors(
            focusedContainerColor = Color.White,
            unfocusedContainerColor = Color.White,
            focusedBorderColor = Primary.copy(alpha = 0.6f),
            unfocusedBorderColor = Border.copy(alpha = 0.8f),
            cursorColor = Primary
        ),

        isError = error != null,

        modifier = Modifier
            .fillMaxWidth()
    )

    if (error != null) {

        Text(
            text = error,

            modifier = Modifier.padding(
                top = 4.dp,
                start = 4.dp
            )
        )
    }
}
