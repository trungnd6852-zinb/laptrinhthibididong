package com.example.thuchanh03   // TODO: đổi cho trùng package của project bạn

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize(), color = Color.White) {
                    CalculatorScreen()
                }
            }
        }
    }
}

// Màu các nút theo thiết kế
private val RedColor = Color(0xFFE0524B)
private val YellowColor = Color(0xFFDDA843)
private val PurpleColor = Color(0xFF5B3FE0)
private val BlackColor = Color(0xFF1C1C1C)

/** Tính kết quả từ 2 chuỗi nhập vào và phép toán đã chọn. */
private fun calculate(aText: String, bText: String, op: String?): String {
    val a = aText.toDoubleOrNull()
    val b = bText.toDoubleOrNull()
    if (a == null || b == null || op == null) return ""

    val result = when (op) {
        "+" -> a + b
        "-" -> a - b
        "*" -> a * b
        "/" -> {
            if (b == 0.0) return "Không thể chia cho 0"
            a / b
        }
        else -> return ""
    }
    // 8.0 -> "8", 2.5 -> "2.5"
    return if (result % 1.0 == 0.0) result.toLong().toString() else result.toString()
}

@Composable
fun CalculatorScreen() {
    // ----- State -----
    var numberA by remember { mutableStateOf("") }
    var numberB by remember { mutableStateOf("") }
    var selectedOp by remember { mutableStateOf<String?>(null) }

    // Kết quả được tính lại mỗi khi state đổi => hiển thị ngay lập tức
    val result = calculate(numberA, numberB, selectedOp)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(120.dp))

        Text(
            text = "Thực hành 03",
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium
        )

        Spacer(modifier = Modifier.height(80.dp))

        // Ô nhập số thứ nhất
        NumberField(value = numberA, onValueChange = { numberA = it })

        Spacer(modifier = Modifier.height(24.dp))

        // Hàng 4 nút phép toán
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            OpButton("+", RedColor, selectedOp == "+") { selectedOp = "+" }
            OpButton("-", YellowColor, selectedOp == "-") { selectedOp = "-" }
            OpButton("*", PurpleColor, selectedOp == "*") { selectedOp = "*" }
            OpButton("/", BlackColor, selectedOp == "/") { selectedOp = "/" }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Ô nhập số thứ hai
        NumberField(value = numberB, onValueChange = { numberB = it })

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Kết quả: $result",
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
private fun NumberField(value: String, onValueChange: (String) -> Unit) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = Modifier.fillMaxWidth(),
        singleLine = true,
        shape = RoundedCornerShape(16.dp),
        placeholder = { Text("Nhập số") },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
    )
}

@Composable
private fun OpButton(
    label: String,
    color: Color,
    selected: Boolean,
    onClick: () -> Unit
) {
    // Nút được chọn có viền đen (riêng nút "/" đã đen nên dùng viền xám)
    val borderColor = if (color == BlackColor) Color(0xFF9E9E9E) else Color.Black

    Box(
        modifier = Modifier
            .size(64.dp)
            .clip(RoundedCornerShape(10.dp))
            .background(color)
            .then(
                if (selected) Modifier.border(BorderStroke(3.dp, borderColor), RoundedCornerShape(10.dp))
                else Modifier
            )
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = label,
            color = Color.White,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )
    }
}
