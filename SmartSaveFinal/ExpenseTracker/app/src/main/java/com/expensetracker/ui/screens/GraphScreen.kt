package com.expensetracker.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.navigation.NavController
import com.github.mikephil.charting.charts.BarChart
import com.github.mikephil.charting.components.XAxis
import com.github.mikephil.charting.data.BarData
import com.github.mikephil.charting.data.BarDataSet
import com.github.mikephil.charting.data.BarEntry
import com.github.mikephil.charting.utils.ColorTemplate
import com.expensetracker.data.AppDatabase
import com.expensetracker.data.Budget
import com.expensetracker.data.Expense
import kotlinx.coroutines.flow.collectLatest

@Composable
fun GraphScreen(navController: NavController) {

    val context = LocalContext.current

    val db = remember {
        AppDatabase.getDatabase(context)
    }

    val expenseDao = db.expenseDao()
    val budgetDao = db.budgetDao()

    var expenses by remember {
        mutableStateOf<List<Expense>>(emptyList())
    }

    var budgets by remember {
        mutableStateOf<List<Budget>>(emptyList())
    }

    LaunchedEffect(Unit) {
        expenseDao.getAllExpenses().collectLatest {
            expenses = it
        }
    }

    LaunchedEffect(Unit) {
        budgetDao.getAllBudgets().collectLatest {
            budgets = it
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Category Spending Graph",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(20.dp))

        AndroidView(
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp),

            factory = { ctx ->

                val chart = BarChart(ctx)

                val groupedExpenses = expenses.groupBy { it.category }

                val entries = ArrayList<BarEntry>()

                groupedExpenses.entries.forEachIndexed { index, item ->

                    val total =
                        item.value.sumOf { expense ->
                            expense.amount
                        }

                    entries.add(
                        BarEntry(
                            index.toFloat(),
                            total.toFloat()
                        )
                    )
                }

                val dataSet = BarDataSet(entries, "Spending by Category")

                dataSet.colors = ColorTemplate.MATERIAL_COLORS.toList()

                chart.data = BarData(dataSet)

                chart.xAxis.position = XAxis.XAxisPosition.BOTTOM
                chart.xAxis.granularity = 1f

                chart.description.isEnabled = false
                chart.animateY(1000)
                chart.invalidate()

                chart
            }
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                navController.popBackStack()
            }
        ) {
            Text("Back to Dashboard")
        }
    }
}