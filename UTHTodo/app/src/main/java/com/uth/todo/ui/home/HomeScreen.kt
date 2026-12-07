package com.uth.todo.ui.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.uth.todo.data.model.Task
import com.uth.todo.data.model.TaskGroup
import com.uth.todo.ui.theme.*
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

@Composable
fun HomeScreen(
    viewModel: HomeViewModel,
    userName: String,
    onTaskClick: (Long) -> Unit,
    onAddTaskClick: () -> Unit,
    onSeeAllClick: () -> Unit,
    onNotificationClick: () -> Unit = {}
) {
    val todayTasks by viewModel.todayTasks.collectAsState()
    val todayCompletedCount by viewModel.todayCompletedCount.collectAsState()
    val todayTotalCount by viewModel.todayTotalCount.collectAsState()
    val hocTapCount by viewModel.hocTapCount.collectAsState()
    val cuocSongCount by viewModel.cuocSongCount.collectAsState()

    val today = LocalDate.now()
    val dayOfWeek = today.dayOfWeek.getDisplayName(java.time.format.TextStyle.FULL, Locale("vi"))
    val dateStr = today.format(DateTimeFormatter.ofPattern("dd 'tháng' MM", Locale("vi")))
    val progressPercent = if (todayTotalCount > 0) (todayCompletedCount * 100 / todayTotalCount) else 0

    val initials = userName.trim().split(" ")
        .filter { it.isNotBlank() }
        .take(2)
        .mapNotNull { it.firstOrNull()?.uppercaseChar() }
        .joinToString("")
        .ifEmpty { "MA" }

    val displayGreetingName = userName.ifBlank { "UTH" }

    val primary = MaterialTheme.colorScheme.primary
    val bg = MaterialTheme.colorScheme.background
    val surface = MaterialTheme.colorScheme.surface
    val onBg = MaterialTheme.colorScheme.onBackground
    val onVar = MaterialTheme.colorScheme.onSurfaceVariant

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(bg),
        contentPadding = PaddingValues(bottom = 100.dp)
    ) {
        // Header (hỗ trợ cả Light Mode & Dark Mode như Ảnh 7)
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .background(MaterialTheme.colorScheme.primaryContainer, CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = initials,
                                color = primary,
                                fontWeight = FontWeight.SemiBold,
                                fontSize = 14.sp
                            )
                        }
                        Column {
                            Text(
                                text = "$dayOfWeek, $dateStr",
                                color = onVar,
                                fontSize = 12.sp
                            )
                            Text(
                                text = "Chào $displayGreetingName!",
                                color = onBg,
                                fontSize = 22.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(surface)
                            .clickable { onNotificationClick() },
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Notifications,
                            contentDescription = "Thông báo",
                            tint = onBg,
                            modifier = Modifier.size(20.dp)
                        )
                        Box(
                            modifier = Modifier
                                .align(Alignment.TopEnd)
                                .padding(8.dp)
                                .size(7.dp)
                                .clip(CircleShape)
                                .background(UTHRed)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Progress card
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = primary,
                    shadowElevation = 2.dp,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(18.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column {
                            Text(
                                text = "Tiến độ hôm nay",
                                color = UTHWhite.copy(alpha = 0.85f),
                                fontSize = 13.sp
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "$todayCompletedCount/$todayTotalCount việc",
                                color = UTHWhite,
                                fontSize = 24.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = if (progressPercent >= 50) "Đã hơn nửa chặng, cố lên!" else "Bắt đầu từ việc nhỏ nhất nhé.",
                                color = UTHWhite.copy(alpha = 0.8f),
                                fontSize = 12.sp
                            )
                        }
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier.size(58.dp)
                        ) {
                            CircularProgressIndicator(
                                progress = { if (todayTotalCount > 0) todayCompletedCount.toFloat() / todayTotalCount else 0f },
                                modifier = Modifier.fillMaxSize(),
                                color = UTHWhite,
                                trackColor = UTHWhite.copy(alpha = 0.25f),
                                strokeWidth = 5.dp
                            )
                            Text(
                                text = "$progressPercent%",
                                color = UTHWhite,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Category cards
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    CategoryCard(
                        icon = Icons.Filled.School,
                        iconTint = primary,
                        iconBg = MaterialTheme.colorScheme.primaryContainer,
                        title = "Học tập",
                        count = "$hocTapCount việc còn lại",
                        surfaceColor = surface,
                        onBg = onBg,
                        onVar = onVar,
                        modifier = Modifier
                            .weight(1f)
                            .clickable { onSeeAllClick() }
                    )
                    CategoryCard(
                        icon = Icons.Filled.Home,
                        iconTint = UTHOrange,
                        iconBg = UTHOrange.copy(alpha = 0.14f),
                        title = "Cuộc sống",
                        count = "$cuocSongCount việc còn lại",
                        surfaceColor = surface,
                        onBg = onBg,
                        onVar = onVar,
                        modifier = Modifier
                            .weight(1f)
                            .clickable { onSeeAllClick() }
                    )
                }
            }
        }

        // Today tasks header
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Việc hôm nay",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = onBg
                )
                TextButton(onClick = onSeeAllClick) {
                    Text("Xem tất cả", color = primary, fontSize = 14.sp)
                }
            }
        }

        if (todayTasks.isEmpty()) {
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(40.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(
                            Icons.Outlined.TaskAlt,
                            contentDescription = null,
                            tint = onVar,
                            modifier = Modifier.size(48.dp)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("Chưa có việc gì hôm nay", color = onVar, fontSize = 14.sp)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text("Nhấn + để thêm công việc mới", color = onVar.copy(alpha = 0.7f), fontSize = 12.sp)
                    }
                }
            }
        } else {
            items(todayTasks, key = { it.id }) { task ->
                TaskItem(
                    task = task,
                    onClick = { onTaskClick(task.id) },
                    onToggle = { viewModel.toggleTaskCompletion(task) }
                )
            }
        }
    }
}

