package com.example.projectapp

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun Profile(navController: NavController, modifier: Modifier = Modifier){
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxSize()
            .padding(10.dp)
    ) {
        Text(
            "Profile Screen",
            fontSize = 30.sp,
            fontWeight = FontWeight.ExtraBold,
        )
        Button(
            onClick = {
                navController.navigate(Screen.Setting.route)
            }
        ) {
            Text("Go to Setting")
        }
        Button(
            onClick = { navController.navigate(Screen.Home.route)
            }
        ) {
            Text("Go to Home")
        }
    }
}