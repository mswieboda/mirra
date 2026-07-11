package com.mswieboda.mirra

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.mswieboda.mirra.knowledge.addKnowledgeGraph
import kotlinx.serialization.Serializable

@Serializable object Home
@Serializable object Mirror
@Serializable object Settings

@Composable
fun AppNavigation(navController: NavHostController, innerPadding: PaddingValues) {
    NavHost(
        navController = navController,
        startDestination = Home,
        modifier = Modifier.padding(innerPadding)
    ) {
        composable<Home> { Screen { HomeScreen(navController) } }
        composable<Mirror> { Screen { MirrorScreen(navController) } }
        composable<Settings> { Screen { SettingsScreen(navController) } }

        addKnowledgeGraph(navController)
    }
}
