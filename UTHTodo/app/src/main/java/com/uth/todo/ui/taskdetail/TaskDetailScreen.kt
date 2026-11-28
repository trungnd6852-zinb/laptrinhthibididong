package com.uth.todo.ui.taskdetail

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.Circle
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.uth.todo.data.model.SubTask
import com.uth.todo.data.model.TaskGroup
import com.uth.todo.data.model.TaskPriority
import com.uth.todo.ui.theme.*
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TaskDetailScreen(
    viewModel: TaskDetailViewModel,
    onBack: () -> Unit,
    onDelete: () -> Unit
) {
    val task by viewModel.task.collectAsState()
    val subTasks by viewModel.subTasks.collectAsState()
    val subTaskCount by viewModel.subTaskCount.collectAsState()
    val completedSubTaskCount by viewModel.completedSubTaskCount.collectAsState()
    var newSubTaskTitle by remember { mutableStateOf("") }

    if (task == null) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator(color = UTHBlue)
        }
        return
    }

    val currentTask = task!!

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
                .padding(horizontal = 8.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = onBack) {
                    Icon(Icons.Filled.ArrowBack, contentDescription = "Quay lại", tint = UTHBlue)
                }
                Text("Danh sách", color = UTHBlue, fontSize = 16.sp)
            }
            TextButton(onClick = { /* Edit mode */ }) {
                Text("Sửa", color = UTHBlue, fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
            }
        }

        HorizontalDivider(color = UTHGrayLight, thickness = 0.5.dp)

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Tags
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    val groupColor = if (currentTask.group == TaskGroup.HOC_TAP) UTHBlue else UTHGreen
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = groupColor.copy(alpha = 0.1f)
                    ) {
                        Text(
                            text = currentTask.group.displayName,
                            color = groupColor,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }

                    val priorityColor = when (currentTask.priority) {
                        TaskPriority.CAO -> UTHRed
                        TaskPriority.VUA -> UTHOrange
                        TaskPriority.THAP -> UTHGreen
                    }
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = priorityColor.copy(alpha = 0.1f)
                    ) {
                        Text(
                            text = "Ưu tiên ${currentTask.priority.displayName.lowercase()}",
                            color = priorityColor,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                }
            }

            // Title
            item {
                Text(
                    text = currentTask.title,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = UTHBlack,
                    lineHeight = 28.sp
                )
            }

            // Details card
            item {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = UTHWhite,
                    shadowElevation = 1.dp,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        DetailRow(
                            icon = Icons.Filled.CalendarToday,
                            label = "Hạn chót",
                            value = try {
                                val date = LocalDate.parse(currentTask.date)
                                val formatted = if (date == LocalDate.now()) "Hôm nay"
                                else date.format(DateTimeFormatter.ofPattern("dd/MM/yyyy", Locale("vi")))
                                "$formatted, ${currentTask.time.take(5)}"
                            } catch (e: Exception) {
                                "${currentTask.date}, ${currentTask.time.take(5)}"
                            }
                        )
                        HorizontalDivider(color = UTHGrayLight, modifier = Modifier.padding(vertical = 10.dp))
                        DetailRow(
                            icon = Icons.Filled.NotificationsActive,
                            label = "Nhắc nhở",
                            value = if (currentTask.isReminderOn) "Trước ${currentTask.reminderMinutesBefore} phút" else "Tắt"
                        )
                        HorizontalDivider(color = UTHGrayLight, modifier = Modifier.padding(vertical = 10.dp))
                        DetailRow(
                            icon = Icons.Filled.Repeat,
                            label = "Lặp lại",
                            value = currentTask.repeatType
                        )
                    }
                }
            }

            // Notes
            if (currentTask.note.isNotBlank()) {
                item {
                    Column {
                        Text("Ghi chú", fontSize = 13.sp, color = UTHGray, fontWeight = FontWeight.Medium)
                        Spacer(modifier = Modifier.height(8.dp))
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = UTHWhite,
                            shadowElevation = 1.dp,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = currentTask.note,
                                fontSize = 14.sp,
                                color = UTHBlack,
                                lineHeight = 20.sp,
                                modifier = Modifier.padding(14.dp)
                            )
                        }
                    }
                }
            }

            // Subtasks section
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        "Việc nhỏ",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = UTHBlack
                    )
                    Text(
                        "$completedSubTaskCount/$subTaskCount",
                        fontSize = 13.sp,
                        color = UTHGray
                    )
                }
            }

            // Subtask items
            items(subTasks, key = { it.id }) { subTask ->
                SubTaskItem(
                    subTask = subTask,
                    onToggle = { viewModel.toggleSubTask(subTask) },
                    onDelete = { viewModel.deleteSubTask(subTask) }
                )
            }

            // Add subtask
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { /* focus the text field */ },
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(Icons.Filled.Add, contentDescription = null, tint = UTHBlue, modifier = Modifier.size(18.dp))
                    OutlinedTextField(
                        value = newSubTaskTitle,
                        onValueChange = { newSubTaskTitle = it },
                        placeholder = { Text("Thêm việc nhỏ", color = UTHGrayMedium, fontSize = 14.sp) },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(8.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            unfocusedBorderColor = UTHGrayLight,
                            focusedBorderColor = UTHBlue,
                            unfocusedContainerColor = UTHWhite,
                            focusedContainerColor = UTHWhite
                        ),
                        singleLine = true
                    )
                    TextButton(
                        onClick = {
                            viewModel.addSubTask(newSubTaskTitle)
                            newSubTaskTitle = ""
                        },
                        enabled = newSubTaskTitle.isNotBlank()
                    ) {
                        Text("Thêm", color = if (newSubTaskTitle.isNotBlank()) UTHBlue else UTHGrayMedium)
                    }
                }
            }

            // Actions
            item {
                Spacer(modifier = Modifier.height(12.dp))

                Button(
                    onClick = { viewModel.toggleTaskCompletion() },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    shape = RoundedCornerShape(25.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (currentTask.isCompleted) UTHGray else UTHBlue
                    )
                ) {
                    Text(
                        text = if (currentTask.isCompleted) "Đánh dấu chưa hoàn thành" else "Đánh dấu hoàn thành",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                TextButton(
                    onClick = {
                        viewModel.deleteTask()
                        onDelete()
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Xóa công việc", color = UTHRed, fontSize = 15.sp)
                }

                Spacer(modifier = Modifier.height(60.dp))
            }
        }
    }
}

