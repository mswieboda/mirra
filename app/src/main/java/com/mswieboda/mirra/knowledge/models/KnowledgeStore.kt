package com.mswieboda.mirra.knowledge.models

object KnowledgeStore {
    fun getAllItems(): List<KnowledgeItem> = items

    fun getItemById(id: String): KnowledgeItem? = items.find { it.id == id }

    fun getItemsByCategory(category: Category): List<KnowledgeItem> =
        items.filter { it.category == category }

    private val items = listOf(
        KnowledgeItem(
            id = "the_fool",
            name = "The Fool",
            category = Category.TAROT,
            subCategory = SubCategory.MAJOR_ARCANA,
            description = "New beginnings, optimism, and faith in the universe.",
            metadata = mapOf("element" to "Air")
        ),
        KnowledgeItem(
            id = "scorpio",
            name = "Scorpio",
            category = Category.ASTROLOGY,
            subCategory = SubCategory.SIGN,
            description = "Intense, transformative, and deeply emotional.",
            metadata = mapOf("element" to "Water", "modality" to "Fixed")
        )
    )
}