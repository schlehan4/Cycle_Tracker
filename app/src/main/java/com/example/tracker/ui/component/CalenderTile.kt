package com.example.tracker.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.PlatformTextStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.tracker.ui.theme.DarkTeal
import com.example.tracker.ui.theme.Orange

@Composable
fun CalenderTile(
    dayDate: Int = 1,
    onClick:() -> Unit
    ){
    Box(
        modifier = Modifier.size(40.dp,40.dp).background(color = DarkTeal.copy(0.4f), shape = RoundedCornerShape(8.dp)).clickable(onClick=onClick),
        contentAlignment = Alignment.Center

        )
    {
        Text(
            text = dayDate.toString(),
            color = Orange,
            fontFamily = italiana,
            fontSize = 18.sp
        )
    }
}