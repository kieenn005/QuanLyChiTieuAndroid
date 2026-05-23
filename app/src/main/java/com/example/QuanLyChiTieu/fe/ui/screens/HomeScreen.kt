package com.example.QuanLyChiTieu.fe.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Assessment
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.Work
import androidx.compose.material3.Divider
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.QuanLyChiTieu.be.data.Transaction
import com.example.QuanLyChiTieu.be.data.TransactionType
import com.example.QuanLyChiTieu.be.viewmodel.MainViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

private val Yellow = Color(0xFFFFD84D)
private const val MonthlyBudget = 5_000.0

@Composable
fun HomeScreen(
    viewModel: MainViewModel,
    onAddClick: () -> Unit = {}
) {
    val transactions by viewModel.transactions.collectAsState()
    var selectedTab by remember { mutableIntStateOf(0) }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = onAddClick,
                containerColor = Yellow,
                contentColor = Color.Black,
                shape = CircleShape
            ) {
                Icon(Icons.Filled.Add, contentDescription = "Thêm")
            }
        },
        bottomBar = {
            MoneyBottomBar(selectedTab = selectedTab, onTabSelected = { selectedTab = it })
        },
        floatingActionButtonPosition = androidx.compose.material3.FabPosition.Center
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White)
                .padding(paddingValues)
        ) {
            when (selectedTab) {
                0 -> RecordsScreen(transactions)
                1 -> ChartScreen(transactions)
                2 -> ReportScreen(transactions)
                else -> ProfileScreen(transactions)
            }
        }
    }
}

@Composable
private fun MoneyBottomBar(selectedTab: Int, onTabSelected: (Int) -> Unit) {
    val items = listOf(
        Triple("Hồ sơ", Icons.Filled.ReceiptLong, 0),
        Triple("Đồ thị", Icons.Filled.BarChart, 1),
        Triple("Báo cáo", Icons.Filled.Assessment, 2),
        Triple("Tôi", Icons.Filled.Person, 3)
    )

    NavigationBar(
        containerColor = Color.White,
        tonalElevation = 6.dp,
        modifier = Modifier.navigationBarsPadding()
    ) {
        items.forEach { (label, icon, index) ->
            NavigationBarItem(
                selected = selectedTab == index,
                onClick = { onTabSelected(index) },
                icon = { Icon(icon, contentDescription = label) },
                label = { Text(label, fontSize = 11.sp) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = Yellow,
                    selectedTextColor = Yellow,
                    indicatorColor = Color.Transparent,
                    unselectedIconColor = Color(0xFF666666),
                    unselectedTextColor = Color(0xFF666666)
                )
            )
        }
    }
}

@Composable
private fun RecordsScreen(transactions: List<Transaction>) {
    val totalExpense = transactions.filter { it.type == TransactionType.EXPENSE }.sumOf { it.amount }
    val totalIncome = transactions.filter { it.type == TransactionType.INCOME }.sumOf { it.amount }

    Column(modifier = Modifier.fillMaxSize()) {
        HomeHeader(totalExpense = totalExpense, totalIncome = totalIncome)

        if (transactions.isEmpty()) {
            EmptyState("Bấm + để thêm khoản thu hoặc chi đầu tiên.")
        } else {
            LazyColumn(modifier = Modifier.fillMaxSize()) {
                val grouped = transactions.groupBy { dayLabel(it.date) }
                grouped.forEach { (day, items) ->
                    item {
                        DayHeader(day = day, items = items)
                    }
                    items(items) { transaction ->
                        TransactionRow(transaction)
                    }
                }
            }
        }
    }
}

