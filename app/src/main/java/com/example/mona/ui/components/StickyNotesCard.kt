package com.example.mona.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mona.ui.theme.Sage
import com.example.mona.ui.theme.caveatFamily
import com.example.mona.ui.theme.quicksandFamily

@Composable
fun StickyNotesCard(title: String, subtitle: String, color: Color) {
    Box(
        modifier = Modifier
            .shadow(
                elevation = 20.dp,
                spotColor = Color.Black
            )
            .background(color)
            .padding(16.dp)
            .height(70.dp)
            .width(180.dp),
        contentAlignment = Alignment.Center,
    ) {
        Column (
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                title,
                fontFamily = caveatFamily,
                fontWeight = FontWeight.Medium,
                fontSize = 18.sp,
            )
            Text(
                subtitle,
                fontFamily = quicksandFamily,
                fontWeight = FontWeight.Normal,
                fontSize = 36.sp,
            )
        }
    }
}

@Preview
@Composable
fun StickyNotesPreview() {
    StickyNotesCard("Expenses","170000", Sage)
}
