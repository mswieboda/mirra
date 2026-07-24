package com.mswieboda.mirra.knowledge.models

object KnowledgeStore {
    fun getAllItems(): List<KnowledgeItem> = items

    fun getItemById(id: String): KnowledgeItem? = items.find { it.id == id }

    fun getItemsByCategory(category: Category): List<KnowledgeItem> =
        items.filter { it.category == category }

    private val items = listOf(
        // --- TAROT CARDS ---
        KnowledgeItem(
            id = "the_fool_upright",
            rootId = "the_fool",
            name = "The Fool",
            category = Category.TAROT,
            subCategory = SubCategory.MAJOR_ARCANA,
            alignment = Alignment.UPRIGHT,
            description = "New beginnings, optimism, and faith in the universe.",
            metadata = mapOf(
                "Archetype" to "ecstatic traveler who views the world through the eyes of a toddler",
                "Qualities" to "journey, optimistic, positive, jolly, naive"
            ),
            linkedAttributes = listOf(Attribute("Element", "Air", "air"))
        ),
        KnowledgeItem(
            id = "the_fool_reversed",
            rootId = "the_fool",
            name = "The Fool",
            category = Category.TAROT,
            subCategory = SubCategory.MAJOR_ARCANA,
            alignment = Alignment.REVERSED,
            // TODO: switch these descriptions, metadata to reversed meanings
            description = "New beginnings, optimism, and faith in the universe.",
            metadata = mapOf(
                "Archetype" to "ecstatic traveler who views the world through the eyes of a toddler",
                "Qualities" to "journey, optimistic, positive, jolly, naive"
            ),
            linkedAttributes = listOf(Attribute("Element", "Air", "air"))
        ),

        // --- PLANETS ---
        KnowledgeItem(
            id = "mars",
            name = "Mars",
            category = Category.ASTROLOGY,
            subCategory = SubCategory.PLANET,
            description = "Passionate, fire, war, aggression.",
            metadata = mapOf("Qualities" to "passion, fire, energy, charge"),
            linkedAttributes = listOf(
                Attribute("Element", "Fire", "fire"),
                Attribute("Modality", "Cardinal", "cardinal"),
                Attribute("Polarity", "Positive", "positive")
            )
        ),

        // --- ASTROLOGY SIGNS ---
        KnowledgeItem(
            id = "aries",
            name = "Aries",
            category = Category.ASTROLOGY,
            subCategory = SubCategory.SIGN,
            description = "Passionate, fire-y, charges in first.",
            metadata = mapOf("Qualities" to "passion, fire, energy, charge"),
            linkedAttributes = listOf(
                Attribute("Element", "Fire", "fire"),
                Attribute("Modality", "Cardinal", "cardinal"),
                Attribute("Polarity", "Positive", "positive")
            )
        ),

        // --- ELEMENTS ---
        KnowledgeItem(
            id = "air",
            name = "Air",
            category = Category.FOUNDATIONS,
            subCategory = SubCategory.ELEMENT,
            description = "Wind, etc",
            metadata = mapOf("Qualities" to "light, powerful")
        ),
        KnowledgeItem(
            id = "fire",
            name = "Fire",
            category = Category.FOUNDATIONS,
            subCategory = SubCategory.ELEMENT,
            description = "Burning, melting, hot",
            metadata = mapOf("Qualities" to "bright, hot, powerful")
        ),

        // --- MODALITIES ---
        KnowledgeItem(
            id = "cardinal",
            name = "Cardinal",
            category = Category.FOUNDATIONS,
            subCategory = SubCategory.MODALITY,
            description = "initiators, beginning, starters, etc",
            metadata = mapOf("Qualities" to "initiators, beginning, starters, etc")
        ),

        // --- POLARITIES ---
        KnowledgeItem(
            id = "positive",
            name = "Positive",
            category = Category.FOUNDATIONS,
            subCategory = SubCategory.POLARITY,
            description = "lead, organize, manage, positive, active, male, etc",
            metadata = mapOf("Qualities" to "positive, active, male")
        ),
    )
}