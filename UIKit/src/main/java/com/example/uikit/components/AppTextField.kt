package com.example.uikit.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview
import com.example.uikit.theme.PinkGradient

/**
 * Универсальный компонент TextField.
 *
 * Дата создания: 22-12-2026
 * Автор создания: Участник №2
 */

@Preview(showBackground = true)
@Composable
fun PRAppTextField(){
    AppTextField(
        "Full Name",
        "",
        onValueChange = {}
    )
}

@Composable
fun AppTextField(
    header: String,
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
){
    BasicTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = Modifier.fillMaxWidth().then(modifier).padding(horizontal = 31.dp),
        decorationBox = {innerTextField ->
            if(value.isEmpty()){
                Text(header)
            }
            innerTextField()
        }


    )
    Spacer(modifier = Modifier.height(8.dp))
    Box(
        modifier = Modifier
            .then(modifier)
            .padding(horizontal = 31.dp)
            .fillMaxWidth()
            .height(1.dp)
            .background(PinkGradient)

    )
}