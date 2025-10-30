package com.example.projectapp




import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.tv.material3.Text



@Composable
fun FullScreen(modifier: Modifier = Modifier){
    Column(
        modifier = Modifier.fillMaxHeight()
    ) {
        NavBar()
        Bar()
    }
}


@Composable
fun NavBar(modifier: Modifier = Modifier){
    Column(
        modifier = Modifier
        .fillMaxWidth()
        .height(130.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier
                .background(Color(0xffffefd5))
                .fillMaxWidth()
                .height(65.dp)
        ){
            Image(
                painterResource(R.drawable.id),
                contentDescription = "Profile Picture",
                modifier = Modifier
                    .size(54.dp)
                    .clip(RoundedCornerShape(50.dp))
            )
            Text(
                "Unfriend",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
//                color = Color.White
            )
            Image(
                painterResource(R.drawable.search),
                contentDescription = "Profile Picture",
                modifier = Modifier
                    .size(54.dp)

            )
        }
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceEvenly,
            modifier = Modifier
                .background(color = Color.White)
                .fillMaxWidth()
                .height(65.dp)
        ){
            Text(
                "Following",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,

            )

            Text(
                "Popular",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                "Recent",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )

        }
    }
}

@Composable
fun Bar(modifier: Modifier = Modifier) {
    Row (
        modifier= Modifier.fillMaxWidth()
            .background(Color(0xffffefd5))
            .height(80.dp)
            .clip(shape = RoundedCornerShape(bottomStart = 30.dp, bottomEnd = 30.dp)),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically,
    ){
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            Image(
                painter = painterResource(R.drawable.home),
                "Home Menu",
                modifier = Modifier
                    .size(50.dp)
                    .padding(8.dp)

            )
            Text(
                "Home"
            )
        }
        Column (
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            Image(
                painter = painterResource(R.drawable.search),
                "Search Menu",
                modifier = Modifier
                    .size(50.dp)
                    .padding(8.dp)
            )
            Text(
                "Search"
            )
        }
        Column (
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            Image(
                painter = painterResource(R.drawable.category),
                "Category Menu",
                modifier = Modifier
                    .size(50.dp)
                    .padding(8.dp)
            )
            Text(
                "Category"
            )

        }
        Column (
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            Image(
                painter = painterResource(R.drawable.cart),
                "Cart Menu",
                modifier = Modifier
                    .size(50.dp)
                    .padding(8.dp)
            )
            Text(
                "Cart"
            )
        }
        Column (
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            Image(
                painter = painterResource(R.drawable.user),
                "User Account Menu",
                modifier = Modifier
                    .size(50.dp)
                    .padding(8.dp),
            )
            Text(
                "Account"
            )
        }
    }
}