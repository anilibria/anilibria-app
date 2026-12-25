package ru.radiationx.anilibria.screen.suggestions

import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import ru.radiationx.anilibria.common.SearchQueryCard
import ru.radiationx.anilibria.screen.LifecycleViewModel
import ru.radiationx.data.datasource.holders.SearchHistoryHolder
import javax.inject.Inject

class SuggestionsHistoryViewModel @Inject constructor(
    searchHistoryHolder: SearchHistoryHolder,
) : LifecycleViewModel() {

    val historyData = MutableStateFlow<List<SearchQueryCard>>(emptyList())

    init {
        searchHistoryHolder
            .observeQueries()
            .onEach { queries ->
                historyData.value = queries.map { SearchQueryCard(it) }
            }
            .launchIn(viewModelScope)
    }
}
