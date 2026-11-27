package com.example.testagenticaisteup.navigation

import androidx.annotation.StringRes
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.testagenticaisteup.R
import com.example.testagenticaisteup.core.designsystem.icon.AppIcons
import com.example.testagenticaisteup.feature.home.navigation.HomeRoute
import kotlin.reflect.KClass

/** Destinations shown in the adaptive navigation suite. Add an entry per top-level feature. */
enum class TopLevelDestination(
    val icon: ImageVector,
    @StringRes val labelRes: Int,
    val route: KClass<*>,
) {
    HOME(icon = AppIcons.Home, labelRes = R.string.destination_home, route = HomeRoute::class),
}
