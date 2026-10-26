package com.example.tracker.ui.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.absoluteOffset
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.modifier.modifierLocalConsumer
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.unit.dp
import com.example.tracker.ui.component.DonutCycleChart
import com.example.tracker.ui.theme.BackgroundGradient
import com.example.tracker.ui.theme.DarkTeal

@Composable
fun CalenderView(onNavigateToAnalysisView:() -> Unit) {

    Column(
        modifier = Modifier.fillMaxSize().background(BackgroundGradient),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Box(modifier = Modifier.fillMaxWidth().weight(2f), contentAlignment = Alignment.Center){
            DonutCycleChart(menstrualDays = 5f, follicularDays = 9f, ovulatoryDays = 2f, lutealDays = 12f, centerText = "Days till Period", daysUntilPeriod = 10f, modifier = Modifier.size(280.dp), onClick = onNavigateToAnalysisView)
        }
        Box(modifier = Modifier.fillMaxWidth().weight(3f), contentAlignment = Alignment.Center){
            Box(modifier = Modifier.size(380.dp).background(color = DarkTeal))
        }

    }
}