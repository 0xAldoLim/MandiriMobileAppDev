package dev.rakamin.newsapp.ui.main

import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class PaginationScrollListener(private val loadMore: () -> Unit) : RecyclerView.OnScrollListener() {
    override fun onScrolled(recyclerView: RecyclerView, dx: Int, dy: Int) {
        super.onScrolled(recyclerView, dx, dy)
        if (dy <= 0) return
        val manager = recyclerView.layoutManager as? LinearLayoutManager ?: return
        if (manager.itemCount - manager.findLastVisibleItemPosition() <= 4) loadMore()
    }
}
