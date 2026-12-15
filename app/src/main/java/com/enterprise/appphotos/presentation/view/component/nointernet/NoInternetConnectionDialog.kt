package com.enterprise.appphotos.presentation.view.component.nointernet

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.enterprise.appphotos.R
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update

@Composable
fun NoInternetConnectionDialog(onButtonClick: ()->Unit) {

    BasicAlertDialog(onDismissRequest = {
        // Dismiss the dialog when the user clicks outside the dialog or on the back button.
        //isDialogVisible.value = false
    }){

        Column(horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.wrapContentHeight()
                .wrapContentWidth()
                .background(color = Color.White, RoundedCornerShape(size = 15.dp))
                .border(width = 3.dp, color = Color.Green, RoundedCornerShape(size = 15.dp))
                .padding(15.dp)){

            Row(horizontalArrangement = Arrangement.Center, verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth().wrapContentHeight()){

                Icon(painter = painterResource(R.drawable.baseline_info_24),
                    contentDescription
                    = stringResource(id = R.string.no_internet_connection_popup_icon_content_description),
                    tint = Color.Blue)

                Spacer(modifier = Modifier.width(5.dp))


                Text(text = stringResource(id = R.string.no_internet_connection_popup_title))

            }

            Spacer(modifier = Modifier.height(15.dp))

            Text(text = stringResource(id = R.string.no_internet_connection_popup_message))

            Spacer(modifier = Modifier.height(15.dp))

            Button(colors = ButtonDefaults.buttonColors(containerColor = Color.Green),
                onClick = {

                    onButtonClick()

                }) {

                Text(text = stringResource(id = R.string.no_internet_connection_neutral_button_text))

            }

        }

    }

}