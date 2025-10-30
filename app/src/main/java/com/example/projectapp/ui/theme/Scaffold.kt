package com.example.projectapp.ui.theme


import android.annotation.SuppressLint
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.projectapp.Bar
import com.example.projectapp.LoadContent
import com.example.projectapp.NavBar


@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ScaffoldDemo(modifier: Modifier = Modifier){
    Scaffold(
        topBar = @androidx.compose.runtime.Composable {
            NavBar()
        },
        bottomBar = {
            Bar()
        }

    ){
        LoadContent()
    }
}

