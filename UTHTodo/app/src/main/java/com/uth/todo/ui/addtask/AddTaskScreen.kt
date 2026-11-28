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
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddTaskScreen(
    viewModel: AddTaskViewModel,
    onCancel: () -> Unit,
    onSaved: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()
    val context = LocalContext.current

    LaunchedEffect(uiState.isSaved) {
        if (uiState.isSaved) onSaved()
    }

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
            TextButton(onClick = onCancel) {
                Text("Hủy", color = UTHBlue, fontSize = 16.sp)
            }
            Text(
                text = "Việc mới",
                fontSize = 17.sp,
                fontWeight = FontWeight.SemiBold,
                color = UTHBlack
            )
            TextButton(
                onClick = { viewModel.saveTask() },
                enabled = uiState.title.isNotBlank() && !uiState.isSaving
            ) {
                Text(
                    "Lưu",
                    color = if (uiState.title.isNotBlank()) UTHBlue else UTHGrayMedium,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }

        HorizontalDivider(color = UTHGrayLight, thickness = 0.5.dp)

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            // Title
            Column {
                Text("Tên công việc", fontSize = 13.sp, color = UTHGray)
                Spacer(modifier = Modifier.height(6.dp))
                OutlinedTextField(
                    value = uiState.title,
                    onValueChange = { viewModel.updateTitle(it) },
                    placeholder = { Text("Ôn chương 4 – Giải thuật", color = UTHGrayMedium) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        unfocusedBorderColor = UTHGrayLight,
                        focusedBorderColor = UTHBlue,
                        unfocusedContainerColor = UTHWhite,
                        focusedContainerColor = UTHWhite
                    ),
                    singleLine = true
                )
            }

            // Note
            Column {
                Text("Ghi chú", fontSize = 13.sp, color = UTHGray)
                Spacer(modifier = Modifier.height(6.dp))
                OutlinedTextField(
                    value = uiState.note,
                    onValueChange = { viewModel.updateNote(it) },
                    placeholder = { Text("Thêm ghi chú (không bắt buộc)", color = UTHGrayMedium) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(80.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        unfocusedBorderColor = UTHGrayLight,
                        focusedBorderColor = UTHBlue,
                        unfocusedContainerColor = UTHWhite,
                        focusedContainerColor = UTHWhite
                    )
                )
            }

            // Group selection
            Column {
                Text("Nhóm", fontSize = 13.sp, color = UTHGray)
                Spacer(modifier = Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    GroupChip(
                        label = "Học tập",
                        isSelected = uiState.group == TaskGroup.HOC_TAP,
                        selectedColor = UTHBlue,
                        onClick = { viewModel.updateGroup(TaskGroup.HOC_TAP) }
                    )
                    GroupChip(
                        label = "Cuộc sống",
                        isSelected = uiState.group == TaskGroup.CUOC_SONG,
                        selectedColor = UTHGreen,
                        onClick = { viewModel.updateGroup(TaskGroup.CUOC_SONG) }
                    )
                }
            }

            // Date (chọn nhanh Hôm nay / Ngày mai / Tuần này + DatePicker)
            val today = LocalDate.now()
            val tomorrow = today.plusDays(1)
            val thisWeek = today.plusDays(3)
            val dateFormatter = DateTimeFormatter.ofPattern("EEEE, dd/MM", Locale("vi"))
            Column {
                Text("Ngày", fontSize = 13.sp, color = UTHGray)
                Spacer(modifier = Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    PriorityChip("Hôm nay", uiState.date == today) {
                        viewModel.updateDate(today)
                    }
                    PriorityChip("Ngày mai", uiState.date == tomorrow) {
                        viewModel.updateDate(tomorrow)
                    }
                    PriorityChip("Tuần này", uiState.date != today && uiState.date != tomorrow) {
                        viewModel.updateDate(thisWeek)
                    }
                }
                Spacer(modifier = Modifier.height(8.dp))
                SettingRow(
                    icon = Icons.Filled.CalendarToday,
                    label = "Chọn ngày cụ thể",
                    value = uiState.date.format(dateFormatter),
                    onClick = {
                        DatePickerDialog(
                            context,
                            { _, year, month, day ->
                                viewModel.updateDate(LocalDate.of(year, month + 1, day))
                            },
                            uiState.date.year,
                            uiState.date.monthValue - 1,
                            uiState.date.dayOfMonth
                        ).show()
                    }
                )
            }

            // Time
            SettingRow(
                icon = Icons.Filled.AccessTime,
                label = "Giờ",
                value = uiState.time.format(DateTimeFormatter.ofPattern("HH:mm")),
                onClick = {
                    TimePickerDialog(
                        context,
                        { _, hour, minute ->
                            viewModel.updateTime(LocalTime.of(hour, minute))
                        },
                        uiState.time.hour,
                        uiState.time.minute,
                        true
                    ).show()
                }
            )

            // Reminder toggle
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = UTHWhite,
                shadowElevation = 1.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Filled.NotificationsActive, contentDescription = null, tint = UTHBlue, modifier = Modifier.size(20.dp))
                    Spacer(modifier = Modifier.width(12.dp))
                    Text("Nhắc tôi", modifier = Modifier.weight(1f), fontSize = 15.sp, color = UTHBlack)
                    Text(
                        "Trước 15 phút",
                        fontSize = 12.sp,
                        color = UTHGray,
                        modifier = Modifier.padding(end = 8.dp)
                    )
                    Switch(
                        checked = uiState.isReminderOn,
                        onCheckedChange = { viewModel.updateReminder(it) },
                        colors = SwitchDefaults.colors(checkedTrackColor = UTHBlue)
                    )
                }
            }

            // Priority
            Column {
                Text("Mức ưu tiên", fontSize = 13.sp, color = UTHGray)
                Spacer(modifier = Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    PriorityChip("Thấp", uiState.priority == TaskPriority.THAP) {
                        viewModel.updatePriority(TaskPriority.THAP)
                    }
                    PriorityChip("Vừa", uiState.priority == TaskPriority.VUA) {
                        viewModel.updatePriority(TaskPriority.VUA)
                    }
                    PriorityChip("Cao", uiState.priority == TaskPriority.CAO) {
                        viewModel.updatePriority(TaskPriority.CAO)
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Save button
            Button(
                onClick = { viewModel.saveTask() },
                enabled = uiState.title.isNotBlank() && !uiState.isSaving,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(26.dp),
                colors = ButtonDefaults.buttonColors(containerColor = UTHBlue)
            ) {
                if (uiState.isSaving) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(20.dp),
                        color = UTHWhite,
                        strokeWidth = 2.dp
                    )
                } else {
                    Text("Lưu công việc", fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
                }
            }

            Spacer(modifier = Modifier.height(40.dp))
        }
    }
}

@Composable
private fun GroupChip(
    label: String,
    isSelected: Boolean,
    selectedColor: androidx.compose.ui.graphics.Color,
    onClick: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(20.dp),
        color = if (isSelected) selectedColor else UTHWhite,
        shadowElevation = if (isSelected) 0.dp else 1.dp,
        modifier = Modifier.clickable { onClick() }
    ) {
        Text(
            text = label,
            color = if (isSelected) UTHWhite else UTHBlack,
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp)
        )
    }
}

@Composable
private fun PriorityChip(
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
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp)
        )
    }
}

@Composable
private fun SettingRow(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    value: String,
    onClick: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = UTHWhite,
        shadowElevation = 1.dp,
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(icon, contentDescription = null, tint = UTHBlue, modifier = Modifier.size(20.dp))
            Spacer(modifier = Modifier.width(12.dp))
            Text(label, modifier = Modifier.weight(1f), fontSize = 15.sp, color = UTHBlack)
            Text(value, fontSize = 14.sp, color = UTHBlue, fontWeight = FontWeight.Medium)
        }
    }
}
