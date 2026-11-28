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

@OptIn(ExperimentalMaterial3Api::class)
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

    // Extract initials from name
    val initials = userName.split(" ").take(2).map { it.firstOrNull()?.uppercaseChar() ?: ' ' }.joinToString("")

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(UTHBackground),
        contentPadding = PaddingValues(bottom = 100.dp)
    ) {
        // Header (theo thiết kế Hình 5: nền trắng, card tiến độ xanh, 2 card danh mục trắng)
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 16.dp)
            ) {
                // Top row: avatar, date + greeting, notification bell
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
                                .background(UTHBlueLight, CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = initials,
                                color = UTHBlue,
                                fontWeight = FontWeight.SemiBold,
                                fontSize = 14.sp
                            )
                        }
                        Column {
                            Text(
                                text = "$dayOfWeek, $dateStr",
                                color = UTHGray,
                                fontSize = 12.sp
                            )
                            Text(
                                text = "Chào UTH!",
                                color = UTHBlack,
                                fontSize = 22.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    IconButton(onClick = onNotificationClick) {
                        Icon(
                            imageVector = Icons.Outlined.Notifications,
                            contentDescription = "Thông báo",
                            tint = UTHBlack
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Progress card
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = UTHBlue,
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
                        icon = Icons.Filled.MenuBook,
                        iconTint = UTHBlue,
                        iconBg = UTHBlueLight,
                        title = "Học tập",
                        count = "$hocTapCount việc còn lại",
                        modifier = Modifier
                            .weight(1f)
                            .clickable { onSeeAllClick() }
                    )
                    CategoryCard(
                        icon = Icons.Filled.Home,
                        iconTint = UTHOrange,
                        iconBg = UTHOrange.copy(alpha = 0.12f),
                        title = "Cuộc sống",
                        count = "$cuocSongCount việc còn lại",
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
                    .padding(horizontal = 20.dp, vertical = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Việc hôm nay",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = UTHBlack
                )
                TextButton(onClick = onSeeAllClick) {
                    Text("Xem tất cả", color = UTHBlue, fontSize = 14.sp)
                }
            }
        }

        // Task items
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
                            tint = UTHGrayMedium,
                            modifier = Modifier.size(48.dp)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Chưa có việc gì hôm nay",
                            color = UTHGray,
                            fontSize = 14.sp
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Nhấn + để thêm công việc mới",
                            color = UTHGrayMedium,
                            fontSize = 12.sp
                        )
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
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = UTHWhite,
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
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = iconTint,
                    modifier = Modifier.size(18.dp)
                )
            }
            Column {
                Text(
                    text = title,
                    color = UTHBlack,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 15.sp
                )
                Text(
                    text = count,
                    color = UTHGray,
                    fontSize = 12.sp
                )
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
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = UTHCardBg,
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
            // Checkbox
            IconButton(
                onClick = onToggle,
                modifier = Modifier.size(28.dp)
            ) {
                Icon(
                    imageVector = if (task.isCompleted) Icons.Filled.CheckCircle else Icons.Outlined.Circle,
                    contentDescription = null,
                    tint = if (task.isCompleted) UTHGreen else UTHGrayMedium,
                    modifier = Modifier.size(24.dp)
                )
            }

            Spacer(modifier = Modifier.width(10.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = task.title,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Medium,
                    color = if (task.isCompleted) UTHGray else UTHBlack,
                    textDecoration = if (task.isCompleted) TextDecoration.LineThrough else TextDecoration.None,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(4.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    // Group tag
                    val groupColor = if (task.group == TaskGroup.HOC_TAP) UTHBlue else UTHGreen
                    Surface(
                        shape = RoundedCornerShape(4.dp),
                        color = groupColor.copy(alpha = 0.1f)
                    ) {
                        Text(
                            text = task.group.displayName,
                            color = groupColor,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Medium,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }
                    // Time
                    Text(
                        text = task.time.take(5), // HH:mm
                        color = UTHGray,
                        fontSize = 12.sp
                    )
                }
            }

            Icon(
                Icons.Filled.ChevronRight,
                contentDescription = null,
                tint = UTHGrayMedium,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}
