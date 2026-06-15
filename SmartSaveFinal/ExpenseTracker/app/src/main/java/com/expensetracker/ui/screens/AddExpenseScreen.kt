package com.SaveSmart.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.expensetracker.data.AppDatabase
import kotlinx.coroutines.launch
import java.util.Date

@Composable
fun AddExpenseScreen(navController: NavController) {
    var amount by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("Food") }

    val context = androidx.compose.ui.platform.LocalContext.current
    val db = remember { AppDatabase.getDatabase(context) }
    val scope = rememberCoroutineScope()

    Column(modifier = Modifier.padding(16.dp) ){
        Text("Add New Expense", style = MaterialTheme.typography.headlineMedium)
        
        OutlinedTextField(value = amount, onValueChange = { amount = it }, label = { Text("Amount") })
        OutlinedTextField(value = description, onValueChange = { description = it }, label = { Text("Description") })
        
        Button(onClick = {
            scope.launch {
                val expense = com.expensetracker.data.Expense(
                    amount = amount.toDoubleOrNull() ?: 0.0,
                    date = Date(),
                    description = description,
                    category = category
                )
                db.expenseDao().insert(expense)
                navController.popBackStack()
            }
        }) {
            Text("Save Expense")
        }
    }
}