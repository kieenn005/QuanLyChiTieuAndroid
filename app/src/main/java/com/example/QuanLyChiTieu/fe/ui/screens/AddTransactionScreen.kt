package com.example.QuanLyChiTieu.fe.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AttachMoney
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.CardGiftcard
import androidx.compose.material.icons.filled.Checkroom
import androidx.compose.material.icons.filled.DirectionsBus
import androidx.compose.material.icons.filled.Fastfood
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Flight
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocalHospital
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Pets
import androidx.compose.material.icons.filled.PhoneAndroid
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.SportsSoccer
import androidx.compose.material.icons.filled.Work
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.QuanLyChiTieu.be.data.TransactionType
import com.example.QuanLyChiTieu.be.viewmodel.MainViewModel
import com.example.QuanLyChiTieu.fe.ui.components.NumpadComponent

data class UiCategory(
    val id: Int,
    val name: String,
    val icon: ImageVector,
    val color: Color
)

val expenseCategories = listOf(
    UiCategory(1, "Mua sắm", Icons.Filled.ShoppingCart, Color(0xFFB9E0DF)),
    UiCategory(2, "Món ăn", Icons.Filled.Restaurant, Color(0xFFF6B3C4)),
    UiCategory(3, "Điện thoại", Icons.Filled.PhoneAndroid, Color(0xFF6FD0D0)),
    UiCategory(4, "Giải trí", Icons.Filled.Mic, Color(0xFFC8F2CE)),
    UiCategory(5, "Giáo dục", Icons.Filled.Book, Color(0xFFC3CFB8)),
    UiCategory(6, "Sắc đẹp", Icons.Filled.Favorite, Color(0xFFCAB2EC)),
    UiCategory(7, "Thể thao", Icons.Filled.SportsSoccer, Color(0xFFA8DDD9)),
    UiCategory(8, "Xã hội", Icons.Filled.Group, Color(0xFFE8E8E8)),
    UiCategory(9, "Vận chuyển", Icons.Filled.DirectionsBus, Color(0xFFEED174)),
    UiCategory(10, "Quần áo", Icons.Filled.Checkroom, Color(0xFFE8E8E8)),
    UiCategory(11, "Đi du lịch", Icons.Filled.Flight, Color(0xFFB8DDDB)),
    UiCategory(12, "Sức khỏe", Icons.Filled.LocalHospital, Color(0xFFE8E8E8)),
    UiCategory(13, "Vật cưng", Icons.Filled.Pets, Color(0xFFE8E8E8)),
    UiCategory(14, "Nhà ở", Icons.Filled.Home, Color(0xFFE8E8E8)),
    UiCategory(15, "Quà tặng", Icons.Filled.CardGiftcard, Color(0xFFE8E8E8)),
    UiCategory(16, "Khác", Icons.Filled.Work, Color(0xFFE8E8E8))
)

val incomeCategories = listOf(
    UiCategory(101, "Lương", Icons.Filled.AttachMoney, Color(0xFFB6E7C9)),
    UiCategory(102, "Thưởng", Icons.Filled.CardGiftcard, Color(0xFFFFD84D)),
    UiCategory(103, "Đầu tư", Icons.Filled.Work, Color(0xFFB9E0DF)),
    UiCategory(104, "Khác", Icons.Filled.AttachMoney, Color(0xFFE8E8E8))
)

