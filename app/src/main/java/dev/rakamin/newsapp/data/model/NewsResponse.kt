package dev.rakamin.newsapp.data.model

data class NewsResponse(
    val status: String?, val totalResults: Int?, val articles: List<ArticleDto>?,
    val code: String? = null, val message: String? = null
)
