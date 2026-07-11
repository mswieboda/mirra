package com.mswieboda.mirra

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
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
import com.mswieboda.mirra.knowledge.KnowledgeScreen
import com.mswieboda.mirra.ui.theme.MirraTheme

@Composable
fun App() {
    val navController = rememberNavController()

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = { NavBar(navController) }
    ) { innerPadding ->
        AppNavigation(navController, innerPadding)
    }
}

@Composable
fun Screen(modifier: Modifier = Modifier, content: @Composable () -> Unit) {
    Surface(
        modifier = modifier
            .fillMaxSize()
            .statusBarsPadding(),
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

    Button(onClick = { navController.navigate(Mirror) }) {
        Text("go to mirror")
    }

    Button(onClick = { navController.navigate(Settings) }) {
        Text("go to settings")
    }
}

@Composable
fun MirrorScreen(navController: NavHostController) {
    Text(text = "Mirror!")

    Button(onClick = { navController.navigate(Settings) }) {
        Text("go to settings")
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
        App()
    }
}
