package com.example.mona.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Assessment
import androidx.compose.material.icons.filled.AttachMoney
import androidx.compose.material.icons.filled.Home
import androidx.compose.ui.graphics.vector.ImageVector

enum class Destination(
    val route: String,
    val icon: ImageVector,
    val contentDescription: String
) {
    HOME("home", Icons.Default.Home, "Home"),
    WALLET("wallet", Icons.Default.AccountBalanceWallet, "My Wallet"),
    ADD("add", Icons.Default.Add, "Add Expense"),
    OVERVIEW("overview", Icons.Default.Assessment, "Overview"),
    BUDGET("budget", Icons.Default.AttachMoney, "Budget");
}
