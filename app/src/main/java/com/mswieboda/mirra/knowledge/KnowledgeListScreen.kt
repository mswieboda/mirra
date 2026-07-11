package com.mswieboda.mirra.knowledge

import android.icu.text.DisplayOptions
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.mswieboda.mirra.knowledge.models.Category
import com.mswieboda.mirra.knowledge.models.KnowledgeItem

@Composable
fun KnowledgeListScreen(category: Category, items: List<KnowledgeItem>, onSelect: (KnowledgeItem) -> Unit, onBack: () -> Unit) {
    Column {
        KnowledgeHeader(category.name, onBack)

        // TODO: probably use a different thing then a lazy grid, probably list view
        LazyVerticalGrid(columns = GridCells.Fixed(2)) {
            items(items) { item ->
                // TODO: probably use a different thing then a card, probably  row
                CategoryCard(
                    title = item.name,
                    onClick = { onSelect(item) }
                )
            }
        }
    }
}
