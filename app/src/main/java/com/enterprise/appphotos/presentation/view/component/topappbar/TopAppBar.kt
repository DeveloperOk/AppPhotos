package com.enterprise.appphotos.presentation.view.component.topappbar

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.constraintlayout.compose.ConstraintLayout


@Composable
fun AppTopAppBar(title: @Composable (() -> Unit),
                 navigationIcon: @Composable (() -> Unit) = {},
                 modifier: Modifier = Modifier,
                 statusBarColor: Color = Color.Green,
                 backgroundColor: Color = Color.Green){


    ConstraintLayout( modifier = modifier.background(color = statusBarColor)
        .fillMaxWidth().statusBarsPadding().background(color = backgroundColor)) {

        val (appTopAppBarTitleRef, appTopAppBarNavigationIconRef) = createRefs()

        AppTopAppBarTitle(title = title, modifier = Modifier.constrainAs(appTopAppBarTitleRef) {
            top.linkTo(parent.top, margin = 0.dp)
            start.linkTo(parent.start, margin = 0.dp)
            end.linkTo(parent.end, margin = 0.dp)
            bottom.linkTo(parent.bottom, margin = 0.dp)
        })

        AppTopAppBarNavigationIcon(navigationIcon = navigationIcon,
            modifier = Modifier.constrainAs(appTopAppBarNavigationIconRef) {
                top.linkTo(parent.top, margin = 0.dp)
                bottom.linkTo(parent.bottom, margin = 0.dp)
                start.linkTo(parent.start, margin = 0.dp)
            })


    }



}

@Composable
fun AppTopAppBarNavigationIcon(modifier: Modifier, navigationIcon: @Composable (() -> Unit)) {

    Column(modifier = modifier){

        navigationIcon()

    }

}

@Composable
fun AppTopAppBarTitle(modifier: Modifier, title: @Composable (() -> Unit)){

    Column(modifier = modifier){

        title()

    }

}