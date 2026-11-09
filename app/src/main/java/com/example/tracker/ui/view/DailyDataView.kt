package com.example.tracker.ui.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.tracker.ui.component.CalenderTile
import com.example.tracker.ui.theme.BackgroundGradient

@Composable
fun DailyDataView(onNavigateToDailyData:() -> Unit){
    Column(
        modifier = Modifier.fillMaxSize().background(BackgroundGradient),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Daily Data in Progress"
        )
        CalenderTile(4, onClick = onNavigateToDailyData)
    }
}