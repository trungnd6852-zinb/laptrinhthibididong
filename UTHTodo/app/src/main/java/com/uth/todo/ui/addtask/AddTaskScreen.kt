package com.uth.todo.ui.addtask

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.uth.todo.data.model.TaskGroup
import com.uth.todo.data.model.TaskPriority
import com.uth.todo.ui.theme.*
import java.time.LocalDate
import java.time.LocalTime
import java.time.format.DateTimeFormatter
import java.util.Locale

@Composable
fun AddTaskScreen(
    viewModel: AddTaskViewModel,
    onCancel: () -> Unit,
    onSaved: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()
    val context = LocalContext.current

    val primary = MaterialTheme.colorScheme.primary
    val bg = MaterialTheme.colorScheme.background
    val surface = MaterialTheme.colorScheme.surface
    val onBg = MaterialTheme.colorScheme.onBackground
    val onVar = MaterialTheme.colorScheme.onSurfaceVariant

    LaunchedEffect(uiState.isSaved) {
        if (uiState.isSaved) onSaved()
    }

    Column(modifier = Modifier.fillMaxSize().background(bg)) {
        Row(
            modifier = Modifier.fillMaxWidth().background(surface).padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextButton(onClick = onCancel) { Text("Hủy", color = primary, fontSize = 16.sp) }
            Text("Việc mới", fontSize = 17.sp, fontWeight = FontWeight.SemiBold, color = onBg)
            TextButton(onClick = { viewModel.saveTask() }, enabled = uiState.title.isNotBlank() && !uiState.isSaving) {
                Text("Lưu", color = if (uiState.title.isNotBlank()) primary else onVar, fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
            }
        }

        HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.25f), thickness = 0.5.dp)

        Column(
            modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            Column {
                Text("Tên công việc", fontSize = 13.sp, color = onVar)
                Spacer(modifier = Modifier.height(6.dp))
                OutlinedTextField(
                    value = uiState.title,
                    onValueChange = { viewModel.updateTitle(it) },
                    placeholder = { Text("Ôn chương 4 – Giải thuật", color = onVar) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        unfocusedBorderColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.4f),
                        focusedBorderColor = primary,
                        unfocusedContainerColor = surface,
                        focusedContainerColor = surface
                    ),
                    singleLine = true
                )
            }

            Column {
                Text("Ghi chú", fontSize = 13.sp, color = onVar)
                Spacer(modifier = Modifier.height(6.dp))
                OutlinedTextField(
                    value = uiState.note,
                    onValueChange = { viewModel.updateNote(it) },
                    placeholder = { Text("Thêm ghi chú (không bắt buộc)", color = onVar) },
                    modifier = Modifier.fillMaxWidth().height(80.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        unfocusedBorderColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.4f),
                        focusedBorderColor = primary,
                        unfocusedContainerColor = surface,
                        focusedContainerColor = surface
                    )
                )
            }

            Column {
                Text("Nhóm", fontSize = 13.sp, color = onVar)
                Spacer(modifier = Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    GroupChip("Học tập", uiState.group == TaskGroup.HOC_TAP, primary) { viewModel.updateGroup(TaskGroup.HOC_TAP) }
                    GroupChip("Cuộc sống", uiState.group == TaskGroup.CUOC_SONG, UTHGreen) { viewModel.updateGroup(TaskGroup.CUOC_SONG) }
                }
            }

            val today = LocalDate.now()
            val tomorrow = today.plusDays(1)
            val thisWeek = today.plusDays(3)
            val dateFormatter = DateTimeFormatter.ofPattern("EEEE, dd/MM", Locale("vi"))
            Column {
                Text("Ngày", fontSize = 13.sp, color = onVar)
                Spacer(modifier = Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    PriorityChip("Hôm nay", uiState.date == today) { viewModel.updateDate(today) }
                    PriorityChip("Ngày mai", uiState.date == tomorrow) { viewModel.updateDate(tomorrow) }
                    PriorityChip("Tuần này", uiState.date != today && uiState.date != tomorrow) { viewModel.updateDate(thisWeek) }
                }
                Spacer(modifier = Modifier.height(8.dp))
                SettingRow(
                    icon = Icons.Filled.CalendarToday,
                    label = "Chọn ngày cụ thể",
                    value = uiState.date.format(dateFormatter),
                    onClick = {
                        DatePickerDialog(
                            context,
                            { _, y, m, d -> viewModel.updateDate(LocalDate.of(y, m + 1, d)) },
                            uiState.date.year, uiState.date.monthValue - 1, uiState.date.dayOfMonth
                        ).show()
                    }
                )
            }

            SettingRow(
                icon = Icons.Filled.AccessTime,
                label = "Giờ",
                value = uiState.time.format(DateTimeFormatter.ofPattern("HH:mm")),
                onClick = {
                    TimePickerDialog(
                        context,
                        { _, h, min -> viewModel.updateTime(LocalTime.of(h, min)) },
                        uiState.time.hour, uiState.time.minute, true
                    ).show()
                }
            )

            Surface(shape = RoundedCornerShape(12.dp), color = surface, shadowElevation = 1.dp, modifier = Modifier.fillMaxWidth()) {
                Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Filled.NotificationsActive, null, tint = primary, modifier = Modifier.size(20.dp))
                    Spacer(modifier = Modifier.width(12.dp))
                    Text("Nhắc tôi", modifier = Modifier.weight(1f), fontSize = 15.sp, color = onBg)
                    Text("Trước 15 phút", fontSize = 12.sp, color = onVar, modifier = Modifier.padding(end = 8.dp))
                    Switch(checked = uiState.isReminderOn, onCheckedChange = { viewModel.updateReminder(it) }, colors = SwitchDefaults.colors(checkedTrackColor = primary))
                }
            }

            Column {
                Text("Mức ưu tiên", fontSize = 13.sp, color = onVar)
                Spacer(modifier = Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    PriorityChip("Thấp", uiState.priority == TaskPriority.THAP) { viewModel.updatePriority(TaskPriority.THAP) }
                    PriorityChip("Vừa", uiState.priority == TaskPriority.VUA) { viewModel.updatePriority(TaskPriority.VUA) }
                    PriorityChip("Cao", uiState.priority == TaskPriority.CAO) { viewModel.updatePriority(TaskPriority.CAO) }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = { viewModel.saveTask() },
                enabled = uiState.title.isNotBlank() && !uiState.isSaving,
                modifier = Modifier.fillMaxWidth().height(52.dp),
                shape = RoundedCornerShape(26.dp),
                colors = ButtonDefaults.buttonColors(containerColor = primary)
            ) {
                if (uiState.isSaving) {
                    CircularProgressIndicator(modifier = Modifier.size(20.dp), color = UTHWhite, strokeWidth = 2.dp)
                } else {
                    Text("Lưu công việc", fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
                }
            }
            Spacer(modifier = Modifier.height(40.dp))
        }
    }
}

