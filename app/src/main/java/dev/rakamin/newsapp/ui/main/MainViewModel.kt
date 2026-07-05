package dev.rakamin.newsapp.ui.main

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dev.rakamin.newsapp.data.remote.ApiClient
import dev.rakamin.newsapp.data.repository.NewsRepository
import dev.rakamin.newsapp.domain.model.Article
import dev.rakamin.newsapp.ui.common.NetworkResult
import dev.rakamin.newsapp.utils.Constants
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MainViewModel(
    private val repository: NewsRepository = NewsRepository(ApiClient.service)
) : ViewModel() {
    private val pagination = PaginationController()
    private val _state = MutableStateFlow(NewsUiState())
    val state: StateFlow<NewsUiState> = _state.asStateFlow()

    init { loadInitial() }

    fun loadInitial(refresh: Boolean = false) {
        viewModelScope.launch {
            pagination.reset()
            _state.value = _state.value.copy(
                articles = if (refresh) emptyList() else _state.value.articles,
                initialLoading = !refresh, refreshing = refresh, error = null, notice = null, isLastPage = false
            )
            val headlines = async { repository.headlines() }
            val allNews = async { repository.everything(Constants.DEFAULT_QUERY, 1, Constants.PAGE_SIZE) }
            val headlineResult = headlines.await()
            val newsResult = allNews.await()
            var error: String? = null
            val headlineItems = when (headlineResult) {
                is NetworkResult.Success -> headlineResult.data
                is NetworkResult.Error -> { error = headlineResult.message; emptyList() }
            }
            val newsItems = when (newsResult) {
                is NetworkResult.Success -> newsResult.data.distinctBy(Article::url)
                is NetworkResult.Error -> { error = newsResult.message; emptyList() }
            }
            if (newsResult is NetworkResult.Success) pagination.complete(newsItems.size, Constants.PAGE_SIZE) else pagination.fail()
            _state.value = NewsUiState(
                headlines = headlineItems, articles = newsItems, error = error,
                isLastPage = pagination.lastPage,
                notice = if (refresh && error == null) "Berita berhasil diperbarui" else null
            )
        }
    }

    fun loadNextPage() {
        val page = pagination.begin() ?: return
        viewModelScope.launch {
            _state.value = _state.value.copy(loadingNextPage = true, error = null)
            when (val result = repository.everything(Constants.DEFAULT_QUERY, page, Constants.PAGE_SIZE)) {
                is NetworkResult.Success -> {
                    pagination.complete(result.data.size, Constants.PAGE_SIZE)
                    val merged = (_state.value.articles + result.data).distinctBy(Article::url)
                    _state.value = _state.value.copy(articles = merged, loadingNextPage = false, isLastPage = pagination.lastPage)
                }
                is NetworkResult.Error -> {
                    pagination.fail()
                    _state.value = _state.value.copy(loadingNextPage = false, error = result.message)
                }
            }
        }
    }

    fun consumeNotice() { _state.value = _state.value.copy(notice = null) }
}
