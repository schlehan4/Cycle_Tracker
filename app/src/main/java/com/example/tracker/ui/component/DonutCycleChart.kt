package com.example.tracker.ui.component

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import com.example.tracker.ui.theme.DarkTeal
import com.example.tracker.ui.theme.Orange
import com.example.tracker.ui.theme.Pink
import com.example.tracker.ui.theme.DarkRed

import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.roundToInt

@Composable
fun DonutCycleChart(menstrualDays: Float,
                    follicularDays: Float,
                    ovulatoryDays: Float,
                    lutealDays: Float,
                    centerText: String,
                    daysUntilPeriod: Float,
                    modifier: Modifier = Modifier,
                    onClick:() -> Unit
){
    val phases = listOf(
        menstrualDays to DarkRed,
        follicularDays to Orange,
        ovulatoryDays to Pink,
        lutealDays to DarkTeal
    )
    val totalDays = phases.sumOf{ it.first.toDouble() }.toFloat()
    Box(
        //modifier = modifier.size(240.dp),
        modifier = modifier.fillMaxSize().clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ){
        Canvas(modifier = Modifier.matchParentSize()){
            val strokeWidth = 28.dp.toPx()
            val diameter = size.minDimension - strokeWidth
            val arcSize = Size(diameter, diameter)
            val topLeft = Offset(
                (size.width - diameter) / 2,
                (size.height - diameter) / 2
            )
            var startAngle = -90f

            phases.forEach { (days, color) ->
                if (days > 0f) {
                    val sweepAngle = days / totalDays * 360f

                    drawArc(
                        color = color,
                        startAngle = startAngle,
                        sweepAngle = sweepAngle,
                        useCenter = false,
                        topLeft = topLeft,
                        size = arcSize,
                        style = Stroke(
                            width = strokeWidth,
                            cap = StrokeCap.Butt
                        )
                    )

                    startAngle += sweepAngle
                }
            }
        }
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = centerText,
                color = Orange,
                fontFamily = italiana,
                fontSize =  28.sp,
            )
            Text(
                text = daysUntilPeriod.roundToInt().toString(),
                color = Orange,
                fontFamily = italiana,
                fontSize =  52.sp,
            )
        }

    }
}