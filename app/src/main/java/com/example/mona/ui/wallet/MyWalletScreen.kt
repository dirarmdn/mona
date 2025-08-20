package com.example.mona.ui.wallet

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mona.R
import com.example.mona.ui.components.WalletCard
import com.example.mona.ui.theme.BabyBlue
import com.example.mona.ui.theme.caveatFamily
import com.example.mona.ui.theme.plusjakartaFamily

@Composable
fun MyWalletScreen() {
    data class Wallet(val name: String, val balance: Int, val backgroundColor: Color)
    val wallets = listOf(
        Wallet("Gopay", 1000000, BabyBlue),
        Wallet("ShopeePay", 500000, Color.Yellow), // Orange Shopee
        Wallet("DANA", 750000, Color.Cyan),
        Wallet("OVO", 300000, Color.LightGray),
        Wallet("LinkAja", 200000, Color.Red),
        Wallet("Kartu Kredit", 1500000, Color.Magenta)
    )

    data class Category(val name: String, var isSelected: Boolean)

    val categories = listOf(
        Category("E-wallet", true),
        Category("Bank Account", false),
        Category("Cash", false),
        Category("Investment", false),
    )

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
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                text = "My Wallets",
                modifier = Modifier.padding(bottom = 16.dp, top = 54.dp),
                color = Color.Black,
                fontFamily = caveatFamily,
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
            )
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(32.dp)
            ) {
                items(categories) { category ->
                    Box(
                        modifier = Modifier
                            .defaultMinSize(minWidth = 100.dp)
                            .border(1.dp, Color.Black, RoundedCornerShape(15.dp))
                            .clip(RoundedCornerShape(18.dp))
                            .background(if (category.isSelected) Color.White else Color.Transparent)
                            .height(30.dp)
                            .padding(horizontal = 20.dp)
                            .clickable {
                                category.isSelected = !category.isSelected
                            },
                        contentAlignment = Alignment.Center,
                    ) {
                        Text(
                            text = category.name,
                            modifier = Modifier.fillMaxWidth(),
                            fontFamily = plusjakartaFamily,
                            fontWeight = FontWeight.Medium,
                            fontSize = 11.sp,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier
                    .fillMaxSize()
                    .padding(top = 16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(wallets) { wallet ->
                    WalletCard(
                        name = wallet.name,
                        balance = wallet.balance,
                        backgroundColor = wallet.backgroundColor
                    )
                }
            }
        }
    }


}

@Preview
@Composable
fun MyWalletScreenPreview() {
    MyWalletScreen()
}