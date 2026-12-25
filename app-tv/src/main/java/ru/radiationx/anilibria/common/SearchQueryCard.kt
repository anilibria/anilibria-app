package ru.radiationx.anilibria.common

data class SearchQueryCard(
    val query: String
) : CardItem {
    override fun getId(): Int {
        return query.hashCode()
    }
}
