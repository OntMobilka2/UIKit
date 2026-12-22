package com.example.uikit.components

import android.util.Log
import androidx.compose.animation.core.VisibilityThreshold
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ComposableTarget
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.uikit.R
import com.example.uikit.theme.PinkGradient
import com.example.uikit.theme.White

/**
 * Универсальный компонент Timer.
 *
 * Дата создания: 22-12-2026
 * Автор создания: Участник №1
 */

@Preview(showBackground = true)
@Composable
fun PRAppTimer(){
    AppTimer()
}

@Composable
fun AppTimer(){
    Box(
        modifier = Modifier
            .padding(horizontal = 40.dp)
            .size(295.dp, 99.dp)
            .fillMaxWidth()
            .clip(RoundedCornerShape(10))
            .background(PinkGradient),
        contentAlignment = Alignment.Center
    ){
        Column(
            modifier = Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Timer", fontSize = 14.sp, fontWeight = FontWeight(400), color = White)

            Spacer(modifier = Modifier.height(14.dp))

            Text("00:00", fontSize = 30.sp, fontWeight = FontWeight(700), color = White)
        }
    }
}