package com.example.mona.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import com.example.mona.R

@Composable
fun OverviewScreen() {
    Image(
        painter = painterResource(id = R.drawable.home_bg),
        contentDescription = null,
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White),
        contentScale = ContentScale.Crop
    )
}