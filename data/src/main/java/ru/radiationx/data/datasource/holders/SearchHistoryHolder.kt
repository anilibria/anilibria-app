package ru.radiationx.data.datasource.holders

import kotlinx.coroutines.flow.Flow

interface SearchHistoryHolder {
    fun observeQueries(): Flow<List<String>>
    suspend fun putQuery(query: String)
}
