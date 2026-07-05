package dev.rakamin.newsapp.ui.main

import dev.rakamin.newsapp.domain.model.Article

data class NewsUiState(
    val headlines: List<Article> = emptyList(),
    val articles: List<Article> = emptyList(),
    val initialLoading: Boolean = false,
    val refreshing: Boolean = false,
    val loadingNextPage: Boolean = false,
    val isLastPage: Boolean = false,
    val error: String? = null,
    val notice: String? = null
)
