package dev.rakamin.newsapp.data.repository

import dev.rakamin.newsapp.BuildConfig
import dev.rakamin.newsapp.data.remote.NewsApiService
import dev.rakamin.newsapp.domain.mapper.ArticleMapper
import dev.rakamin.newsapp.domain.model.Article
import dev.rakamin.newsapp.ui.common.NetworkResult

class NewsRepository(private val api: NewsApiService) {
    private fun missingKey() = BuildConfig.NEWS_API_KEY.isBlank() || BuildConfig.NEWS_API_KEY == "put_your_newsapi_key_here"

    suspend fun headlines(): NetworkResult<List<Article>> = request {
        api.getTopHeadlines(apiKey = BuildConfig.NEWS_API_KEY).articles.orEmpty().map(ArticleMapper::map)
    }

    suspend fun everything(query: String, page: Int, pageSize: Int): NetworkResult<List<Article>> = request {
        api.getEverything(query = query, page = page, pageSize = pageSize, apiKey = BuildConfig.NEWS_API_KEY)
            .articles.orEmpty().map(ArticleMapper::map)
    }

    private suspend fun request(block: suspend () -> List<Article>): NetworkResult<List<Article>> {
        if (missingKey()) return NetworkResult.Error("Please add NEWS_API_KEY in local.properties.")
        return try { NetworkResult.Success(block()) }
        catch (error: Exception) { NetworkResult.Error(error.message ?: "Berita belum dapat dimuat. Periksa koneksi lalu coba lagi.") }
    }
}
