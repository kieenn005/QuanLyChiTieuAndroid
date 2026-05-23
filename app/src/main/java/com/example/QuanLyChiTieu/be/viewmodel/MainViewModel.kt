package com.example.QuanLyChiTieu.be.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.QuanLyChiTieu.be.dao.TransactionDao
import com.example.QuanLyChiTieu.be.data.Transaction
import com.example.QuanLyChiTieu.be.data.TransactionType
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class MainViewModel(private val dao: TransactionDao) : ViewModel() {

    private val _transactions = MutableStateFlow<List<Transaction>>(emptyList())
    val transactions: StateFlow<List<Transaction>> = _transactions.asStateFlow()

    init {
        viewModelScope.launch {
            dao.getAllTransactions().collectLatest { list ->
                _transactions.value = list
            }
        }
    }

    fun addTransaction(amount: Double, categoryId: Int, note: String, type: TransactionType) {
        viewModelScope.launch {
            dao.insertTransaction(
                Transaction(
                    amount = amount,
                    categoryId = categoryId,
                    date = System.currentTimeMillis(),
                    note = note.ifBlank { null },
                    type = type
                )
            )
        }
    }

    fun totalExpense(): Double =
        _transactions.value
            .filter { it.type == TransactionType.EXPENSE }
            .sumOf { it.amount }

    fun totalIncome(): Double =
        _transactions.value
            .filter { it.type == TransactionType.INCOME }
            .sumOf { it.amount }

    fun categoryTotals(type: TransactionType): Map<Int, Double> =
        _transactions.value
            .filter { it.type == type }
            .groupBy { it.categoryId }
            .mapValues { (_, items) -> items.sumOf { it.amount } }

    class Factory(private val dao: TransactionDao) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(MainViewModel::class.java)) {
                return MainViewModel(dao) as T
            }
            throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}
