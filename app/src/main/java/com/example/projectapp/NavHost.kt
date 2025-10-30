package com.example.projectapp


import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController


sealed class Screen(var route: String){
    object  Home : Screen("Home")
    object Setting : Screen("Setting")
    object Profile: Screen("Profile")
}

@Composable
fun Navigation(){
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Home.route,
//        animate(Slider())

        ){
        composable(Screen.Home.route) {
            Home(navController)
        }
        composable(Screen.Profile.route ) {
            Profile(navController)
        }
        composable(Screen.Setting.route){
            Setting(navController)
        }
    }
}






@Preview(showBackground = true)
@Composable
fun DisplayUI(){
    Navigation()
}