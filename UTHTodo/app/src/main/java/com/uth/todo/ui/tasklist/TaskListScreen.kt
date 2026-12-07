package com.uth.todo.ui.tasklist

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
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
import com.uth.todo.data.model.TaskPriority
import com.uth.todo.ui.theme.*
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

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

    val primary = MaterialTheme.colorScheme.primary
    val bg = MaterialTheme.colorScheme.background
    val surface = MaterialTheme.colorScheme.surface
    val onBg = MaterialTheme.colorScheme.onBackground
    val onVar = MaterialTheme.colorScheme.onSurfaceVariant

    val displayedPending = if (searchQuery.isBlank()) pendingTasks
    else pendingTasks.filter { it.title.contains(searchQuery, ignoreCase = true) }

    val displayedCompleted = if (searchQuery.isBlank()) completedTasks
    else completedTasks.filter { it.title.contains(searchQuery, ignoreCase = true) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(bg)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(surface)
                .padding(horizontal = 20.dp, vertical = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Danh sách", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = onBg)
            Text("$pendingCount việc chưa xong", fontSize = 13.sp, color = onVar)
        }

        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            placeholder = { Text("Tìm công việc", color = onVar) },
            leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null, tint = onVar) },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 8.dp),
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedBorderColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.4f),
                focusedBorderColor = primary,
                unfocusedContainerColor = surface,
                focusedContainerColor = surface
            ),
            singleLine = true
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            FilterChipItem("Tất cả", filter == TaskFilter.ALL) { viewModel.setFilter(TaskFilter.ALL) }
            FilterChipItem("Học tập", filter == TaskFilter.HOC_TAP) { viewModel.setFilter(TaskFilter.HOC_TAP) }
            FilterChipItem("Cuộc sống", filter == TaskFilter.CUOC_SONG) { viewModel.setFilter(TaskFilter.CUOC_SONG) }
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 100.dp)
        ) {
            if (displayedPending.isNotEmpty()) {
                item {
                    Text(
                        text = "CẦN LÀM",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = onVar,
                        letterSpacing = 1.sp,
                        modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp)
                    )
                }
                items(displayedPending, key = { it.id }) { task ->
                    TaskListItem(task = task, onClick = { onTaskClick(task.id) }, onToggle = { viewModel.toggleTaskCompletion(task) })
                }
            }

            if (displayedCompleted.isNotEmpty()) {
                item {
                    Text(
                        text = "ĐÃ XONG",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = onVar,
                        letterSpacing = 1.sp,
                        modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp)
                    )
                }
                items(displayedCompleted, key = { it.id }) { task ->
                    TaskListItem(task = task, onClick = { onTaskClick(task.id) }, onToggle = { viewModel.toggleTaskCompletion(task) })
                }
            }

            if (displayedPending.isEmpty() && displayedCompleted.isEmpty()) {
                item {
                    Box(modifier = Modifier.fillMaxWidth().padding(60.dp), contentAlignment = Alignment.Center) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Icon(Icons.Outlined.TaskAlt, contentDescription = null, tint = onVar, modifier = Modifier.size(48.dp))
                            Spacer(modifier = Modifier.height(8.dp))
                            Text("Không tìm thấy công việc", color = onVar, fontSize = 14.sp)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun FilterChipItem(label: String, isSelected: Boolean, onClick: () -> Unit) {
    val surface = MaterialTheme.colorScheme.surface
    val onBg = MaterialTheme.colorScheme.onBackground
    val primary = MaterialTheme.colorScheme.primary
    Surface(
        shape = RoundedCornerShape(20.dp),
        color = if (isSelected) primary else surface,
        shadowElevation = if (isSelected) 0.dp else 1.dp,
        modifier = Modifier.clickable { onClick() }
    ) {
        Text(
            text = label,
            color = if (isSelected) UTHWhite else onBg,
            fontSize = 13.sp,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
        )
    }
}

@Composable
private fun TaskListItem(task: Task, onClick: () -> Unit, onToggle: () -> Unit) {
    val primary = MaterialTheme.colorScheme.primary
    val surface = MaterialTheme.colorScheme.surface
    val onBg = MaterialTheme.colorScheme.onBackground
    val onVar = MaterialTheme.colorScheme.onSurfaceVariant

    Surface(
        color = surface,
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp),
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

            Spacer(modifier = Modifier.width(12.dp))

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
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    val groupColor = if (task.group == TaskGroup.HOC_TAP) primary else UTHOrange
                    Surface(shape = RoundedCornerShape(4.dp), color = groupColor.copy(alpha = 0.14f)) {
                        Text(
                            text = task.group.displayName,
                            color = groupColor,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Medium,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }
                    val formattedDate = try {
                        val date = LocalDate.parse(task.date)
                        if (date == LocalDate.now()) "Hôm nay"
                        else date.format(DateTimeFormatter.ofPattern("dd/MM", Locale("vi")))
                    } catch (e: Exception) { task.date }

                    Text(text = "$formattedDate, ${task.time.take(5)}", color = onVar, fontSize = 12.sp)
                }
            }

            if (task.priority == TaskPriority.CAO) {
                Icon(Icons.Filled.PushPin, contentDescription = null, tint = UTHOrange, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(4.dp))
            }
        }
    }
    HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.25f), thickness = 0.5.dp)
}
