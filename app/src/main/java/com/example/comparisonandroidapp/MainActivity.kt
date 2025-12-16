package com.example.comparisonandroidapp

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.comparisonandroidapp.presentation.auth.LoginAccount
import com.example.comparisonandroidapp.presentation.auth.RegisterScreen
import com.example.comparisonandroidapp.ui.theme.ComparisonAndroidAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(statusBarStyle = SystemBarStyle.light(
            Color.TRANSPARENT, Color.TRANSPARENT
        ))
        setContent {
            ComparisonAndroidAppTheme {
                val navController = rememberNavController()
                NavHost(navController = navController, startDestination = "login") {
                    composable("login") {
                        LoginAccount(navController = navController)
                    }
                    composable("register") {
                        RegisterScreen(navController = navController)
                    }
                }
            }
        }
    }
}
