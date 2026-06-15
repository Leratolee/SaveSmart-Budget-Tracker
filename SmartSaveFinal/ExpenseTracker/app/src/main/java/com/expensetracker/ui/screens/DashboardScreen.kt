package com.savesmart.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun DashboardScreen(navController: NavController) {
    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text("Dashboard", style = MaterialTheme.typography.headlineLarge)
        
        Button(onClick = { navController.navigate("expenses") }) { Text("View Expenses") }
        Button(onClick = { navController.navigate("add_expense") }) { Text("Add Expense") }
        Button(onClick = { navController.navigate("categories") }) { Text("Manage Categories") }
        Button(onClick = { navController.navigate("budget") }) { Text("Set Budgets") }
        Button(onClick = { navController.navigate("graph") }) { Text("View Spending Graph") }
        
        // Visual progress for min/max goals - Placeholder
        Text("Budget Progress (Min/Max Goals): 75% on track")
        LinearProgressIndicator(progress = 0.75f, modifier = Modifier.fillMaxWidth())
    }
}