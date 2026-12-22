package com.example.uikit.components

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.font.FontWeight.Companion.Bold
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.uikit.theme.PinkGradient

/**
 * Универсальный компонент кнопки.
 *
 * Дата создания: 22-12-2026
 * Автор создания: Участник №2
 */


@Preview(showBackground = true)
@Composable
fun PRAppButton(){
    AppButton(
        "Let's Combat!",
        onClick = {}
    )
}

@Composable
fun AppButton(
    text: String,
    onClick:() -> Unit,

){
    Box(
        modifier = Modifier
            .padding(horizontal = 82.dp)
            .fillMaxWidth()
            .clip(RoundedCornerShape(100))
            .background(PinkGradient)
            .clickable{
                Log.i("AppButton", "[AppButton] = клик по AppButton")
                onClick()}
            .height(58.dp),
        contentAlignment = Alignment.Center
    ){
        Text(text,
            fontSize = 14.sp,
            color = Color.White,
            fontWeight = FontWeight.Bold)
    }
}