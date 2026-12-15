package com.enterprise.appphotos.presentation.view.screen.main

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

@Composable
fun MainScreen() {

    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

       Column(modifier = Modifier.fillMaxSize().padding(innerPadding),
           horizontalAlignment = Alignment.CenterHorizontally,
           verticalArrangement = Arrangement.Center){

           Text(text = "Main Screen")

       }

    }

}