package com.uth.todo.ui.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.uth.todo.ui.theme.*

@Composable
fun ProfileScreen(
    userName: String,
    userEmail: String,
    completedCount: Int,
    totalCount: Int,
    onBackClick: () -> Unit = {},
    onLogout: () -> Unit
) {
    val initials = userName.trim().split(" ")
        .filter { it.isNotBlank() }
        .take(2)
        .mapNotNull { it.firstOrNull()?.uppercaseChar() }
        .joinToString("")
        .ifEmpty { "MA" }

    val completionRate = if (totalCount > 0) (completedCount * 100 / totalCount) else 0
    val primary = MaterialTheme.colorScheme.primary
    val primaryContainer = MaterialTheme.colorScheme.primaryContainer
    val bg = MaterialTheme.colorScheme.background
    val surface = MaterialTheme.colorScheme.surface
    val onBg = MaterialTheme.colorScheme.onBackground
    val onVar = MaterialTheme.colorScheme.onSurfaceVariant

    Column(modifier = Modifier.fillMaxSize().background(bg)) {
        Row(
            modifier = Modifier.fillMaxWidth().background(surface).padding(horizontal = 8.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextButton(onClick = onBackClick) {
                Icon(Icons.Filled.ArrowBack, null, tint = primary, modifier = Modifier.size(20.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text("Cài đặt", color = primary, fontSize = 16.sp)
            }
            Text("Hồ sơ", fontSize = 17.sp, fontWeight = FontWeight.SemiBold, color = onBg)
            TextButton(onClick = { /* Edit */ }) {
                Text("Sửa", color = primary, fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
            }
        }

        HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.25f), thickness = 0.5.dp)

        Column(
            modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(12.dp))
            Box(
                modifier = Modifier.size(80.dp).clip(CircleShape).background(primaryContainer),
                contentAlignment = Alignment.Center
            ) {
                Text(initials, color = primary, fontSize = 28.sp, fontWeight = FontWeight.Bold)
            }
            Spacer(modifier = Modifier.height(12.dp))
            Text(userName, fontSize = 20.sp, fontWeight = FontWeight.Bold, color = onBg)
            Text(userEmail, fontSize = 14.sp, color = onVar)
            Spacer(modifier = Modifier.height(4.dp))

            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                Icon(Icons.Filled.CheckCircle, null, tint = UTHGreen, modifier = Modifier.size(14.dp))
                Text("Đã liên kết tài khoản Google", fontSize = 12.sp, color = UTHGreen)
            }

            Spacer(modifier = Modifier.height(24.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                StatItem("$completedCount", "Việc đã xong")
                StatItem("12", "Chuỗi liên tiếp")
                StatItem("$completionRate%", "Đúng hạn")
            }

            Spacer(modifier = Modifier.height(24.dp))
            Surface(shape = RoundedCornerShape(16.dp), color = surface, shadowElevation = 1.dp, modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Tuần này", fontWeight = FontWeight.SemiBold, fontSize = 15.sp, color = onBg)
                        Text("${minOf(completedCount, totalCount)}/$totalCount việc", fontSize = 13.sp, color = onVar)
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                    Row(modifier = Modifier.fillMaxWidth().height(100.dp), horizontalArrangement = Arrangement.SpaceEvenly, verticalAlignment = Alignment.Bottom) {
                        val days = listOf("T2", "T3", "T4", "T5", "T6", "T7", "CN")
                        val heights = listOf(0.3f, 0.7f, 0.5f, 0.4f, 0.2f, 0.1f, 0.0f)
                        days.forEachIndexed { index, day ->
                            Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Bottom, modifier = Modifier.weight(1f)) {
                                Box(
                                    modifier = Modifier
                                        .width(16.dp)
                                        .fillMaxHeight(fraction = maxOf(heights[index], 0.05f))
                                        .background(if (index == 1) primary else primaryContainer, RoundedCornerShape(topStart = 4.dp, topEnd = 4.dp))
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(day, fontSize = 11.sp, color = if (index == 1) primary else onVar, fontWeight = if (index == 1) FontWeight.Bold else FontWeight.Normal)
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))
            Surface(shape = RoundedCornerShape(14.dp), color = surface, shadowElevation = 1.dp, modifier = Modifier.fillMaxWidth()) {
                Column {
                    SettingItem(Icons.Filled.CloudSync, "Đồng bộ dữ liệu", "Vừa xong")
                    HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.25f), modifier = Modifier.padding(horizontal = 16.dp))
                    SettingItem(Icons.Filled.Lock, "Quyền riêng tư")
                }
            }

            Spacer(modifier = Modifier.height(20.dp))
            TextButton(onClick = onLogout, modifier = Modifier.fillMaxWidth()) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Icon(Icons.Filled.Logout, null, tint = UTHRed, modifier = Modifier.size(18.dp))
                    Text("Đăng xuất", color = UTHRed, fontSize = 15.sp)
                }
            }
            Spacer(modifier = Modifier.height(40.dp))
        }
    }
}

@Composable
private fun StatItem(value: String, label: String) {
    Surface(shape = RoundedCornerShape(12.dp), color = MaterialTheme.colorScheme.surface, shadowElevation = 1.dp, modifier = Modifier.width(100.dp)) {
        Column(modifier = Modifier.padding(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text(value, fontSize = 22.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onBackground)
            Text(label, fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant, textAlign = TextAlign.Center)
        }
    }
}

@Composable
private fun SettingItem(icon: androidx.compose.ui.graphics.vector.ImageVector, title: String, trailing: String? = null) {
    Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 14.dp), verticalAlignment = Alignment.CenterVertically) {
        Icon(icon, null, tint = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.size(20.dp))
        Spacer(modifier = Modifier.width(12.dp))
        Text(title, fontSize = 15.sp, color = MaterialTheme.colorScheme.onBackground, modifier = Modifier.weight(1f))
        if (trailing != null) Text(trailing, fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}
