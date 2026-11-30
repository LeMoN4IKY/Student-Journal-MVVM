package com.example.retrofitapplication.presentation.view

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun ButtonUI(onClick: () -> Unit, contentColor: Color = Color.White,
           containerColor: Color = Color.Blue,
           disabledContainerColor: Color = Color.Blue,
           disabledContentColor: Color = Color.White,
           text:@Composable () -> Unit, enabled: Boolean = true,
             modifier: Modifier = Modifier, contentPadding: PaddingValues = PaddingValues(horizontal = 8.dp, vertical = 0.dp)
){
    Button(onClick = {onClick()}, modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        enabled = enabled,
        contentPadding = contentPadding,
        colors = ButtonDefaults.buttonColors(
            containerColor,
            contentColor,
            disabledContainerColor,
            disabledContentColor
        )
    ) {
        text()
    }
}