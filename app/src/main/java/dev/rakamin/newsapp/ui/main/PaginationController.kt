package dev.rakamin.newsapp.ui.main

class PaginationController(startPage: Int = 1) {
    var page: Int = startPage
        private set
    var loading = false
        private set
    var lastPage = false
        private set

    fun begin(): Int? {
        if (loading || lastPage) return null
        loading = true
        return page
    }
    fun complete(itemCount: Int, pageSize: Int) {
        loading = false
        if (itemCount < pageSize) lastPage = true else page++
    }
    fun fail() { loading = false }
    fun reset() { page = 1; loading = false; lastPage = false }
}
