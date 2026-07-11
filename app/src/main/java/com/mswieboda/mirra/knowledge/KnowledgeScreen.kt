package com.mswieboda.mirra.knowledge

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import com.mswieboda.mirra.knowledge.models.Category

@Composable
fun KnowledgeScreen(navController: NavController) {
    val categories = Category.entries // Uses your Enum

    Column {
        Text("Knowledge Library", style = MaterialTheme.typography.headlineMedium)

        LazyVerticalGrid(columns = GridCells.Fixed(2)) {
            items(categories) { category ->
                CategoryCard(
                    title = category.name,
                    onClick = { navController.navigate(KnowledgeList(category.name)) }
                    // onClick = { navController.navigate(KnowledgeRoot) }
                )
            }
        }
    }
}

@Composable
fun CategoryCard(title: String, onClick: () -> Unit) {
    TextButton(onClick) {
        Text(text = title)
    }
}
