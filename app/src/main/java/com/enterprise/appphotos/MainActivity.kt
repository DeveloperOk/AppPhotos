package com.enterprise.appphotos

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import com.enterprise.appphotos.presentation.navigation.AppPhotosNavigation
import com.enterprise.appphotos.presentation.ui.theme.AppPhotosTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            AppPhotosTheme {
                AppPhotosApp()
            }
        }

    }
}

@Composable
fun AppPhotosApp() {
    AppPhotosNavigation()
}

