package com.example.projectapp

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp


@Composable
fun Display(modifier: Modifier = Modifier){
    val num = remember { mutableIntStateOf(0) }

    Column (
        modifier = Modifier.fillMaxWidth()
            .padding(20.dp)
    ){
        Row (

        ){

        }
    }
}

