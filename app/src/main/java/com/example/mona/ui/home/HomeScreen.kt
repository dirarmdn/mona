package com.example.mona.ui.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronLeft
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mona.R
import com.example.mona.ui.components.StickyNotesCard
import com.example.mona.ui.theme.BabyBlue
import com.example.mona.ui.theme.KindaGold
import com.example.mona.ui.theme.Sage
import com.example.mona.ui.theme.SoftPink
import com.example.mona.ui.theme.caveatFamily
import com.example.mona.ui.theme.plusjakartaFamily

@Composable
fun HomeScreen() {
    Image(
        painter = painterResource(id = R.drawable.home_bg),
        contentDescription = null,
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White),
        contentScale = ContentScale.Crop
    )
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .width(300.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier
                    .padding(top = 10.dp, bottom = 50.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                IconButton(onClick = { /* TODO */ }) {
                    Icon(
                        imageVector = Icons.Default.ChevronLeft,
                        contentDescription = "Previous",
                    )
                }
                Text(
                    text = "19 August",
                    fontFamily = caveatFamily,
                    fontWeight = FontWeight.Normal,
                    fontSize = 20.sp,
                )
                IconButton(onClick = { /* TODO */ }) {
                    Icon(
                        imageVector = Icons.Default.ChevronRight,
                        contentDescription = "Next"
                    )
                }
            }
            Text(
                text = "Track your money or monangis aja",
                fontFamily = plusjakartaFamily,
                fontWeight = FontWeight.Normal,
                fontSize = 24.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(bottom = 24.dp, top = 16.dp),
            )
            Column {
                StickyNotesCard(
                    title = "Balance",
                    subtitle = "170000",
                    color = Sage
                )
                Spacer(modifier = Modifier.padding(vertical = 14.dp))
                StickyNotesCard(
                    title = "Expenses",
                    subtitle = "170000",
                    color = SoftPink
                )
                Spacer(modifier = Modifier.padding(vertical = 14.dp))
                StickyNotesCard(
                    title = "Income",
                    subtitle = "170000",
                    color = BabyBlue
                )
                Spacer(modifier = Modifier.padding(vertical = 14.dp))
                StickyNotesCard(
                    title = "Debt",
                    subtitle = "170000",
                    color = KindaGold
                )
            }
        }
    }
}

@Preview
@Composable
fun HomeScreenPreview() {
    HomeScreen()
}