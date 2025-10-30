//package com.example.projectapp
//
//import androidx.compose.foundation.Image
//import androidx.compose.foundation.background
//import androidx.compose.foundation.border
//import androidx.compose.foundation.layout.Arrangement
//import androidx.compose.foundation.layout.Box
//import androidx.compose.foundation.layout.Column
//import androidx.compose.foundation.layout.PaddingValues
//import androidx.compose.foundation.layout.Row
//import androidx.compose.foundation.layout.fillMaxSize
//import androidx.compose.foundation.layout.height
//import androidx.compose.foundation.layout.padding
//import androidx.compose.foundation.layout.size
//import androidx.compose.foundation.layout.width
//import androidx.compose.foundation.lazy.LazyColumn
//import androidx.compose.foundation.shape.RoundedCornerShape
//import androidx.compose.material3.Button
//import androidx.compose.material3.ButtonDefaults
//import androidx.compose.material3.Card
//import androidx.compose.material3.CardDefaults
//import androidx.compose.material3.Text
//import androidx.compose.runtime.Composable
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.draw.clip
//import androidx.compose.ui.graphics.Color
//import androidx.compose.ui.graphics.RectangleShape
//import androidx.compose.ui.layout.ContentScale
//import androidx.compose.ui.res.painterResource
//import androidx.compose.ui.tooling.preview.Preview
//import androidx.compose.ui.unit.dp
//import androidx.compose.ui.unit.sp
//
//@Composable
//fun LoadApp(){
//    LazyColumn(
//        modifier = Modifier.fillMaxSize()
//            .background(Color.White),
//        verticalArrangement = Arrangement.spacedBy(8.dp),
//        horizontalAlignment = Alignment.CenterHorizontally,
//        contentPadding = PaddingValues(horizontal = 10.dp, vertical =10.dp)
//
//    ) {
//        items(20) {
//                index -> Album(title = "Song Title", artist = "Artist")
//        }
//    }
//}
//
//@Composable
//fun Album(
//    modifier: Modifier = Modifier,
//    title: String = "Song Title",
//    artist: String = "Artist"
//) {
//    // The Card itself
//    Card(
//        modifier = modifier
//            .fillMaxSize()
//            .width(300.dp)
//            .height(100.dp)
//            .padding(10.dp),
//        shape = RoundedCornerShape(10.dp),
//        colors = CardDefaults.cardColors(containerColor = Color.White),
//        elevation = CardDefaults.cardElevation(defaultElevation = 10.dp)
//    ) {
//        Row(
//            modifier = Modifier
//                .fillMaxSize()
//                .padding(horizontal = 12.dp, vertical = 8.dp),
//            verticalAlignment = Alignment.CenterVertically,
//            horizontalArrangement = Arrangement.SpaceBetween
//        ) {
//            // Album image
//            Image(
//                painter = painterResource(id = R.drawable.android),
//                contentDescription = "Album Art",
//                modifier = Modifier
//                    .size(60.dp)
//                    .clip(RoundedCornerShape(50.dp))
//                    .border(2.dp, Color.Black, RoundedCornerShape(50.dp)),
//                contentScale = ContentScale.Crop
//            )
//
//            // Song title + Artist
//            Column(
//                modifier = Modifier
//                    .weight(1f)   // fill remaining space
//                    .padding(start = 12.dp)
//            ) {
//                Text(
//                    text = title,
//                    fontSize = 18.sp,
//                    color = Color.Blue
//                )
//                Text(
//                    text = artist,
//                    fontSize = 14.sp,
//                    color = Color.Gray
//                )
//            }
//
//            // Play button
//            Button(
//                onClick = {},
//                shape = RoundedCornerShape(10.dp),
//                colors = ButtonDefaults.buttonColors(containerColor = Color.White),
//                border = androidx.compose.foundation.BorderStroke(1.dp, Color.Blue),
//                modifier = Modifier
//                    .width(80.dp)
//                    .height(40.dp)
//            ) {
//                Text("Play", color = Color.Blue)
//            }
//        }
//    }
//}
