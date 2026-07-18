package com.mswieboda.mirra.knowledge.models

enum class Category {
    TAROT, ASTROLOGY, NUMEROLOGY, FOUNDATIONS
}

enum class SubCategory {
    MAJOR_ARCANA,
    MINOR_ARCANA,
    SIGN,
    PLANET,
    HOUSE,
    PRIMARY_NUMBER,
    MASTER_NUMBER,
    ANGEL_NUMBER,
    ELEMENT,
    MODALITY,
    POLARITY
}

enum class Alignment {
    UPRIGHT, REVERSED, NONE
}

data class Attribute(
    val label: String,      // e.g., "Ruling Planet"
    val value: String,      // e.g., "Mars"
    val targetId: String? = null // The ID to navigate to, e.g., "planet_mars"
)

data class KnowledgeItem(
    val id: String,                    // Unique ID: e.g., "the_fool_upright"
    val rootId: String? = null,        // Group ID: e.g., "the_fool"
    val name: String,
    val category: Category,
    val subCategory: SubCategory,
    val alignment: Alignment = Alignment.NONE, // Defaults to NONE for non-Tarot items
    val description: String,
    val iconRes: String? = null, // You can use icon strings or resource IDs
    val metadata: Map<String, String> = emptyMap(), // For flexible attributes like "Archetype", "Qualities"
    val linkedAttributes: List<Attribute> = emptyList() // For links like "Ruling Planet"
)
