package com.example.testagenticaisteup.core.designsystem.component

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import coil3.compose.AsyncImagePainter
import coil3.request.ImageRequest
import coil3.request.crossfade
import com.example.testagenticaisteup.core.designsystem.icon.AppIcons
import com.example.testagenticaisteup.core.designsystem.theme.TestAgenticAISteupTheme

/**
 * Network/local image (Coil 3) with crossfade, a shimmer placeholder while loading and an error slot.
 *
 * @param model URL, `Uri`, `File`, resource or a prebuilt Coil `ImageRequest`.
 * @param contentDescription null for decorative images.
 */
@Composable
fun AppAsyncImage(
    model: Any?,
    contentDescription: String?,
    modifier: Modifier = Modifier,
    contentScale: ContentScale = ContentScale.Crop,
    placeholder: @Composable () -> Unit = { ShimmerBox(Modifier.fillMaxSize()) },
    error: @Composable () -> Unit = { DefaultImageError() },
) {
    val context = LocalContext.current
    val request =
        remember(model, context) {
            model as? ImageRequest ?: ImageRequest.Builder(context).data(model).crossfade(true).build()
        }
    var state by remember(request) { mutableStateOf<AsyncImagePainter.State>(AsyncImagePainter.State.Empty) }
    Box(modifier = modifier, contentAlignment = Alignment.Center) {
        AsyncImage(
            model = request,
            contentDescription = contentDescription,
            modifier = Modifier.fillMaxSize(),
            contentScale = contentScale,
            onState = { state = it },
        )
        when (state) {
            is AsyncImagePainter.State.Loading, AsyncImagePainter.State.Empty -> placeholder()
            is AsyncImagePainter.State.Error -> error()
            is AsyncImagePainter.State.Success -> Unit
        }
    }
}

@Composable
private fun DefaultImageError(modifier: Modifier = Modifier) {
    Surface(modifier = modifier.fillMaxSize(), color = MaterialTheme.colorScheme.surfaceVariant) {
        Box(contentAlignment = Alignment.Center) {
            Icon(
                imageVector = AppIcons.ErrorOutline,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@PreviewLightDark
@Composable
private fun AppAsyncImagePreview() =
    TestAgenticAISteupTheme(dynamicColor = false) {
        AppAsyncImage(model = null, contentDescription = null, modifier = Modifier.size(120.dp))
    }
