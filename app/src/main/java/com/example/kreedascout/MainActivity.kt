package com.example.kreedascout

import android.os.Bundle
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.List
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.material3.Icon
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Star
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.kreedascout.ui.theme.KreedaScoutTheme
import com.example.kreedascout.presentation.logger.TrialLoggerScreen
import com.example.kreedascout.presentation.batchentry.BatchEntryScreen
import com.example.kreedascout.presentation.analytics.TalentCurveScreen
import com.example.kreedascout.data.local.entity.AthleteEntity

import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import com.example.kreedascout.presentation.dashboard.DashboardScreen
import com.example.kreedascout.presentation.profile.ProfileScreen

import androidx.compose.material3.Surface
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.FabPosition
import androidx.compose.ui.graphics.Color
import androidx.compose.material3.NavigationBarItemDefaults

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            KreedaScoutTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    KreedaApp()
                }
            }
        }
    }
}

val dummyStudents = (1..30).map { i ->
    val sports = listOf("100m", "200m", "400m", "High Jump", "Long Jump")
    val classes = listOf("Class 8", "Class 9", "Class 10")
    AthleteEntity(
        id = i, 
        name = "Student $i", 
        age = 13 + (i % 3), 
        className = classes[i % classes.size],
        primarySport = sports[i % sports.size]
    )
}

@Composable
fun KreedaApp() {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = { navController.navigate("logger") { launchSingleTop = true } },
                containerColor = Color(0xFF03DAC6),
                contentColor = Color.Black,
                shape = CircleShape
            ) {
                Icon(Icons.Filled.PlayArrow, contentDescription = "Quick Start Logger")
            }
        },
        bottomBar = {
            NavigationBar(containerColor = Color(0xFF1E1E1E)) {
                NavigationBarItem(
                    icon = { Icon(Icons.Filled.Home, contentDescription = "Dashboard") },
                    label = { Text("Home") },
                    selected = currentRoute == "dashboard",
                    onClick = { navController.navigate("dashboard") { launchSingleTop = true } },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = Color(0xFF03DAC6),
                        indicatorColor = Color.Transparent,
                        unselectedIconColor = Color.Gray,
                        selectedTextColor = Color(0xFF03DAC6),
                        unselectedTextColor = Color.Gray
                    )
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Filled.List, contentDescription = "Batch") },
                    label = { Text("Batch") },
                    selected = currentRoute == "batch",
                    onClick = { navController.navigate("batch") { launchSingleTop = true } },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = Color(0xFF03DAC6),
                        indicatorColor = Color.Transparent,
                        unselectedIconColor = Color.Gray,
                        selectedTextColor = Color(0xFF03DAC6),
                        unselectedTextColor = Color.Gray
                    )
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Filled.Star, contentDescription = "Analytics") },
                    label = { Text("Stats") },
                    selected = currentRoute == "analytics",
                    onClick = { navController.navigate("analytics") { launchSingleTop = true } },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = Color(0xFF03DAC6),
                        indicatorColor = Color.Transparent,
                        unselectedIconColor = Color.Gray,
                        selectedTextColor = Color(0xFF03DAC6),
                        unselectedTextColor = Color.Gray
                    )
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Filled.Person, contentDescription = "Profile") },
                    label = { Text("Profile") },
                    selected = currentRoute == "profile",
                    onClick = { navController.navigate("profile") { launchSingleTop = true } },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = Color(0xFF03DAC6),
                        indicatorColor = Color.Transparent,
                        unselectedIconColor = Color.Gray,
                        selectedTextColor = Color(0xFF03DAC6),
                        unselectedTextColor = Color.Gray
                    )
                )
            }
        }
    ) { innerPadding ->
        NavHost(navController, startDestination = "dashboard", Modifier.padding(innerPadding)) {
            composable("dashboard") { 
                DashboardScreen(onNavigate = { route -> navController.navigate(route) }) 
            }
            composable("logger") { TrialLoggerScreen() }
            composable("batch") { 
                BatchEntryScreen(students = dummyStudents) 
            }
            composable("analytics") { 
                TalentCurveScreen(performances = listOf(14.5f, 13.8f, 13.2f, 12.9f, 12.5f)) 
            }
            composable("profile") { ProfileScreen() }
        }
    }
}