@Composable
private fun DetailRow(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    value: String
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, contentDescription = null, tint = UTHGray, modifier = Modifier.size(18.dp))
        Spacer(modifier = Modifier.width(10.dp))
        Text(label, fontSize = 14.sp, color = UTHGray, modifier = Modifier.weight(1f))
        Text(value, fontSize = 14.sp, color = UTHBlack, fontWeight = FontWeight.Medium)
    }
}

@Composable
private fun SubTaskItem(
    subTask: SubTask,
    onToggle: () -> Unit,
    onDelete: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(10.dp),
        color = UTHWhite,
        shadowElevation = 0.5.dp,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = onToggle,
                modifier = Modifier.size(24.dp)
            ) {
                Icon(
                    imageVector = if (subTask.isCompleted) Icons.Filled.CheckCircle else Icons.Outlined.Circle,
                    contentDescription = null,
                    tint = if (subTask.isCompleted) UTHGreen else UTHGrayMedium,
                    modifier = Modifier.size(20.dp)
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = subTask.title,
                fontSize = 14.sp,
                color = if (subTask.isCompleted) UTHGray else UTHBlack,
                textDecoration = if (subTask.isCompleted) TextDecoration.LineThrough else TextDecoration.None,
                modifier = Modifier.weight(1f)
            )
            IconButton(
                onClick = onDelete,
                modifier = Modifier.size(24.dp)
            ) {
                Icon(
                    Icons.Filled.Delete,
                    contentDescription = "Xóa",
                    tint = UTHGrayMedium,
                    modifier = Modifier.size(16.dp)
                )
            }
        }
    }
}
