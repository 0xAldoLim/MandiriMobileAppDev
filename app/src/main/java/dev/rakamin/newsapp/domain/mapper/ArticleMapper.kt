package dev.rakamin.newsapp.domain.mapper

import dev.rakamin.newsapp.data.model.ArticleDto
import dev.rakamin.newsapp.domain.model.Article

object ArticleMapper {
    fun map(dto: ArticleDto): Article = Article(
        source = dto.source?.name.orEmpty().ifBlank { "Sumber tidak diketahui" },
        author = dto.author.orEmpty(),
        title = dto.title.orEmpty().ifBlank { "Tanpa judul" },
        description = dto.description.orEmpty(),
        url = dto.url.orEmpty(),
        imageUrl = dto.urlToImage.orEmpty(),
        publishedAt = dto.publishedAt.orEmpty(),
        content = dto.content.orEmpty()
    )
}
