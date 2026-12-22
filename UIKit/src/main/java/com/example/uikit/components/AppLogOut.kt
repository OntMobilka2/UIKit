package com.example.uikit.components

import android.util.Log
import com.example.uikit.R
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.Transparent
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.uikit.theme.PinkEnd
import com.example.uikit.theme.PinkGradient
import com.example.uikit.theme.White

/**
 * Универсальный компонент кнопки Logout.
 *
 * Дата создания: 22-12-2026
 * Автор создания: Участник №1
 */

@Preview(showBackground = true)
@Composable
fun PRAppLogOut(){
    AppLogOut(
        onClick = {}
    )
}
@Composable
fun AppLogOut(
    onClick: () -> Unit

){
    Box(
        modifier = Modifier.size(89.dp, 24.dp)
            .fillMaxWidth()
            .clickable{
                Log.i("AppLogOut", "[AppLogOut] = клик по Logout")
                onClick()
            }

            .clip(RoundedCornerShape(100))
            .background(Color.Transparent),
        contentAlignment = Alignment.Center
    ){
        Row(
            modifier = Modifier.padding(horizontal = 1.dp),
            verticalAlignment = Alignment.CenterVertically

        ){
            Icon(
                painter = painterResource(R.drawable.logout_icon),
                contentDescription = null,
                tint = PinkEnd

                )
            Spacer(modifier = Modifier.width(10.dp))

            Text("Logout")
        }

    }

}