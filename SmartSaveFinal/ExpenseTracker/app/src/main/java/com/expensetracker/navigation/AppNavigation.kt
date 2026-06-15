package com.expensetracker.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.expensetracker.ui.screens.LoginScreen
import com.expensetracker.ui.screens.DashboardScreen
import com.expensetracker.ui.screens.ExpenseListScreen
import com.expensetracker.ui.screens.AddExpenseScreen
import com.expensetracker.ui.screens.CategoryScreen
import com.expensetracker.ui.screens.BudgetScreen
import com.expensetracker.ui.screens.GraphScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "login") {
        composable("login") { LoginScreen(navController) }
        composable("dashboard") { DashboardScreen(navController) }
        composable("expenses") { ExpenseListScreen(navController) }
        composable("add_expense") { AddExpenseScreen(navController) }
        composable("categories") { CategoryScreen(navController) }
        composable("budget") { BudgetScreen(navController) }
        composable("graph") { GraphScreen(navController) }
    }
}