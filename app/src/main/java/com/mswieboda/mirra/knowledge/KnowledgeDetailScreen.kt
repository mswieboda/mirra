package com.mswieboda.mirra.knowledge

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import com.mswieboda.mirra.knowledge.models.Attribute
import com.mswieboda.mirra.knowledge.models.KnowledgeItem

@Composable
fun KnowledgeDetailScreen(item: KnowledgeItem, onSelectLinkedAttribute: (Attribute) -> Unit) {
    Column {
        Text(text = item.name, style = MaterialTheme.typography.headlineLarge)
        Text(text = item.description)

        item.metadata.forEach { (key, value) ->
            Text(text = "$key: $value")
        }

        item.linkedAttributes.forEach { attr ->
            AttributeRow(attr, onSelect = { onSelectLinkedAttribute(attr) })
        }
    }
}

@Composable
fun AttributeRow(attr: Attribute, onSelect: () -> Unit) {
    val row = AttributeValueRow(attr.label, attr.value)

    if (attr.targetId != null) TextButton(onClick = onSelect) { row } else row
}

@Composable
fun AttributeValueRow(label: String, value: String) {
    // TODO: will probably be two Text composables within Row etc
    Text("${label}: ${value}")
}