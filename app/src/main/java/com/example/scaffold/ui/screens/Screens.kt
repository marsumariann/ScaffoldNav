package com.example.scaffold.ui.screens

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.compose.rememberNavController
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.scaffold.ui.components.MainTopAppBar
import com.example.scaffold.ui.components.ScreenTopBar

@Composable
fun MainScreen(navController: NavController){
    Scaffold(
        topBar = { MainTopAppBar("My app", navController) },
    ) { innerPadding ->
        Text(text = "Home screen", modifier = Modifier.padding(innerPadding))
    }
}

@Composable
fun InfoScreen(navController: NavController){
    Scaffold(
        topBar = { ScreenTopBar("Info", navController) },
    ) { innerPadding ->
        Text(text = "Info screen", modifier = Modifier.padding(innerPadding))
    }
}

@Composable
fun SettingScreen(navController: NavController){
    Scaffold(
        topBar = { ScreenTopBar("Settings", navController) },
    ) { innerPadding ->
        Text(text = "Settings screen", modifier = Modifier.padding(innerPadding))
    }
}

@Composable
fun ScaffoldApp () {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = "home"
    ) {
        composable(route = "home") { MainScreen(navController) }
        composable(route = "info") { InfoScreen(navController) }
        composable(route = "settings") { SettingScreen(navController) }

    }
}