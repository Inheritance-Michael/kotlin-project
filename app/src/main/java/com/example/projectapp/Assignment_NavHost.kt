package com.example.projectapp

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController


sealed class NewScreen (
    val screen: String
){
    object Home : Screen("Home")
    object Search : Screen("Search")
    object Category : Screen("Category")
    object Cart : Screen("Cart")
    object Account : Screen("Account")
}

@Composable
fun Background(modifier: Modifier = Modifier){
    Column(
        modifier = Modifier
            .fillMaxSize(),
    ) { NewNavigation() }
}

@Composable
fun  NewNavigation(){
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Home.route,

    ){
        composable(Screen.Home.route) {
            NewBottomNav(navController)
        }
    }
}

@Composable
fun NewBottomNav(navController: NavController, modifier: Modifier = Modifier){

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(20.dp),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ){
            NavigationBar {
                NavigationBarItem(
                    onClick = {
                        navController.navigate(NewScreen.Home.route)
                    },
                    icon = {
                        Icon(
                            painter = painterResource(R.drawable.home),
                            "Home",
                            modifier = Modifier
                                .size(40.dp)
                        )
                    },
                    selected = false,
                    modifier = Modifier,

                )
                NavigationBarItem(
                    onClick = {
                        navController.navigate(NewScreen.Search.route)
                    },
                    icon = {
                        Icon(
                            painter = painterResource(R.drawable.search),
                            "Search Bar",
                            modifier = Modifier
                                .size(40.dp)
                        )
                    },
                    selected = false,
                    modifier = Modifier,
                )
                NavigationBarItem(
                    onClick = {
                        navController.navigate(NewScreen.Category.route)
                    },
                    icon = {
                        Icon(
                            painter = painterResource(R.drawable.category),
                            "Search Bar",
                            modifier = Modifier
                                .size(40.dp)
                        )
                    },
                    selected = false,
                    modifier = Modifier,
                )
                NavigationBarItem(
                    onClick = {
                        navController.navigate(NewScreen.Cart.route)
                    },
                    icon = {
                        Icon(
                            painter = painterResource(R.drawable.cart),
                            "Search Bar",
                            modifier = Modifier
                                .size(40.dp)
                        )
                    },
                    selected = false,
                    modifier = Modifier,

                )
                NavigationBarItem(
                    onClick = {
                        navController.navigate(NewScreen.Account.route)
                    },
                    icon = {
                        Icon(
                            painter = painterResource(R.drawable.user),
                            "Search Bar",
                            modifier = Modifier
                                .size(40.dp)
                        )
                    },
                    selected = false,
                    modifier = Modifier,

                    )

            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun UI(){
    Background()
}