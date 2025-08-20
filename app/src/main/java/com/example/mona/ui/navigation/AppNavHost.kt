package com.example.mona.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.mona.ui.OverviewScreen
import com.example.mona.ui.budget.BudgetScreen
import com.example.mona.ui.home.HomeScreen
import com.example.mona.ui.wallet.MyWalletScreen

@Composable
fun AppNavHost(
    navController: NavHostController,
    startDestination: Destination,
) {
    NavHost(
        navController,
        startDestination = startDestination.route,
    ) {
        Destination.entries.forEach { destination ->
            composable(destination.route) {
                when (destination) {
                    Destination.HOME -> HomeScreen()
                    Destination.WALLET -> MyWalletScreen()
                    Destination.ADD -> {}
                    Destination.OVERVIEW -> OverviewScreen()
                    Destination.BUDGET -> BudgetScreen()
                }
            }
        }
    }
}