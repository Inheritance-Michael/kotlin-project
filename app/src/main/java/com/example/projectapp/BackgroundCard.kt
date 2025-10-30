package com.example.projectapp

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.tv.material3.Surface
import androidx.tv.material3.Text


@Composable
fun LoadContent(modifier: Modifier = Modifier){
    LazyRow(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color(0xFF030d1c)),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ){
       val listOfPicture = listOf(
           R.drawable.fowl,
           R.drawable.lazy,
           R.drawable.math,
           R.drawable.naviblue,
           R.drawable.pink,
           R.drawable.rabbit
       )
        val listOfDescription = listOf(
            "Monster",
            "Work Time",
            "Solution",
            "Sweet Peat",
            "Star Boy",
            "Sunny Day"
        )

        for (i in listOfPicture){
            item{
                Cards(
                    i, listOfDescription[listOfPicture.indexOf(i)],
                )
            }
        }
    }
}

@Composable
fun Cards(image: Int, description: String, modifier: Modifier = Modifier) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        tonalElevation = 12.dp,
        modifier = Modifier
            .width(370.dp)
            .height(600.dp)
            .padding(5.dp)
    ) {
        Box{


            Image(
                painterResource(image),
                contentDescription = "Photo Card",
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()



            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .alpha(0.4f)
                    .background(Color.Black)
            )
            Text(
                description,
                color = Color.White,
                fontSize = 34.sp,
                fontWeight = FontWeight.Light,
                modifier = Modifier.align(Alignment.BottomCenter)
            )
        }
    }
}


