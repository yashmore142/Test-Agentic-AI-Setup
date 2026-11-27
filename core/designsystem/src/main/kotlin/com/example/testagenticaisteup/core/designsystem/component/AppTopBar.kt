package com.example.testagenticaisteup.core.designsystem.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.RowScope
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.LargeTopAppBar
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarScrollBehavior
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.PreviewLightDark
import com.example.testagenticaisteup.core.designsystem.R
import com.example.testagenticaisteup.core.designsystem.icon.AppIcons
import com.example.testagenticaisteup.core.designsystem.theme.AppTheme
import com.example.testagenticaisteup.core.designsystem.theme.TestAgenticAISteupTheme

enum class AppTopBarVariant { Small, CenterAligned, Large }

/** Top app bar. The title is exposed as a heading for accessibility. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppTopBar(
    title: String,
    modifier: Modifier = Modifier,
    variant: AppTopBarVariant = AppTopBarVariant.Small,
    navigationIcon: (@Composable () -> Unit)? = null,
    actions: @Composable RowScope.() -> Unit = {},
) {
    AppTopBarImpl(title, variant, navigationIcon, actions, scrollBehavior = null, modifier = modifier)
}

/**
 * Top app bar that reacts to scrolling (collapse / elevate). Connect it with
 * `Modifier.nestedScroll(scrollBehavior.nestedScrollConnection)` on the scaffold.
 * Requires opt-in because M3's [TopAppBarScrollBehavior] is still experimental.
 */
@ExperimentalMaterial3Api
@Composable
fun AppTopBar(
    title: String,
    scrollBehavior: TopAppBarScrollBehavior,
    modifier: Modifier = Modifier,
    variant: AppTopBarVariant = AppTopBarVariant.Small,
    navigationIcon: (@Composable () -> Unit)? = null,
    actions: @Composable RowScope.() -> Unit = {},
) {
    AppTopBarImpl(title, variant, navigationIcon, actions, scrollBehavior, modifier = modifier)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun AppTopBarImpl(
    title: String,
    variant: AppTopBarVariant,
    navigationIcon: (@Composable () -> Unit)?,
    actions: @Composable RowScope.() -> Unit,
    scrollBehavior: TopAppBarScrollBehavior?,
    modifier: Modifier = Modifier,
) {
    val titleContent: @Composable () -> Unit = {
        Text(
            text = title,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.semantics { heading() },
        )
    }
    val navigation: @Composable () -> Unit = { navigationIcon?.invoke() }
    when (variant) {
        AppTopBarVariant.Small -> {
            TopAppBar(
                title = titleContent,
                modifier = modifier,
                navigationIcon = navigation,
                actions = actions,
                scrollBehavior = scrollBehavior,
            )
        }

        AppTopBarVariant.CenterAligned -> {
            CenterAlignedTopAppBar(
                title = titleContent,
                modifier = modifier,
                navigationIcon = navigation,
                actions = actions,
                scrollBehavior = scrollBehavior,
            )
        }

        AppTopBarVariant.Large -> {
            LargeTopAppBar(
                title = titleContent,
                modifier = modifier,
                navigationIcon = navigation,
                actions = actions,
                scrollBehavior = scrollBehavior,
            )
        }
    }
}

/** Standard back arrow for [AppTopBar]'s `navigationIcon` slot. */
@Composable
fun AppTopBarBackButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    AppIconButton(
        icon = AppIcons.ArrowBack,
        contentDescription = stringResource(R.string.designsystem_navigate_back),
        onClick = onClick,
        modifier = modifier,
    )
}

@PreviewLightDark
@Composable
private fun AppTopBarPreview() =
    TestAgenticAISteupTheme(dynamicColor = false) {
        Column(verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.sm)) {
            AppTopBarVariant.entries.forEach { variant ->
                AppTopBar(
                    title = "${variant.name} title",
                    variant = variant,
                    navigationIcon = { AppTopBarBackButton(onClick = {}) },
                    actions = { AppIconButton(AppIcons.Settings, contentDescription = "Settings", onClick = {}) },
                )
            }
        }
    }
