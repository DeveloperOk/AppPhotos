package com.enterprise.appphotos.presentation.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable


@Serializable
sealed interface AppPhotosNavigationScreens: NavKey {

    // Define a splash screen route that doesn't take any arguments
    @Serializable
    object SplashScreenRoute : AppPhotosNavigationScreens

    @Serializable
    object MainScreenRoute : AppPhotosNavigationScreens

    @Serializable
    object PhotoListScreenRoute : AppPhotosNavigationScreens

    @Serializable
    data class PhotoDetailScreenRoute(val id: Int) : AppPhotosNavigationScreens
}