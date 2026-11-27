package com.example.testagenticaisteup.feature.home.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.PreviewLightDark
import com.example.testagenticaisteup.core.designsystem.component.AppAsyncImage
import com.example.testagenticaisteup.core.designsystem.component.AppCard
import com.example.testagenticaisteup.core.designsystem.component.AppCardVariant
import com.example.testagenticaisteup.core.designsystem.theme.AppTheme
import com.example.testagenticaisteup.core.designsystem.theme.TestAgenticAISteupTheme
import com.example.testagenticaisteup.feature.home.R
import com.example.testagenticaisteup.feature.home.domain.model.Article

private const val IMAGE_ASPECT_RATIO = 16f / 9f
private const val SUMMARY_MAX_LINES = 3

@Composable
internal fun ArticleCard(article: Article, modifier: Modifier = Modifier) {
    AppCard(modifier = modifier.semantics(mergeDescendants = true) {}, variant = AppCardVariant.Elevated) {
        Column(verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.sm)) {
            article.imageUrl?.let { url ->
                AppAsyncImage(
                    model = url,
                    contentDescription = null, // decorative — the title describes the card
                    modifier = Modifier.fillMaxWidth().aspectRatio(IMAGE_ASPECT_RATIO),
                )
            }
            Text(text = article.title, style = MaterialTheme.typography.titleMedium)
            if (article.author.isNotEmpty()) {
                Text(
                    text = stringResource(R.string.home_article_by, article.author),
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            Text(
                text = article.summary,
                style = MaterialTheme.typography.bodyMedium,
                maxLines = SUMMARY_MAX_LINES,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

@PreviewLightDark
@Composable
private fun ArticleCardPreview() =
    TestAgenticAISteupTheme(dynamicColor = false) {
        ArticleCard(
            article =
                Article(
                    id = "1",
                    title = "Clean Architecture on Android",
                    summary = "How domain, data and presentation layers fit together.",
                    author = "Android Team",
                    imageUrl = null,
                    publishedAtEpochMillis = 0,
                ),
        )
    }