@Composable
private fun CategoryCard(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    iconTint: Color,
    iconBg: Color,
    title: String,
    count: String,
    surfaceColor: Color,
    onBg: Color,
    onVar: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = surfaceColor,
        shadowElevation = 1.dp,
        modifier = modifier
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(34.dp)
                    .background(iconBg, RoundedCornerShape(10.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(imageVector = icon, contentDescription = null, tint = iconTint, modifier = Modifier.size(18.dp))
            }
            Column {
                Text(text = title, color = onBg, fontWeight = FontWeight.SemiBold, fontSize = 15.sp)
                Text(text = count, color = onVar, fontSize = 12.sp)
            }
        }
    }
}

@Composable
fun TaskItem(
    task: Task,
    onClick: () -> Unit,
    onToggle: () -> Unit
) {
    val primary = MaterialTheme.colorScheme.primary
    val surface = MaterialTheme.colorScheme.surface
    val onBg = MaterialTheme.colorScheme.onBackground
    val onVar = MaterialTheme.colorScheme.onSurfaceVariant

    Surface(
        shape = RoundedCornerShape(14.dp),
        color = surface,
        shadowElevation = 1.dp,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 4.dp)
            .clickable { onClick() }
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onToggle, modifier = Modifier.size(28.dp)) {
                Icon(
                    imageVector = if (task.isCompleted) Icons.Filled.CheckCircle else Icons.Outlined.Circle,
                    contentDescription = null,
                    tint = if (task.isCompleted) primary else onVar,
                    modifier = Modifier.size(24.dp)
                )
            }

            Spacer(modifier = Modifier.width(10.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = task.title,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Medium,
                    color = if (task.isCompleted) onVar else onBg,
                    textDecoration = if (task.isCompleted) TextDecoration.LineThrough else TextDecoration.None,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(4.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    val groupColor = if (task.group == TaskGroup.HOC_TAP) primary else UTHOrange
                    Surface(
                        shape = RoundedCornerShape(4.dp),
                        color = groupColor.copy(alpha = 0.14f)
                    ) {
                        Text(
                            text = task.group.displayName,
                            color = groupColor,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Medium,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }
                    Text(
                        text = task.time.take(5),
                        color = onVar,
                        fontSize = 12.sp
                    )
                }
            }

            Icon(
                Icons.Filled.ChevronRight,
                contentDescription = null,
                tint = onVar,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}
