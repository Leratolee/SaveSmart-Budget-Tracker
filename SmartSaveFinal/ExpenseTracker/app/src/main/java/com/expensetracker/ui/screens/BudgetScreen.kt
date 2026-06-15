package com.SaveSmart.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.expensetracker.data.AppDatabase
import kotlinx.coroutines.launch

@Composable
fun BudgetScreen(navController: NavController) {
    var category by remember { mutableStateOf("") }
    var minGoal by remember { mutableStateOf("") }
    var maxGoal by remember { mutableStateOf("") }

    val context = androidx.compose.ui.platform.LocalContext.current
    val db = remember { AppDatabase.getDatabase(context) }
    val scope = rememberCoroutineScope()

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Set Min/Max Budget Goals", style = MaterialTheme.typography.headlineMedium)
        
        OutlinedTextField(value = category, onValueChange = { category = it }, label = { Text("Category") })
        OutlinedTextField(value = minGoal, onValueChange = { minGoal = it }, label = { Text("Min Goal") })
        OutlinedTextField(value = maxGoal, onValueChange = { maxGoal = it }, label = { Text("Max Goal") })
        
        Button(onClick = {
            scope.launch {
                val budget = com.expensetracker.data.Budget(
                    category = category,
                    minGoal = minGoal.toDoubleOrNull() ?: 0.0,
                    maxGoal = maxGoal.toDoubleOrNull() ?: 0.0
                )
                db.budgetDao().insert(budget)
                navController.popBackStack()
            }
        }) {
            Text("Save Budget Goals")
        }
    }
}