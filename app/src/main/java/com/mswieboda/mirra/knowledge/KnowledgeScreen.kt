package com.mswieboda.mirra.knowledge

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.mswieboda.mirra.knowledge.models.Category

@Composable
fun KnowledgeScreen(navController: NavController) {
    val categories = Category.entries // Uses your Enum

    Column(modifier = Modifier.fillMaxSize()) {
        KnowledgeHeader("Knowledge Library")

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier.weight(1f)
        ) {
            items(categories) { category ->
                CategoryCard(
                    title = category.name,
                    onClick = { navController.navigate(KnowledgeList(category.name)) }
                )
            }
        }
    }
}

@Composable
fun KnowledgeHeader(title: String, onBack: (() -> Unit)? = null) {
    Row {
//            TODO: switch to search bar to search whole knowledge library
//            SearchBar() {
//                onBack()
//            }
        Text("[TODO: SEARCH BAR HERE]")
    }
    Row(verticalAlignment = Alignment.CenterVertically) {
        if (onBack != null) {
            TextButton(onClick = { onBack() }) {
                Text(text = "Back")
            }
        }
        Text(text = title, style = MaterialTheme.typography.headlineMedium)
    }
}

@Composable
fun CategoryCard(title: String, onClick: () -> Unit) {
    TextButton(onClick) {
        Text(text = title)
    }
}
