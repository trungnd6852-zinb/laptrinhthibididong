package com.uth.todo.ui.notifications

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.uth.todo.ui.theme.*

@Composable
fun NotificationsScreen(
    viewModel: NotificationsViewModel,
    onAddTaskClick: () -> Unit,
    onReminderSettingsClick: () -> Unit
) {
    val notifications by viewModel.notifications.collectAsState()
    val primary = MaterialTheme.colorScheme.primary
    val bg = MaterialTheme.colorScheme.background
    val surface = MaterialTheme.colorScheme.surface
    val onBg = MaterialTheme.colorScheme.onBackground
    val onVar = MaterialTheme.colorScheme.onSurfaceVariant

    Column(modifier = Modifier.fillMaxSize().background(bg)) {
        Row(
            modifier = Modifier.fillMaxWidth().background(surface).padding(horizontal = 20.dp, vertical = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Thông báo", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = onBg)
            if (notifications.isNotEmpty()) {
                TextButton(onClick = { viewModel.markAllAsRead() }) {
                    Text("Đánh dấu đã đọc", color = primary, fontSize = 13.sp, fontWeight = FontWeight.Medium)
                }
            }
        }

        if (notifications.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize().padding(horizontal = 32.dp), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Box(contentAlignment = Alignment.BottomEnd) {
                        Box(
                            modifier = Modifier.size(84.dp).clip(CircleShape).background(MaterialTheme.colorScheme.primaryContainer),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Outlined.Notifications, null, tint = primary, modifier = Modifier.size(38.dp))
                        }
                        Box(
                            modifier = Modifier.size(24.dp).clip(CircleShape).background(UTHGreen),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Filled.Check, null, tint = UTHWhite, modifier = Modifier.size(14.dp))
                        }
                    }
                    Spacer(modifier = Modifier.height(20.dp))
                    Text("Chưa có thông báo nào", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = onBg)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        "Khi có việc sắp đến hạn, quá hạn hoặc lời nhắc, bạn sẽ thấy chúng ở đây.",
                        fontSize = 14.sp, color = onVar, textAlign = TextAlign.Center, lineHeight = 20.sp
                    )
                    Spacer(modifier = Modifier.height(24.dp))
                    Button(
                        onClick = onAddTaskClick,
                        shape = RoundedCornerShape(24.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = primary),
                        modifier = Modifier.height(46.dp)
                    ) {
                        Icon(Icons.Filled.Add, null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Thêm việc cần làm", fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    TextButton(onClick = onReminderSettingsClick) {
                        Text("Cài đặt nhắc việc", color = primary, fontSize = 14.sp, fontWeight = FontWeight.Medium)
                    }
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(notifications, key = { it.id }) { item -> NotificationCard(item) }
            }
        }
    }
}

@Composable
private fun NotificationCard(item: NotificationItem) {
    val primary = MaterialTheme.colorScheme.primary
    val primaryContainer = MaterialTheme.colorScheme.primaryContainer
    val surface = MaterialTheme.colorScheme.surface
    val onBg = MaterialTheme.colorScheme.onBackground
    val onVar = MaterialTheme.colorScheme.onSurfaceVariant

    val (icon, iconTint, iconBg) = when (item.type) {
        NotificationType.UPCOMING -> Triple(Icons.Filled.AccessAlarm, primary, primaryContainer)
        NotificationType.OVERDUE -> Triple(Icons.Filled.WarningAmber, UTHRed, UTHRed.copy(alpha = 0.14f))
        NotificationType.DONE -> Triple(Icons.Filled.CheckCircle, UTHGreen, UTHGreen.copy(alpha = 0.14f))
        NotificationType.REMINDER -> Triple(Icons.Filled.NotificationsActive, primary, primaryContainer)
    }

    Surface(shape = RoundedCornerShape(14.dp), color = surface, shadowElevation = 1.dp, modifier = Modifier.fillMaxWidth()) {
        Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.Top) {
            Box(modifier = Modifier.size(36.dp).clip(CircleShape).background(iconBg), contentAlignment = Alignment.Center) {
                Icon(icon, null, tint = iconTint, modifier = Modifier.size(18.dp))
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Text(item.title, fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = onBg)
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(item.timeLabel, fontSize = 12.sp, color = onVar)
                        if (item.isUnread) {
                            Box(modifier = Modifier.size(7.dp).clip(CircleShape).background(primary))
                        }
                    }
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(item.message, fontSize = 13.sp, color = onVar, lineHeight = 18.sp)
            }
        }
    }
}
