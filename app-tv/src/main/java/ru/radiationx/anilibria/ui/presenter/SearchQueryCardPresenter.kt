package ru.radiationx.anilibria.ui.presenter

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.TextView
import androidx.leanback.widget.Presenter
import ru.radiationx.anilibria.R
import ru.radiationx.anilibria.common.SearchQueryCard

class SearchQueryCardPresenter : Presenter() {

    override fun onCreateViewHolder(parent: ViewGroup): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_search_query, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(viewHolder: ViewHolder, item: Any?) {
        item ?: return
        item as SearchQueryCard
        (viewHolder.view as TextView).text = item.query
    }

    override fun onUnbindViewHolder(viewHolder: ViewHolder) {
    }
}
