package com.example.tracker.ui.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.tracker.ui.theme.BackgroundGradient
import com.example.tracker.ui.component.StartButton

@Composable
fun StartView(onNavigateToCalenderView:() -> Unit) {

    Column(
        modifier = Modifier.fillMaxSize().background(BackgroundGradient),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        StartButton(onNavigateToCalenderView
        )
    }
}