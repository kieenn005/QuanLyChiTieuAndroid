package com.example.QuanLyChiTieu.be.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

/**
 * Model đại diện cho một giao dịch (Thu/Chi)
 */
@Entity(tableName = "transactions")
data class Transaction(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val amount: Double,       // Số tiền
    val categoryId: Int,      // Khóa ngoại liên kết với Category
    val date: Long,           // Ngày thực hiện giao dịch (timestamp)
    val note: String?,        // Ghi chú thêm
    val type: TransactionType // Loại giao dịch
)

