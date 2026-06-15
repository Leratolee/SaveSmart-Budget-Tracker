package com.SaveSmart.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun CategoryScreen(navController: NavController) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Manage Categories", style = MaterialTheme.typography.headlineMedium)
        Text("Add categories like Groceries, Transport, Entertainment")
        Button(onClick = { navController.popBackStack() }) { Text("Back") }
    }
}