package com.example.appnavigation


import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

enum class NavigationScreen() {
    Home,
    Contact
}

@Composable
fun NavigationApp(
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = NavigationScreen.Home.name,
        modifier = Modifier
    ) {
        composable(route = NavigationScreen.Home.name) {
            HomeScreen({ navController.navigate(NavigationScreen.Contact.name) })
        }
        composable(route = NavigationScreen.Contact.name) {
            ContactScreen("Person", "person@email.com", "(123)-456-7890",
                onClick = {navController.navigate(NavigationScreen.Home.name)})
        }
    }
}