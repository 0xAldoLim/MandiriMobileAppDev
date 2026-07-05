package dev.rakamin.newsapp.domain.mapper

import dev.rakamin.newsapp.data.model.ArticleDto
import org.junit.Assert.assertEquals
import org.junit.Test

class ArticleMapperTest {
    @Test fun nullFieldsMapToSafeValues() {
        val mapped = ArticleMapper.map(ArticleDto(null, null, null, null, null, null, null, null))
        assertEquals("Sumber tidak diketahui", mapped.source)
        assertEquals("Tanpa judul", mapped.title)
        assertEquals("", mapped.url)
        assertEquals("", mapped.description)
    }
}
