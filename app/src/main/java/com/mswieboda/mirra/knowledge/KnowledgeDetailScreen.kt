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
fun KnowledgeDetailScreen(item: KnowledgeItem, onSelectLinkedAttribute: (Attribute) -> Unit, onBack: () -> Unit) {
    Column {
        KnowledgeHeader(item.name, onBack)

        Text(text = item.description)

        item.metadata.forEach { (key, value) ->
            Text(text = "$key: $value")
        }

        item.linkedAttributes.forEach { attr ->
            AttributeRow(attr, onSelect = {
                onSelectLinkedAttribute(attr)
            })
        }
    }
}

@Composable
fun AttributeRow(attr: Attribute, onSelect: () -> Unit) {
    if (attr.targetId != null) {
        TextButton(onClick = onSelect) {
            AttributeValueRow(attr.label, attr.value)
        }
    } else {
        AttributeValueRow(attr.label, attr.value)
    }
}

@Composable
fun AttributeValueRow(label: String, value: String) {
    // TODO: will probably be two Text composables within Row etc
    Text("$label: $value")
}