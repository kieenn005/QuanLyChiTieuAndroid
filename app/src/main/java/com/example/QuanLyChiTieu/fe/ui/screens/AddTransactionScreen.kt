package com.example.QuanLyChiTieu.fe.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.QuanLyChiTieu.fe.ui.components.NumpadComponent

// Model danh mục chi tiêu
data class Category(
    val name: String,
    val emoji: String,
    val color: Color
)

val expenseCategories = listOf(
    Category("Ăn uống", "🍜", Color(0xFFFF7043)),
    Category("Mua sắm", "🛍️", Color(0xFFEC407A)),
    Category("Di chuyển", "🚗", Color(0xFF42A5F5)),
    Category("Giải trí", "🎮", Color(0xFF7E57C2)),
    Category("Y tế", "💊", Color(0xFF26C6DA)),
    Category("Hóa đơn", "📄", Color(0xFFFFCA28)),
    Category("Học tập", "📚", Color(0xFF66BB6A)),
    Category("Gia đình", "🏠", Color(0xFFFF8F00)),
    Category("Du lịch", "✈️", Color(0xFF26A69A)),
    Category("Thể thao", "⚽", Color(0xFF8D6E63)),
    Category("Quà tặng", "🎁", Color(0xFFF06292)),
    Category("Khác", "💰", Color(0xFF78909C))
)

val incomeCategories = listOf(
    Category("Lương", "💵", Color(0xFF43A047)),
    Category("Thưởng", "🎉", Color(0xFFFFCA28)),
    Category("Đầu tư", "📈", Color(0xFF1E88E5)),
    Category("Bán hàng", "🏪", Color(0xFFFF7043)),
    Category("Cho thuê", "🏠", Color(0xFF8D6E63)),
    Category("Khác", "💰", Color(0xFF78909C))
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddTransactionScreen(
    onBackClick: () -> Unit,
    onTransactionSaved: () -> Unit
) {
    var isExpense by remember { mutableStateOf(true) }
    var amount by remember { mutableStateOf("0") }
    var selectedCategory by remember { mutableStateOf<Category?>(null) }
    var note by remember { mutableStateOf("") }
    var showCategoryError by remember { mutableStateOf(false) }
    var showAmountError by remember { mutableStateOf(false) }

    val accentColor = if (isExpense) Color(0xFFFF5252) else Color(0xFF4CAF50)
    val categories = if (isExpense) expenseCategories else incomeCategories

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8F8F8))
    ) {
        // ─── Header ───────────────────────────────────────────────────
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(accentColor)
                .statusBarsPadding()
                .padding(horizontal = 16.dp, vertical = 12.dp)
        ) {
            // Nút Back
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Quay lại",
                tint = Color.White,
                modifier = Modifier
                    .align(Alignment.CenterStart)
                    .size(28.dp)
                    .clickable { onBackClick() }
            )

            // Tiêu đề
            Text(
                text = if (isExpense) "Thêm Chi Phí" else "Thêm Thu Nhập",
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp,
                modifier = Modifier.align(Alignment.Center)
            )
        }

        // ─── Toggle Chi / Thu ─────────────────────────────────────────
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
                .clip(RoundedCornerShape(24.dp))
                .background(Color(0xFFE0E0E0)),
        ) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(24.dp))
                    .background(if (isExpense) Color(0xFFFF5252) else Color.Transparent)
                    .clickable { isExpense = true; selectedCategory = null }
                    .padding(vertical = 10.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Chi phí",
                    fontWeight = FontWeight.SemiBold,
                    color = if (isExpense) Color.White else Color.Gray,
                    fontSize = 15.sp
                )
            }
            Box(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(24.dp))
                    .background(if (!isExpense) Color(0xFF4CAF50) else Color.Transparent)
                    .clickable { isExpense = false; selectedCategory = null }
                    .padding(vertical = 10.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Thu nhập",
                    fontWeight = FontWeight.SemiBold,
                    color = if (!isExpense) Color.White else Color.Gray,
                    fontSize = 15.sp
                )
            }
        }

        // ─── Hiển thị số tiền ────────────────────────────────────────
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(Color.White)
                .padding(horizontal = 20.dp, vertical = 16.dp)
        ) {
            Column {
                Text("Số tiền", fontSize = 12.sp, color = Color.Gray)
                Spacer(modifier = Modifier.height(4.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = if (isExpense) "- " else "+ ",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = accentColor
                    )
                    Text(
                        text = formatAmount(amount),
                        fontSize = 32.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF222222)
                    )
                    Text(
                        text = " ₫",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color.Gray
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // ─── Ghi chú ─────────────────────────────────────────────────
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(Color.White)
        ) {
            TextField(
                value = note,
                onValueChange = { note = it },
                placeholder = { Text("Ghi chú (tuỳ chọn)", color = Color.LightGray) },
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent
                ),
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        // ─── Lưới Danh mục ───────────────────────────────
        Row(
            modifier = Modifier.padding(horizontal = 20.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Danh mục",
                fontWeight = FontWeight.SemiBold,
                fontSize = 14.sp,
                color = if (showCategoryError) Color(0xFFFF5252) else Color.Gray
            )
            if (showCategoryError) {
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "⚠️ Bắt buộc chọn danh mục!",
                    fontSize = 12.sp,
                    color = Color(0xFFFF5252),
                    fontWeight = FontWeight.Medium
                )
            }
        }

        LazyVerticalGrid(
            columns = GridCells.Fixed(4),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp)
                .weight(1f),
            contentPadding = PaddingValues(4.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(categories) { category ->
                val isSelected = selectedCategory == category
                Column(
                    modifier = Modifier
                        .clip(RoundedCornerShape(12.dp))
                        .background(if (isSelected) category.color.copy(alpha = 0.15f) else Color.White)
                        .border(
                            width = if (isSelected) 2.dp else 0.dp,
                            color = if (isSelected) category.color else Color.Transparent,
                            shape = RoundedCornerShape(12.dp)
                        )
                        .clickable { selectedCategory = category }
                        .padding(vertical = 10.dp, horizontal = 4.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // Emoji Icon trong vòng tròn màu
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(category.color.copy(alpha = 0.2f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = category.emoji, fontSize = 20.sp)
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = category.name,
                        fontSize = 11.sp,
                        textAlign = TextAlign.Center,
                        color = if (isSelected) category.color else Color(0xFF555555),
                        fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal,
                        maxLines = 1
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(4.dp))

        // ─── Bàn phím số ─────────────────────────────────────────────
        NumpadComponent(
            onDigitClick = { digit ->
                amount = when {
                    digit == "." && amount.contains(".") -> amount
                    amount == "0" && digit != "." -> digit
                    else -> amount + digit
                }
            },
            onDeleteClick = {
                amount = if (amount.length <= 1) "0" else amount.dropLast(1)
            },
            onDoneClick = {
                // Validate trước khi lưu
                showCategoryError = selectedCategory == null
                showAmountError = amount == "0" || amount.isEmpty()

                if (!showCategoryError && !showAmountError) {
                    // TODO: Lưu vào database
                    onTransactionSaved()
                }
            },
            doneLabel = "✓",
            doneColor = accentColor
        )
    }
}

// Định dạng số tiền có dấu phẩy phân cách hàng nghìn
fun formatAmount(raw: String): String {
    if (raw.isEmpty()) return "0"
    val parts = raw.split(".")
    val intPart = parts[0].toLongOrNull()?.let {
        String.format("%,d", it).replace(",", ".")
    } ?: parts[0]
    return if (parts.size > 1) "$intPart,${parts[1]}" else intPart
}
