package com.example.QuanLyChiTieu.be.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

/**
 * Model đại diện cho một danh mục (ví dụ: Mua sắm, Đồ ăn, Tiền lương)
 */
@Entity(tableName = "categories")
data class Category(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,         // Tên danh mục (ví dụ: Vận chuyển, Mua sắm)
    val iconResId: Int,       // ID của resource icon trong Android
    val type: TransactionType // Là danh mục cho khoản Thu hay Chi
)

enum class TransactionType {
    INCOME,  // Thu nhập
    EXPENSE  // Chi phí
}

