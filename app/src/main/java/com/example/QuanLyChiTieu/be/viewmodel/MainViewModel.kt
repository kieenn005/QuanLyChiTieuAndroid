package com.example.QuanLyChiTieu.be.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.QuanLyChiTieu.be.dao.TransactionDao
import com.example.QuanLyChiTieu.be.data.Category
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
        // Lắng nghe thay đổi từ cơ sở dữ liệu
        viewModelScope.launch {
            dao.getAllTransactions().collectLatest { list ->
                _transactions.value = list
            }
        }
    }

    fun addTransaction(amount: Double, categoryId: Int, note: String, type: TransactionType) {
        viewModelScope.launch {
            val newTransaction = Transaction(
                amount = amount,
                categoryId = categoryId,
                date = System.currentTimeMillis(),
                note = note,
                type = type
            )
            dao.insertTransaction(newTransaction)
        }
    }

    // Các logic khác như tính tổng thu/chi, phân tích phần trăm sẽ được thêm vào đây
}

