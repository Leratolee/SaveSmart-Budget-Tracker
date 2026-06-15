package com.SaveSmart.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.expensetracker.data.AppDatabase

@Composable
fun ExpenseListScreen(navController: NavController) {
    val context = androidx.compose.ui.platform.LocalContext.current
    val db = remember { AppDatabase.getDatabase(context) }
    val expenses = remember { mutableStateOf<List<com.expensetracker.data.Expense>>(emptyList()) }

    LaunchedEffect(Unit) {
        db.expenseDao().getAllExpenses().collect { expenses.value = it }
    }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Expense List", style = MaterialTheme.typography.headlineMedium)
        expenses.value.forEach { expense ->
            Text("${expense.description}: R${expense.amount} - ${expense.category}")
        }
        Button(onClick = { navController.popBackStack() }) { Text("Back") }
    }
}