@Composable
private fun GroupChip(label: String, isSelected: Boolean, selectedColor: Color, onClick: () -> Unit) {
    Surface(
        shape = RoundedCornerShape(20.dp),
        color = if (isSelected) selectedColor else MaterialTheme.colorScheme.surface,
        shadowElevation = if (isSelected) 0.dp else 1.dp,
        modifier = Modifier.clickable { onClick() }
    ) {
        Text(
            text = label,
            color = if (isSelected) UTHWhite else MaterialTheme.colorScheme.onBackground,
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp)
        )
    }
}

@Composable
private fun PriorityChip(label: String, isSelected: Boolean, onClick: () -> Unit) {
    val primary = MaterialTheme.colorScheme.primary
    Surface(
        shape = RoundedCornerShape(20.dp),
        color = if (isSelected) primary else MaterialTheme.colorScheme.surface,
        shadowElevation = if (isSelected) 0.dp else 1.dp,
        modifier = Modifier.clickable { onClick() }
    ) {
        Text(
            text = label,
            color = if (isSelected) UTHWhite else MaterialTheme.colorScheme.onBackground,
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp)
        )
    }
}

@Composable
private fun SettingRow(icon: androidx.compose.ui.graphics.vector.ImageVector, label: String, value: String, onClick: () -> Unit) {
    val primary = MaterialTheme.colorScheme.primary
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.surface,
        shadowElevation = 1.dp,
        modifier = Modifier.fillMaxWidth().clickable { onClick() }
    ) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, null, tint = primary, modifier = Modifier.size(20.dp))
            Spacer(modifier = Modifier.width(12.dp))
            Text(label, modifier = Modifier.weight(1f), fontSize = 15.sp, color = MaterialTheme.colorScheme.onBackground)
            Text(value, fontSize = 14.sp, color = primary, fontWeight = FontWeight.Medium)
        }
    }
}
