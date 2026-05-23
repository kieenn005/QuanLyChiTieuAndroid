package com.example.QuanLyChiTieu.fe.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(onAddClick: () -> Unit = {}) {
    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = { onAddClick() },
                containerColor = Color(0xFFFFD54F),
                contentColor = Color.Black,
                shape = RoundedCornerShape(50)
            ) {
                Icon(Icons.Filled.Add, contentDescription = "Thêm")
            }
        },
        floatingActionButtonPosition = FabPosition.Center
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(Color(0xFFF9F9F9))
        ) {
            // Header: Tổng thu chi màu vàng
            HomeHeader()
            
            // Danh sách các giao dịch (Demo UI)
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp)
            ) {
                item {
                    Text(
                        text = "14/09 Thứ Tư", 
                        fontSize = 12.sp, 
                        color = Color.Gray,
                        modifier = Modifier.padding(vertical = 8.dp)
                    )
                }
                // Các item demo...
                items(5) { index ->
                    TransactionItemDemo(
                        iconName = "Vận chuyển",
                        amount = "-300.00"
                    )
                }
            }
        }
    }
}

@Composable
fun HomeHeader() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFFFFD54F))
            .padding(24.dp)
    ) {
        Text(
            text = "Quản lý tiền", 
            fontWeight = FontWeight.Bold, 
            fontSize = 20.sp,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
        Spacer(modifier = Modifier.height(24.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text("2022", fontSize = 12.sp, color = Color.DarkGray)
                Text("09 ▼", fontSize = 32.sp, fontWeight = FontWeight.Bold)
            }
            Column(horizontalAlignment = Alignment.End) {
                Text("Chi phí", fontSize = 14.sp, color = Color.DarkGray)
                Text("-3164.00", fontSize = 20.sp, color = Color.Black)
            }
            Column(horizontalAlignment = Alignment.End) {
                Text("Thu nhập", fontSize = 14.sp, color = Color.DarkGray)
                Text("0.00", fontSize = 20.sp, color = Color.Black)
            }
        }
    }
}

@Composable
fun TransactionItemDemo(iconName: String, amount: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            // Vòng tròn Icon (Demo)
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .background(Color(0xFFE0E0E0), shape = RoundedCornerShape(20.dp)),
                contentAlignment = Alignment.Center
            ) {
                // Placeholder cho Icon thật
                Text(iconName.take(1))
            }
            Spacer(modifier = Modifier.width(12.dp))
            Text(iconName, fontSize = 16.sp)
        }
        Text(amount, fontSize = 16.sp, color = Color.Gray)
    }
}

