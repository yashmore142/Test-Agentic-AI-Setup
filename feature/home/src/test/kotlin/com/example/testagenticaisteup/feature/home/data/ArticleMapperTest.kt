package com.example.testagenticaisteup.feature.home.data

import com.example.testagenticaisteup.feature.home.data.mapper.toDomain
import com.example.testagenticaisteup.feature.home.data.remote.dto.ArticleDto
import com.google.common.truth.Truth.assertThat
import org.junit.Test

class ArticleMapperTest {
    @Test
    fun `given full dto when mapped then copies every field`() {
        val article =
            ArticleDto(
                id = "7",
                title = "  Title  ",
                summary = " Summary ",
                author = "Jane",
                imageUrl = "https://img/1.png",
                publishedAtEpochMillis = 123,
            ).toDomain()

        assertThat(article.id).isEqualTo("7")
        assertThat(article.title).isEqualTo("Title")
        assertThat(article.summary).isEqualTo("Summary")
        assertThat(article.author).isEqualTo("Jane")
        assertThat(article.imageUrl).isEqualTo("https://img/1.png")
        assertThat(article.publishedAtEpochMillis).isEqualTo(123)
    }

    @Test
    fun `given missing optional fields when mapped then uses safe defaults`() {
        val article = ArticleDto(id = "1", title = "t", author = " ", imageUrl = "").toDomain()

        assertThat(article.author).isEmpty()
        assertThat(article.imageUrl).isNull()
        assertThat(article.summary).isEmpty()
    }
}
