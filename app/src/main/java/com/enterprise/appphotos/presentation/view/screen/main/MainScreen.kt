package com.enterprise.appphotos.presentation.view.screen.main

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.enterprise.appphotos.R
import com.enterprise.appphotos.presentation.ui.theme.AppPrimaryColor
import com.enterprise.appphotos.presentation.view.component.nointernet.NoInternetConnectionDialog
import com.enterprise.appphotos.presentation.view.component.topappbar.AppTopAppBar
import com.enterprise.appphotos.presentation.viewmodel.main.MainScreenViewModel
import kotlinx.coroutines.flow.update

@Composable
fun MainScreen(mainScreenViewModel: MainScreenViewModel = hiltViewModel<MainScreenViewModel>()) {

    val isNoInternetConnectionDialogVisible = mainScreenViewModel.isNoInternetConnectionDialogVisible.collectAsStateWithLifecycle()

    if(isNoInternetConnectionDialogVisible.value){
        NoInternetConnectionDialog(onButtonClick = {
            mainScreenViewModel.isNoInternetConnectionDialogVisible.update { currentValue -> false }
        })
    }

    Scaffold(modifier = Modifier.fillMaxSize(),
        topBar = { AppTopAppBar(
            title = {Text(text = stringResource(R.string.top_app_bar_title), color = Color.White,
                fontSize = 25.sp, modifier = Modifier.padding(vertical = 5.dp))},
            statusBarColor = AppPrimaryColor,
            backgroundColor = AppPrimaryColor
        ) }
    ) { innerPadding ->

        val scrollState = rememberScrollState()

       Column(modifier = Modifier.fillMaxSize().padding(innerPadding)
           .verticalScroll(scrollState),
           horizontalAlignment = Alignment.CenterHorizontally,
           verticalArrangement = Arrangement.Center){


           Image(
               painter = painterResource(id = R.drawable.main_screen_image),
               contentDescription = "Image",
               contentScale = ContentScale.Fit,
               modifier = Modifier.size(200.dp)
           )

           Button(
               onClick = {
                   mainScreenViewModel.getPhotos()
               },
               colors = ButtonDefaults.buttonColors(containerColor = AppPrimaryColor)
           ) {
               Text(text = stringResource(R.string.main_screen_download_photos_button))
           }

           Button(
               onClick = {  },
               colors = ButtonDefaults.buttonColors(containerColor = AppPrimaryColor)
           ) {
               Text(text = stringResource(R.string.main_screen_list_photos_button))
           }

           Spacer(modifier = Modifier.height(10.dp))


       }

    }

}