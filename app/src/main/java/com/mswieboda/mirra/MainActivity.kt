package com.mswieboda.mirra

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.mswieboda.mirra.ui.theme.MirraTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MirraTheme {
                Scaffold( modifier = Modifier.fillMaxSize() ) { innerPadding ->
                    App(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun App(name: String, modifier: Modifier = Modifier) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "home") {
        composable("home") { Screen(modifier) { HomeScreen(navController) }  }
        composable("details") { Screen(modifier) { DetailsScreen(navController) } }
        composable("settings") { Screen(modifier) { SettingsScreen(navController) } }
    }
}

@Composable
fun Screen(modifier: Modifier = Modifier, content: @Composable () -> Unit) {
    Surface(
        modifier = modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            content()
        }
    }
}

@Composable
fun HomeScreen(navController: NavHostController) {
    Text(text = "Home!")

    Button(onClick = { navController.navigate("details") }) {
        Text("go to details")
    }

    Button(onClick = { navController.navigate("settings") }) {
        Text("go to settings")
    }
}

@Composable
fun DetailsScreen(navController: NavHostController) {
    Text(text = "Details!")
    Button(onClick = { navController.popBackStack() }) {
        Text("back")
    }
}

@Composable
fun SettingsScreen(navController: NavHostController) {
    Text(text = "Settings!")
    Button(onClick = { navController.popBackStack() }) {
        Text("back")
    }
}


@Preview(showBackground = true)
@Composable
fun AppPreview() {
    MirraTheme {
        App("Android")
    }
}