@Composable
private fun HomeHeader(totalExpense: Double, totalIncome: Double) {
    val month = SimpleDateFormat("MM", Locale.getDefault()).format(Date())
    val year = SimpleDateFormat("yyyy", Locale.getDefault()).format(Date())

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Yellow)
            .statusBarsPadding()
            .padding(horizontal = 22.dp, vertical = 18.dp)
    ) {
        Text(
            text = "Quản lý tiền",
            fontWeight = FontWeight.Bold,
            fontSize = 21.sp,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
        Spacer(modifier = Modifier.height(22.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.Bottom
        ) {
            Column(modifier = Modifier.width(92.dp)) {
                Text(year, fontSize = 15.sp, color = Color(0xFF6B642D))
                Text("$month ▼", fontSize = 32.sp, color = Color.Black)
            }
            Divider(
                color = Color(0xFFB99D1C),
                modifier = Modifier
                    .height(56.dp)
                    .width(1.dp)
            )
            SummaryMetric("Chi phí", -totalExpense, Modifier.weight(1f))
            SummaryMetric("Thu nhập", totalIncome, Modifier.weight(1f))
        }
    }
}

@Composable
private fun SummaryMetric(label: String, amount: Double, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(label, color = Color(0xFF6B642D), fontSize = 15.sp)
        Spacer(modifier = Modifier.height(8.dp))
        Text(money(amount), fontSize = 20.sp, color = Color(0xFF333333))
    }
}

@Composable
private fun DayHeader(day: String, items: List<Transaction>) {
    val expense = items.filter { it.type == TransactionType.EXPENSE }.sumOf { it.amount }
    val income = items.filter { it.type == TransactionType.INCOME }.sumOf { it.amount }
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFFFAFAFA))
            .padding(horizontal = 18.dp, vertical = 9.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(day, color = Color.Gray, fontSize = 13.sp)
        Text("Chi phí: ${money(-expense)}   Thu nhập: ${money(income)}", color = Color.Gray, fontSize = 13.sp)
    }
}

@Composable
private fun TransactionRow(transaction: Transaction) {
    val category = categoryById(transaction.categoryId)
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 22.dp, vertical = 13.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        CategoryIcon(category)
        Spacer(modifier = Modifier.width(14.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(category.name, fontSize = 19.sp, color = Color.Black)
            if (!transaction.note.isNullOrBlank()) {
                Text(transaction.note, fontSize = 12.sp, color = Color.Gray, maxLines = 1)
            }
        }
        val signedAmount = if (transaction.type == TransactionType.EXPENSE) -transaction.amount else transaction.amount
        Text(money(signedAmount), color = Color(0xFF666666), fontSize = 16.sp)
    }
    Divider(color = Color(0xFFF0F0F0), modifier = Modifier.padding(start = 88.dp))
}

@Composable
private fun ChartScreen(transactions: List<Transaction>) {
    val expense = transactions.filter { it.type == TransactionType.EXPENSE }
    val totals = expense.groupBy { it.categoryId }.mapValues { it.value.sumOf(Transaction::amount) }
    val sorted = totals.entries.sortedByDescending { it.value }
    val totalExpense = expense.sumOf { it.amount }

    Column(modifier = Modifier.fillMaxSize()) {
        ChartHeader()
        if (sorted.isEmpty()) {
            EmptyState("Chưa có dữ liệu chi phí để vẽ biểu đồ.")
        } else {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                DonutChart(
                    slices = sorted.take(5).map { categoryById(it.key).color to it.value },
                    total = totalExpense,
                    modifier = Modifier.size(170.dp)
                )
                Spacer(modifier = Modifier.width(22.dp))
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    sorted.take(5).forEach { entry ->
                        val category = categoryById(entry.key)
                        LegendRow(category.name, category.color, entry.value / totalExpense)
                    }
                }
            }

            LazyColumn {
                items(sorted) { entry ->
                    val category = categoryById(entry.key)
                    val percent = entry.value / totalExpense
                    CategoryTotalRow(category, percent, entry.value)
                }
            }
        }
    }
}

