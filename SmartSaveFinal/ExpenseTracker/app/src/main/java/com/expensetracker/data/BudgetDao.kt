package com.expensetracker.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update

@Dao
interface BudgetDao {
    @Query("SELECT * FROM budgets")
    fun getAllBudgets(): kotlinx.coroutines.flow.Flow<List<Budget>>

    @Insert
    suspend fun insert(budget: Budget)

    @Update
    suspend fun update(budget: Budget)
}