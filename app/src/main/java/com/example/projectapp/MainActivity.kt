package com.example.projectapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.projectapp.ui.theme.ProjectAppTheme
import com.example.projectapp.ui.theme.ScaffoldDemo

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ProjectAppTheme {
//                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
////                    Information(
////                        name = "Inheritance Micheal",
////                        address = "Number 20 Bethel Road",
////                        phoneNumber = "123456789",
////                        age = "35",
////                        modifier = Modifier.padding(innerPadding)
////                    )
//                }
                     LoadContent()
            }

        }
    }
}

@Composable
fun Information(
    name: String,
    address: String,
    phoneNumber: String,
    age: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(30.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Card (
            modifier = Modifier.background(color = Color.LightGray)
                .widthIn(max = 400.dp) // Constrain the card width
                .padding(16.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),

        ){
            Column (
                modifier = Modifier
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Image(
                    painter = painterResource(id = R.drawable.id),
                    "$name Profile Picture",
                    modifier = Modifier
                        .clip(CircleShape)
                        .size(100.dp),
                )
                Text(
                    name,
                    modifier = Modifier
                )
                Row {
                    Text(
                        age,
                        modifier = Modifier
                    )
                }
                Row{
                    Text(
                        address,
                        modifier = Modifier
                    )
                }
                Row{
                    Text(
                        phoneNumber,
                        modifier = Modifier
                    )
                }
                Button(
                    onClick = {},
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text("More")
                }
            }
        }
    }

}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ProjectAppTheme {

      ScaffoldDemo()
      //  LoadContent()
    }
}