@Composable
private fun ReportScreen(transactions: List<Transaction>) {
    val expense = transactions.filter { it.type == TransactionType.EXPENSE }.sumOf { it.amount }
    val income = transactions.filter { it.type == TransactionType.INCOME }.sumOf { it.amount }
    val remaining = MonthlyBudget - expense
    val usedRatio = (expense / MonthlyBudget).coerceIn(0.0, 1.0)

    Column(modifier = Modifier.fillMaxSize()) {
        SimpleTitleHeader("Báo cáo")
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),
            color = Color.White,
            shape = RoundedCornerShape(2.dp),
            tonalElevation = 1.dp,
            shadowElevation = 1.dp
        ) {
            Row(
                modifier = Modifier.padding(18.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.width(96.dp)) {
                    Text("Tháng này", fontWeight = FontWeight.SemiBold, fontSize = 19.sp)
                    Spacer(modifier = Modifier.height(22.dp))
                    Text(SimpleDateFormat("MM", Locale.getDefault()).format(Date()), fontSize = 34.sp)
                }
                Divider(
                    modifier = Modifier
                        .height(54.dp)
                        .width(1.dp),
                    color = Color.LightGray
                )
                SummaryMetric("Chi phí", -expense, Modifier.weight(1f))
                SummaryMetric("Thu nhập", income, Modifier.weight(1f))
            }
        }

        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 18.dp),
            color = Color.White,
            shape = RoundedCornerShape(2.dp),
            tonalElevation = 1.dp,
            shadowElevation = 1.dp
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Ngân sách hàng tháng", fontSize = 20.sp, fontWeight = FontWeight.SemiBold)
                    Text("Cài đặt", modifier = Modifier.background(Yellow, RoundedCornerShape(4.dp)).padding(horizontal = 10.dp, vertical = 5.dp))
                }
                Spacer(modifier = Modifier.height(18.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    BudgetRing(usedRatio, Modifier.size(120.dp))
                    Spacer(modifier = Modifier.width(28.dp))
                    Column {
                        Text("THĂNG BẰNG :   ${money(remaining)}", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                        Divider(modifier = Modifier.padding(vertical = 6.dp))
                        Text("Ngân sách :     ${money(MonthlyBudget)}", fontSize = 16.sp)
                        Text("Chi phí :       ${money(expense)}", fontSize = 16.sp)
                    }
                }
            }
        }
    }
}

@Composable
private fun ProfileScreen(transactions: List<Transaction>) {
    Column(modifier = Modifier.fillMaxSize()) {
        SimpleTitleHeader("Tôi")
        EmptyState("Tổng số giao dịch: ${transactions.size}\nDữ liệu được lưu cục bộ bằng Room.")
    }
}

@Composable
private fun ChartHeader() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Yellow)
            .statusBarsPadding()
            .padding(horizontal = 18.dp, vertical = 18.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Chi phí ▼", fontSize = 22.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(18.dp))
        Row(
            modifier = Modifier
                .fillMaxWidth(0.8f)
                .clip(RoundedCornerShape(5.dp))
                .background(Color.Black)
        ) {
            Text(
                "Tháng",
                modifier = Modifier
                    .weight(1f)
                    .padding(vertical = 8.dp),
                color = Yellow,
                textAlign = TextAlign.Center,
                fontSize = 17.sp
            )
            Text(
                "Năm",
                modifier = Modifier
                    .weight(1f)
                    .background(Yellow)
                    .padding(vertical = 8.dp),
                color = Color.Black,
                textAlign = TextAlign.Center,
                fontSize = 17.sp
            )
        }
    }
}

@Composable
private fun SimpleTitleHeader(title: String) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(Yellow)
            .statusBarsPadding()
            .height(86.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(title, fontWeight = FontWeight.Bold, fontSize = 22.sp)
    }
}

