package org.microg.vending.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.navigation.compose.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            FakeStoreTheme {
                FakeStoreApp()
            }
        }
    }
}

@Composable
fun FakeStoreApp() {
    val navController = rememberNavController()
    Scaffold(
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = navController.currentDestination?.route == "apps",
                    onClick = { navController.navigate("apps") },
                    label = { Text("Apps") },
                    icon = { Icon(Icons.Default.Home, contentDescription = null) }
                )
                NavigationBarItem(
                    selected = navController.currentDestination?.route == "games",
                    onClick = { navController.navigate("games") },
                    label = { Text("Games") },
                    icon = { Icon(Icons.Default.SportsEsports, contentDescription = null) }
                )
                NavigationBarItem(
                    selected = navController.currentDestination?.route == "updates",
                    onClick = { navController.navigate("updates") },
                    label = { Text("Updates") },
                    icon = { Icon(Icons.Default.Update, contentDescription = null) }
                )
            }
        }
    ) { padding ->
        NavHost(navController, startDestination = "apps", Modifier.padding(padding)) {
            composable("apps") { AppsScreen() }
            composable("games") { GamesScreen() }
            composable("updates") { UpdatesScreen() }
        }
    }
}

@Composable
fun AppsScreen() {
    Text("Apps Section", style = MaterialTheme.typography.headlineMedium)
}

@Composable
fun GamesScreen() {
    Text("Games Section", style = MaterialTheme.typography.headlineMedium)
}

@Composable
fun UpdatesScreen() {
    Text("Updates Section", style = MaterialTheme.typography.headlineMedium)
}
