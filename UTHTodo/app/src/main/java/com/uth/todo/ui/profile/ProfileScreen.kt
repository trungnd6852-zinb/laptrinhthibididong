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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    userName: String,
    userEmail: String,
    completedCount: Int,
    totalCount: Int,
    onLogout: () -> Unit
) {
    val initials = userName.split(" ").take(2)
        .map { it.firstOrNull()?.uppercaseChar() ?: ' ' }
        .joinToString("")

    val completionRate = if (totalCount > 0) (completedCount * 100 / totalCount) else 0

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(UTHBackground)
    ) {
        // Top bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(UTHWhite)
                .padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Filled.ArrowBack, contentDescription = null, tint = UTHBlue, modifier = Modifier.size(20.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text("Cài đặt", color = UTHBlue, fontSize = 16.sp)
            }
            Text(
                "Hồ sơ",
                fontSize = 17.sp,
                fontWeight = FontWeight.SemiBold,
                color = UTHBlack
            )
            TextButton(onClick = { /* Edit */ }) {
                Text("Sửa", color = UTHBlue, fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
            }
        }

        HorizontalDivider(color = UTHGrayLight, thickness = 0.5.dp)

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(12.dp))

            // Avatar
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .clip(CircleShape)
                    .background(UTHBlueLight),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = initials,
                    color = UTHBlue,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = userName,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = UTHBlack
            )
            Text(
                text = userEmail,
                fontSize = 14.sp,
                color = UTHGray
            )

            Spacer(modifier = Modifier.height(4.dp))

            // Google linked badge
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Icon(
                    Icons.Filled.CheckCircle,
                    contentDescription = null,
                    tint = UTHGreen,
                    modifier = Modifier.size(14.dp)
                )
                Text(
                    "Đã liên kết tài khoản Google",
                    fontSize = 12.sp,
                    color = UTHGreen
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Stats row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                StatItem(value = "$completedCount", label = "Việc đã xong")
                StatItem(value = "12", label = "Chuỗi liên tiếp") // placeholder streak
                StatItem(value = "$completionRate%", label = "Đúng hạn")
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Weekly chart card
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = UTHWhite,
                shadowElevation = 1.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("Tuần này", fontWeight = FontWeight.SemiBold, fontSize = 15.sp, color = UTHBlack)
                        Text(
                            "${minOf(completedCount, totalCount)}/$totalCount việc",
                            fontSize = 13.sp,
                            color = UTHGray
                        )
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                    // Simple bar chart
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(100.dp),
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        verticalAlignment = Alignment.Bottom
                    ) {
                        val days = listOf("T2", "T3", "T4", "T5", "T6", "T7", "CN")
                        val heights = listOf(0.3f, 0.7f, 0.5f, 0.4f, 0.2f, 0.1f, 0.0f)
                        days.forEachIndexed { index, day ->
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Bottom,
                                modifier = Modifier.weight(1f)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .width(16.dp)
                                        .fillMaxHeight(fraction = maxOf(heights[index], 0.05f))
                                        .background(
                                            if (index == 1) UTHBlue else UTHBlueLight, // T3 highlighted
                                            RoundedCornerShape(topStart = 4.dp, topEnd = 4.dp)
                                        )
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = day,
                                    fontSize = 11.sp,
                                    color = if (index == 1) UTHBlue else UTHGray,
                                    fontWeight = if (index == 1) FontWeight.Bold else FontWeight.Normal
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Settings list
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = UTHWhite,
                shadowElevation = 1.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column {
                    SettingItem(
                        icon = Icons.Filled.CloudSync,
                        title = "Đồng bộ dữ liệu",
                        trailing = "Vừa xong"
                    )
                    HorizontalDivider(color = UTHGrayLight, modifier = Modifier.padding(horizontal = 16.dp))
                    SettingItem(
                        icon = Icons.Filled.Lock,
                        title = "Quyền riêng tư"
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Logout
            TextButton(
                onClick = onLogout,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(Icons.Filled.Logout, contentDescription = null, tint = UTHRed, modifier = Modifier.size(18.dp))
                    Text("Đăng xuất", color = UTHRed, fontSize = 15.sp)
                }
            }

            Spacer(modifier = Modifier.height(40.dp))
        }
    }
}

@Composable
private fun StatItem(value: String, label: String) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = UTHWhite,
        shadowElevation = 1.dp,
        modifier = Modifier.width(100.dp)
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = value,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = UTHBlack
            )
            Text(
                text = label,
                fontSize = 11.sp,
                color = UTHGray,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
private fun SettingItem(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    trailing: String? = null
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, contentDescription = null, tint = UTHGray, modifier = Modifier.size(20.dp))
        Spacer(modifier = Modifier.width(12.dp))
        Text(title, fontSize = 15.sp, color = UTHBlack, modifier = Modifier.weight(1f))
        if (trailing != null) {
            Text(trailing, fontSize = 13.sp, color = UTHGray)
        }
    }
}