@Composable
private fun CategoryTotalRow(category: UiCategory, percent: Double, amount: Double) {
    Column(modifier = Modifier.padding(horizontal = 18.dp, vertical = 10.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            CategoryIcon(category)
            Spacer(modifier = Modifier.width(14.dp))
            Text(category.name, fontSize = 18.sp)
            Spacer(modifier = Modifier.width(10.dp))
            Text("${(percent * 100).format(2)}%", color = Color(0xFF555555), fontSize = 15.sp)
            Spacer(modifier = Modifier.weight(1f))
            Text(money(amount), color = Color(0xFF555555), fontSize = 16.sp)
        }
        Spacer(modifier = Modifier.height(7.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .clip(RoundedCornerShape(20.dp))
                .background(Color(0xFFF2F2F2))
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(percent.toFloat().coerceIn(0.02f, 1f))
                    .fillMaxHeight()
                    .clip(RoundedCornerShape(20.dp))
                    .background(Yellow)
            )
        }
    }
}

@Composable
private fun CategoryIcon(category: UiCategory) {
    Box(
        modifier = Modifier
            .size(48.dp)
            .clip(CircleShape)
            .background(category.color),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = category.icon,
            contentDescription = category.name,
            tint = Color(0xFF303030),
            modifier = Modifier.size(25.dp)
        )
    }
}

@Composable
private fun DonutChart(slices: List<Pair<Color, Double>>, total: Double, modifier: Modifier = Modifier) {
    Box(modifier = modifier, contentAlignment = Alignment.Center) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            var startAngle = -90f
            slices.forEach { (color, value) ->
                val sweep = ((value / total) * 360f).toFloat()
                drawArc(
                    color = color,
                    startAngle = startAngle,
                    sweepAngle = sweep,
                    useCenter = false,
                    style = Stroke(width = 36.dp.toPx(), cap = StrokeCap.Butt),
                    size = Size(size.width - 36.dp.toPx(), size.height - 36.dp.toPx()),
                    topLeft = Offset(18.dp.toPx(), 18.dp.toPx())
                )
                startAngle += sweep
            }
        }
        Text(money(total), fontWeight = FontWeight.Bold, fontSize = 16.sp)
    }
}

@Composable
private fun BudgetRing(ratio: Double, modifier: Modifier = Modifier) {
    Box(modifier = modifier, contentAlignment = Alignment.Center) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            drawArc(
                color = Color(0xFFF2F2F2),
                startAngle = -90f,
                sweepAngle = 360f,
                useCenter = false,
                style = Stroke(width = 22.dp.toPx(), cap = StrokeCap.Round)
            )
            drawArc(
                color = Yellow,
                startAngle = -90f,
                sweepAngle = (ratio * 360f).toFloat(),
                useCenter = false,
                style = Stroke(width = 22.dp.toPx(), cap = StrokeCap.Round)
            )
        }
        Text("${(ratio * 100).format(2)}%", fontWeight = FontWeight.Bold, fontSize = 15.sp)
    }
}

@Composable
private fun LegendRow(name: String, color: Color, ratio: Double) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
            modifier = Modifier
                .size(16.dp)
                .clip(CircleShape)
                .background(color)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(name, fontSize = 14.sp, modifier = Modifier.width(82.dp))
        Text("${(ratio * 100).format(2)}%", color = Color(0xFF555555), fontSize = 13.sp)
    }
}

@Composable
private fun EmptyState(text: String) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(28.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(text, color = Color.Gray, textAlign = TextAlign.Center, fontSize = 16.sp)
    }
}

private fun categoryById(id: Int): UiCategory =
    (expenseCategories + incomeCategories).firstOrNull { it.id == id }
        ?: UiCategory(0, "Khác", Icons.Filled.Work, Color(0xFFE8E8E8))

private fun dayLabel(timestamp: Long): String =
    SimpleDateFormat("dd/MM  EEEE", Locale("vi", "VN")).format(Date(timestamp))

private fun money(amount: Double): String = "%.2f".format(Locale.US, amount)

private fun Double.format(digits: Int): String = "%.${digits}f".format(Locale.US, this)
