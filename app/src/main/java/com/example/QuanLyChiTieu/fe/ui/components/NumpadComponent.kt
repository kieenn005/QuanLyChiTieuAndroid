package com.example.QuanLyChiTieu.fe.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun NumpadComponent(
    onDigitClick: (String) -> Unit,
    onDeleteClick: () -> Unit,
    onDoneClick: () -> Unit,
    doneLabel: String = "Xong",
    doneColor: Color = Color(0xFFFFD84D)
) {
    val buttons = listOf(
        listOf("7", "8", "9", "Hôm nay"),
        listOf("4", "5", "6", "+"),
        listOf("1", "2", "3", "-"),
        listOf(".", "0", "back", doneLabel)
    )

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        buttons.forEach { row ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                row.forEach { label ->
                    val isDone = label == doneLabel
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .aspectRatio(1.95f)
                            .clip(RoundedCornerShape(4.dp))
                            .background(if (isDone) doneColor else Color.White)
                            .clickable {
                                when (label) {
                                    "back" -> onDeleteClick()
                                    doneLabel -> onDoneClick()
                                    "+", "-", "Hôm nay" -> Unit
                                    else -> onDigitClick(label)
                                }
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        if (label == "back") {
                            Text(
                                text = "⌫",
                                fontSize = 24.sp,
                                fontWeight = FontWeight.Medium,
                                color = Color.Black
                            )
                        } else {
                            Text(
                                text = label,
                                fontSize = if (label == "Hôm nay") 15.sp else 24.sp,
                                fontWeight = FontWeight.Medium,
                                color = Color.Black
                            )
                        }
                    }
                }
            }
        }
    }
}
