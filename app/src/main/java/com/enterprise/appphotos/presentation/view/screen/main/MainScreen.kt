package com.enterprise.appphotos.presentation.view.screen.main

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.enterprise.appphotos.R
import com.enterprise.appphotos.presentation.ui.theme.AppPrimaryColor
import com.enterprise.appphotos.presentation.ui.theme.ProgressBarEndColor
import com.enterprise.appphotos.presentation.ui.theme.ProgressBarStartColor
import com.enterprise.appphotos.presentation.view.component.nointernet.NoInternetConnectionDialog
import com.enterprise.appphotos.presentation.view.component.topappbar.AppTopAppBar
import com.enterprise.appphotos.presentation.viewmodel.main.MainScreenViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update

@Composable
fun MainScreen(navigateToPhotoDetailScreen: ()->Unit,
    mainScreenViewModel: MainScreenViewModel = hiltViewModel<MainScreenViewModel>()) {

    val context = LocalContext.current

    val isNoInternetConnectionDialogVisible = mainScreenViewModel.isNoInternetConnectionDialogVisible.collectAsStateWithLifecycle()

    if(isNoInternetConnectionDialogVisible.value){
        NoInternetConnectionDialog(onButtonClick = {
            mainScreenViewModel.isNoInternetConnectionDialogVisible.update { currentValue -> false }
        })
    }

    val mainScreenShowProgressIndicator = mainScreenViewModel.mainScreenShowProgressIndicator.collectAsStateWithLifecycle()

    if(mainScreenShowProgressIndicator.value){

        AppProgressIndicator(
            mainScreenViewModel.mainScreenProgressBarFactor,
            mainScreenViewModel.mainScreenProgressBarPercent
        )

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
                   mainScreenViewModel.getPhotos(
                       showToastWithMessageTextId = { messageTextId ->

                           Toast.makeText(
                               context,
                               messageTextId,
                               Toast.LENGTH_LONG
                           ).show()

                       },
                       retrofitErrorMessageId =R.string.retrofit_error_message,
                       mainScreenNoPhotosMessageId = R.string.main_screen_no_photos_message,
                       mainActivityPhotosDownloadedMessageId = R.string.main_activity_photos_downloaded_message)
               },
               colors = ButtonDefaults.buttonColors(containerColor = AppPrimaryColor)
           ) {
               Text(text = stringResource(R.string.main_screen_download_photos_button))
           }

           Button(
               onClick = {

                   navigateToPhotoDetailScreen()

               },
               colors = ButtonDefaults.buttonColors(containerColor = AppPrimaryColor)
           ) {
               Text(text = stringResource(R.string.main_screen_list_photos_button))
           }

           Spacer(modifier = Modifier.height(10.dp))


       }

    }

}


@Composable
fun AppProgressIndicator(inputProgressBarFactor: MutableStateFlow<Float>, inputProgressBarPercent: MutableStateFlow<Int>) {

    val progressBarFactor = inputProgressBarFactor.collectAsStateWithLifecycle()
    val progressBarPercent = inputProgressBarPercent.collectAsStateWithLifecycle()

    BasicAlertDialog(onDismissRequest = {
        // Dismiss the dialog when the user clicks outside the dialog or on the back button.
        //isDialogVisible.value = false
    }) {
        ConstraintLayout(modifier = Modifier.fillMaxSize()) {

            val (progressIndicator, progressPercent) = createRefs()

            Row(
                modifier = Modifier
                    .constrainAs(progressIndicator) {
                        top.linkTo(parent.top, margin = 10.dp)
                        bottom.linkTo(parent.bottom, margin = 10.dp)
                        start.linkTo(parent.start, margin = 10.dp)
                        end.linkTo(parent.end, margin = 10.dp)
                    }
                    .padding(3.dp)
                    .fillMaxWidth(0.8f)
                    .height(35.dp)
                    .border(
                        width = 2.dp,
                        brush = Brush.linearGradient(
                            colors = listOf(
                                Color.Red,
                                Color.Red
                            )
                        ),
                        shape = RoundedCornerShape(34.dp)
                    )
                    .clip(
                        RoundedCornerShape(
                            topStartPercent = 50,
                            topEndPercent = 50,
                            bottomEndPercent = 50,
                            bottomStartPercent = 50
                        )
                    )
                    .background(Color.White),
                verticalAlignment = Alignment.CenterVertically
            ) {

                val isButtonVisible = !progressBarFactor.value.equals(0.0f)
                if (isButtonVisible) {
                    Button(
                        contentPadding = PaddingValues(1.dp),
                        onClick = { },
                        modifier = Modifier
                            .fillMaxWidth(progressBarFactor.value)
                            .background(
                                brush = Brush.linearGradient(
                                    listOf(
                                        ProgressBarStartColor, ProgressBarEndColor
                                    )
                                )
                            ),
                        enabled = false,
                        elevation = null,
                    ) { }
                }

            }

            Text(text = progressBarPercent.value.toString() + stringResource(
                id = R.string.main_screen_percent_sign
            ), color = Color.Black,
                modifier = Modifier.constrainAs(progressPercent) {
                    top.linkTo(parent.top, margin = 10.dp)
                    bottom.linkTo(parent.bottom, margin = 10.dp)
                    start.linkTo(parent.start, margin = 10.dp)
                    end.linkTo(parent.end, margin = 10.dp)
                })

        }
    }
}