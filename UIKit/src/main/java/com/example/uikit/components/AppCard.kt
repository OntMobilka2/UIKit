package com.example.uikit.components


import android.util.Log
import com.example.uikit.R
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.uikit.theme.PinkGradient
import com.example.uikit.theme.White

/**
 * Универсальный компонент карточки.
 *
 * Дата создания: 22-12-2026
 * Автор создания: Участник №1
 */


@Preview(showBackground = true)
@Composable
fun PRAppCard(){
    AppCard(
        "Schedule",
        "Easily schedule event/games\n" +
                "then find like minded players for battle. You up for it?",
        image = R.drawable.image_1,
        R.drawable.arrow,
        onClick = {}
    )
}

@Composable
fun AppCard(
    text: String,
    description: String,
    image: Int,
    arrow: Int,
    onClick: () -> Unit
){
    Box(
        modifier = Modifier
            .padding(horizontal = 30.dp)
            .fillMaxWidth()
            .clip(RoundedCornerShape(10))
            .background(PinkGradient)
            .clickable{
                Log.i("AppCard", "[AppCard] = клик по AppCard")
                onClick()}
        ,
    ){
        Column(
            modifier = Modifier
                .padding(start = 24.dp, top = 30.dp, end = 140.dp)
                .height(169.dp),
        ){
            Text(text, fontSize = 12.sp, fontWeight = FontWeight(700), color = White)
            Spacer(modifier = Modifier.height(10.dp))
            Text(description, fontSize = 10.sp, fontWeight = FontWeight(400), color = White)
        }

        Image(
            painter = painterResource(image),
            contentDescription = null,
            modifier = Modifier
                .padding(top = 40.dp, end = 22.dp)
                .size(112.dp, 107.dp)
                .align(Alignment.CenterEnd)
        )

        Image(
            painter = painterResource(arrow),
            contentDescription = null,
            modifier = Modifier
                .padding(start = 24.dp, bottom = 30.dp)
                .size(14.dp, 9.dp)
                .align(Alignment.BottomStart)

        )
    }
}