@Composable
fun AddTransactionScreen(
    viewModel: MainViewModel,
    onBackClick: () -> Unit,
    onTransactionSaved: () -> Unit
) {
    var isExpense by remember { mutableStateOf(true) }
    var amount by remember { mutableStateOf("0") }
    var selectedCategory by remember { mutableStateOf<UiCategory?>(expenseCategories.first()) }
    var note by remember { mutableStateOf("") }
    var showError by remember { mutableStateOf(false) }

    val yellow = Color(0xFFFFD84D)
    val categories = if (isExpense) expenseCategories else incomeCategories

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF2F2F2))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(yellow)
                .statusBarsPadding()
                .padding(horizontal = 16.dp, vertical = 12.dp)
        ) {
            Box(modifier = Modifier.fillMaxWidth()) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Quay lại",
                    modifier = Modifier
                        .align(Alignment.CenterStart)
                        .size(28.dp)
                        .clickable { onBackClick() }
                )
                Text(
                    text = "Chỉnh sửa",
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp,
                    modifier = Modifier.align(Alignment.Center)
                )
            }

            Spacer(modifier = Modifier.height(18.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(6.dp))
                    .border(1.dp, Color.Black, RoundedCornerShape(6.dp))
            ) {
                TypeTab(
                    text = "Chi phí",
                    selected = isExpense,
                    onClick = {
                        isExpense = true
                        selectedCategory = expenseCategories.first()
                    }
                )
                TypeTab(
                    text = "Thu nhập",
                    selected = !isExpense,
                    onClick = {
                        isExpense = false
                        selectedCategory = incomeCategories.first()
                    }
                )
            }
        }

        LazyVerticalGrid(
            columns = GridCells.Fixed(4),
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .background(Color.White)
                .padding(horizontal = 14.dp, vertical = 18.dp),
            contentPadding = PaddingValues(bottom = 12.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(categories) { category ->
                val selected = category == selectedCategory
                Column(
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .clickable {
                            selectedCategory = category
                            showError = false
                        }
                        .padding(vertical = 4.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        modifier = Modifier
                            .size(54.dp)
                            .clip(CircleShape)
                            .background(if (selected) yellow else Color(0xFFEDEDED)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = category.icon,
                            contentDescription = category.name,
                            tint = Color(0xFF222222),
                            modifier = Modifier.size(28.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = category.name,
                        fontSize = 13.sp,
                        color = Color(0xFF222222),
                        maxLines = 1,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFFEAEAEA))
                .padding(10.dp)
        ) {
            Text(
                text = formatAmount(amount),
                fontSize = 34.sp,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(end = 10.dp),
                textAlign = TextAlign.End
            )

            TextField(
                value = note,
                onValueChange = { note = it },
                placeholder = { Text("Bản ghi nhớ: Nhập một bản ghi nhớ...") },
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent
                ),
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(4.dp))
            )

            if (showError) {
                Text(
                    text = "Vui lòng nhập số tiền lớn hơn 0.",
                    color = Color(0xFFD32F2F),
                    fontSize = 12.sp,
                    modifier = Modifier.padding(top = 6.dp)
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            NumpadComponent(
                onDigitClick = { digit ->
                    amount = when {
                        digit == "." && amount.contains(".") -> amount
                        amount == "0" && digit != "." -> digit
                        else -> amount + digit
                    }
                    showError = false
                },
                onDeleteClick = {
                    amount = if (amount.length <= 1) "0" else amount.dropLast(1)
                },
                onDoneClick = {
                    val parsedAmount = amount.toDoubleOrNull() ?: 0.0
                    val category = selectedCategory
                    if (parsedAmount <= 0.0 || category == null) {
                        showError = true
                    } else {
                        viewModel.addTransaction(
                            amount = parsedAmount,
                            categoryId = category.id,
                            note = note,
                            type = if (isExpense) TransactionType.EXPENSE else TransactionType.INCOME
                        )
                        onTransactionSaved()
                    }
                },
                doneLabel = "✓",
                doneColor = yellow
            )
        }
    }
}

@Composable
private fun RowScope.TypeTab(text: String, selected: Boolean, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .weight(1f)
            .background(if (selected) Color.Black else Color.Transparent)
            .clickable { onClick() }
            .padding(vertical = 8.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            color = if (selected) Color(0xFFFFD84D) else Color.Black,
            fontSize = 17.sp
        )
    }
}

fun formatAmount(raw: String): String {
    val clean = raw.ifBlank { "0" }
    val parts = clean.split(".")
    val intPart = parts.firstOrNull().orEmpty().toLongOrNull()?.let {
        "%,d".format(it).replace(",", ".")
    } ?: "0"
    return if (parts.size > 1) "$intPart,${parts[1]}" else intPart
}
