package com.enterprise.appphotos.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.enterprise.appphotos.presentation.view.screen.list.PhotoListScreen
import com.enterprise.appphotos.presentation.view.screen.main.MainScreen
import com.enterprise.appphotos.presentation.view.screen.splash.SplashScreen


@Composable
fun AppPhotosNavigation(){

    //With rememberNavBackStack, backstack survives the configuration changes such as screen rotation etc.
    val backStack = rememberNavBackStack(
        //NavigationStartScreen
    AppPhotosNavigationScreens.SplashScreenRoute
    )

    NavDisplay(
        backStack = backStack,

        onBack = { backStack.removeLastOrNull() },

        //In order to clear viewmodel, on navigation back
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator()
        ),

        entryProvider = entryProvider {

            entry<AppPhotosNavigationScreens.SplashScreenRoute> {
                SplashScreen(navigateToMainScreen = {

                    backStack.add(AppPhotosNavigationScreens.MainScreenRoute)

                    //Remove Splash Screen from Navigation
                    backStack.removeAt(0)

                })
            }

            entry<AppPhotosNavigationScreens.MainScreenRoute> {
                MainScreen(navigateToPhotoDetailScreen = {
                    backStack.add(AppPhotosNavigationScreens.PhotoListScreenRoute)
                })
            }

            entry<AppPhotosNavigationScreens.PhotoListScreenRoute> {
                PhotoListScreen(navigateToPhotoDetailScreen = { appPhotoItem ->

                })
            }


        }

    )
}