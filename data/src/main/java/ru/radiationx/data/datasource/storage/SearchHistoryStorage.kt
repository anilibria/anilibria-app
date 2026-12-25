package ru.radiationx.data.datasource.storage

import android.content.SharedPreferences
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import org.json.JSONArray
import ru.radiationx.data.DataPreferences
import ru.radiationx.data.datasource.SuspendMutableStateFlow
import ru.radiationx.data.datasource.holders.SearchHistoryHolder
import javax.inject.Inject

class SearchHistoryStorage @Inject constructor(
    @DataPreferences private val sharedPreferences: SharedPreferences,
) : SearchHistoryHolder {

    companion object {
        private const val LOCAL_SEARCH_HISTORY_KEY = "data.local_search_history"
        private const val MAX_QUERIES = 10
    }

    private val localQueriesRelay = SuspendMutableStateFlow {
        loadAll()
    }

    override fun observeQueries(): Flow<List<String>> = localQueriesRelay

    override suspend fun putQuery(query: String) {
        val newQuery = query.trim()
        if (newQuery.isEmpty()) return
        localQueriesRelay.update { queries ->
            val otherQueries = queries.filterNot { it.equals(newQuery, ignoreCase = true) }
            (listOf(newQuery) + otherQueries).take(MAX_QUERIES)
        }
        saveAll()
    }

    private suspend fun saveAll() {
        withContext(Dispatchers.IO) {
            val jsonQueries = JSONArray(localQueriesRelay.getValue())
            sharedPreferences
                .edit()
                .putString(LOCAL_SEARCH_HISTORY_KEY, jsonQueries.toString())
                .apply()
        }
    }

    private suspend fun loadAll(): List<String> {
        return withContext(Dispatchers.IO) {
            val savedQueries = sharedPreferences.getString(LOCAL_SEARCH_HISTORY_KEY, null)
            val jsonQueries = savedQueries?.let { JSONArray(it) } ?: JSONArray()
            (0 until jsonQueries.length()).map { jsonQueries.getString(it) }
        }
    }
}
