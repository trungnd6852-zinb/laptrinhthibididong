package com.uth.todo.ui.tasklist

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.PushPin
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.Circle
import androidx.compose.material.icons.outlined.TaskAlt
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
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
fun TaskListScreen(
    viewModel: TaskListViewModel,
    onTaskClick: (Long) -> Unit
) {
    val filter by viewModel.filter.collectAsState()
    val pendingTasks by viewModel.pendingTasks.collectAsState()
    val completedTasks by viewModel.completedTasks.collectAsState()
    val pendingCount by viewModel.pendingCount.collectAsState()
    var searchQuery by remember { mutableStateOf("") }

    val displayedPending = if (searchQuery.isBlank()) pendingTasks
    else pendingTasks.filter { it.title.contains(searchQuery, ignoreCase = true) }

    val displayedCompleted = if (searchQuery.isBlank()) completedTasks
    else completedTasks.filter { it.title.contains(searchQuery, ignoreCase = true) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(UTHBackground)
    ) {
        // Title bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(UTHWhite)
                .padding(horizontal = 20.dp, vertical = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Danh sách",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = UTHBlack
            )
            Text(
                text = "$pendingCount việc chưa xong",
                fontSize = 13.sp,
                color = UTHGray
            )
        }

        // Search bar
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            placeholder = { Text("Tìm công việc", color = UTHGrayMedium) },
            leadingIcon = {
                Icon(Icons.Filled.Search, contentDescription = null, tint = UTHGray)
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 8.dp),
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedBorderColor = UTHGrayLight,
                focusedBorderColor = UTHBlue,
                unfocusedContainerColor = UTHWhite,
                focusedContainerColor = UTHWhite
            ),
            singleLine = true
        )

        // Filter chips
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            FilterChipItem("Tất cả", filter == TaskFilter.ALL) {
                viewModel.setFilter(TaskFilter.ALL)
            }
            FilterChipItem("Học tập", filter == TaskFilter.HOC_TAP) {
                viewModel.setFilter(TaskFilter.HOC_TAP)
            }
            FilterChipItem("Cuộc sống", filter == TaskFilter.CUOC_SONG) {
                viewModel.setFilter(TaskFilter.CUOC_SONG)
            }
        }

        // Task list
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 100.dp)
        ) {
            // Pending section
            if (displayedPending.isNotEmpty()) {
                item {
                    Text(
                        text = "CẦN LÀM",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = UTHGray,
                        letterSpacing = 1.sp,
                        modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp)
                    )
                }
                items(displayedPending, key = { it.id }) { task ->
                    TaskListItem(
                        task = task,
                        onClick = { onTaskClick(task.id) },
                        onToggle = { viewModel.toggleTaskCompletion(task) }
                    )
                }
            }

            // Completed section
            if (displayedCompleted.isNotEmpty()) {
                item {
                    Text(
                        text = "ĐÃ XONG",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = UTHGray,
                        letterSpacing = 1.sp,
                        modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp)
                    )
                }
                items(displayedCompleted, key = { it.id }) { task ->
                    TaskListItem(
                        task = task,
                        onClick = { onTaskClick(task.id) },
                        onToggle = { viewModel.toggleTaskCompletion(task) }
                    )
                }
            }

            if (displayedPending.isEmpty() && displayedCompleted.isEmpty()) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(60.dp),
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
                            Text("Không tìm thấy công việc", color = UTHGray, fontSize = 14.sp)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun FilterChipItem(
    label: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(20.dp),
        color = if (isSelected) UTHBlack else UTHWhite,
        shadowElevation = if (isSelected) 0.dp else 1.dp,
        modifier = Modifier.clickable { onClick() }
    ) {
        Text(
            text = label,
            color = if (isSelected) UTHWhite else UTHBlack,
            fontSize = 13.sp,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
        )
    }
}

@Composable
private fun TaskListItem(
    task: Task,
    onClick: () -> Unit,
    onToggle: () -> Unit
) {
    Surface(
        color = UTHWhite,
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
    ) {
        Row(
            modifier = Modifier
                .padding(horizontal = 20.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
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

            Spacer(modifier = Modifier.width(12.dp))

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

                    // Show date in Vietnamese format
                    val formattedDate = try {
                        val date = LocalDate.parse(task.date)
                        if (date == LocalDate.now()) "Hôm nay"
                        else date.format(DateTimeFormatter.ofPattern("dd/MM", Locale("vi")))
                    } catch (e: Exception) { task.date }

                    Text(
                        text = "$formattedDate, ${task.time.take(5)}",
                        color = UTHGray,
                        fontSize = 12.sp
                    )
                }
            }

            // Pin icon for tasks with high priority
            if (task.priority == com.uth.todo.data.model.TaskPriority.CAO) {
                Icon(
                    Icons.Filled.PushPin,
                    contentDescription = null,
                    tint = UTHOrange,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
            }
        }
    }
    HorizontalDivider(color = UTHGrayLight, thickness = 0.5.dp)
}
