package com.uth.todo.ui.settings

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.uth.todo.data.local.ThemeMode
import com.uth.todo.ui.theme.*

@Composable
fun SettingsScreen(
    userName: String,
    themeMode: ThemeMode,
    accentIndex: Int,
    fontScale: Float,
    reminderEnabled: Boolean,
    soundEnabled: Boolean,
    dailySummaryEnabled: Boolean,
    language: String,
    onThemeModeChange: (ThemeMode) -> Unit,
    onAccentIndexChange: (Int) -> Unit,
    onFontScaleChange: (Float) -> Unit,
    onReminderChange: (Boolean) -> Unit,
    onSoundChange: (Boolean) -> Unit,
    onDailySummaryChange: (Boolean) -> Unit,
    onLanguageChange: (String) -> Unit,
    onProfileClick: () -> Unit
) {
    var showLanguageDialog by remember { mutableStateOf(false) }

    val initials = userName.trim().split(" ")
        .filter { it.isNotBlank() }
        .take(2)
        .mapNotNull { it.firstOrNull()?.uppercaseChar() }
        .joinToString("")
        .ifEmpty { "MA" }

    val primary = MaterialTheme.colorScheme.primary
    val bg = MaterialTheme.colorScheme.background
    val surface = MaterialTheme.colorScheme.surface
    val onBg = MaterialTheme.colorScheme.onBackground
    val onSurfaceVar = MaterialTheme.colorScheme.onSurfaceVariant
    val outline = MaterialTheme.colorScheme.outline

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(bg)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 16.dp)
    ) {
        // Header: Cài đặt + Avatar MA
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Cài đặt",
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                color = onBg
            )
            Box(
                modifier = Modifier
                    .size(38.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primaryContainer)
                    .clickable { onProfileClick() },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = initials,
                    color = primary,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Section GIAO DIỆN
        SectionLabel("GIAO DIỆN", onSurfaceVar)
        Spacer(modifier = Modifier.height(8.dp))

        Surface(
            shape = RoundedCornerShape(16.dp),
            color = surface,
            shadowElevation = 1.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                // 3 ô Sáng / Tối / Tự động
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    ThemePreviewOption(
                        label = "Sáng",
                        mode = ThemeMode.LIGHT,
                        selected = themeMode == ThemeMode.LIGHT,
                        primaryColor = primary,
                        onBg = onBg,
                        onSurfaceVar = onSurfaceVar,
                        modifier = Modifier.weight(1f),
                        onClick = { onThemeModeChange(ThemeMode.LIGHT) }
                    )
                    ThemePreviewOption(
                        label = "Tối",
                        mode = ThemeMode.DARK,
                        selected = themeMode == ThemeMode.DARK,
                        primaryColor = primary,
                        onBg = onBg,
                        onSurfaceVar = onSurfaceVar,
                        modifier = Modifier.weight(1f),
                        onClick = { onThemeModeChange(ThemeMode.DARK) }
                    )
                    ThemePreviewOption(
                        label = "Tự động",
                        mode = ThemeMode.SYSTEM,
                        selected = themeMode == ThemeMode.SYSTEM,
                        primaryColor = primary,
                        onBg = onBg,
                        onSurfaceVar = onSurfaceVar,
                        modifier = Modifier.weight(1f),
                        onClick = { onThemeModeChange(ThemeMode.SYSTEM) }
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))
                HorizontalDivider(color = outline.copy(alpha = 0.3f))
                Spacer(modifier = Modifier.height(14.dp))

                // Màu chủ đạo
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Màu chủ đạo",
                        fontSize = 15.sp,
                        color = onBg,
                        fontWeight = FontWeight.Medium
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        AccentColors.forEachIndexed { idx, color ->
                            val isSelected = idx == accentIndex
                            Box(
                                modifier = Modifier
                                    .size(32.dp)
                                    .clip(CircleShape)
                                    .then(
                                        if (isSelected) Modifier.border(2.dp, color, CircleShape)
                                        else Modifier
                                    )
                                    .padding(3.dp)
                                    .clip(CircleShape)
                                    .background(color)
                                    .clickable { onAccentIndexChange(idx) }
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))
                HorizontalDivider(color = outline.copy(alpha = 0.3f))
                Spacer(modifier = Modifier.height(12.dp))

                // Cỡ chữ
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Cỡ chữ",
                        fontSize = 15.sp,
                        color = onBg,
                        fontWeight = FontWeight.Medium,
                        modifier = Modifier.weight(1f)
                    )
                    Text(
                        text = "A",
                        fontSize = 12.sp,
                        color = onSurfaceVar
                    )
                    Slider(
                        value = fontScale,
                        onValueChange = onFontScaleChange,
                        valueRange = 0.9f..1.15f,
                        steps = 1,
                        colors = SliderDefaults.colors(
                            thumbColor = primary,
                            activeTrackColor = primary,
                            inactiveTrackColor = outline.copy(alpha = 0.4f)
                        ),
                        modifier = Modifier
                            .width(120.dp)
                            .padding(horizontal = 6.dp)
                    )
                    Text(
                        text = "A",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Medium,
                        color = onSurfaceVar
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(22.dp))

        // Section THÔNG BÁO
        SectionLabel("THÔNG BÁO", onSurfaceVar)
        Spacer(modifier = Modifier.height(8.dp))

        Surface(
            shape = RoundedCornerShape(16.dp),
            color = surface,
            shadowElevation = 1.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column {
                NotificationSwitchRow(
                    title = "Nhắc việc",
                    subtitle = "Báo trước hạn chót 15 phút",
                    checked = reminderEnabled,
                    onCheckedChange = onReminderChange,
                    onBg = onBg,
                    onSurfaceVar = onSurfaceVar
                )
                HorizontalDivider(
                    color = outline.copy(alpha = 0.3f),
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
                NotificationSwitchRow(
                    title = "Âm thanh",
                    subtitle = "Phát âm khi có thông báo",
                    checked = soundEnabled,
                    onCheckedChange = onSoundChange,
                    onBg = onBg,
                    onSurfaceVar = onSurfaceVar
                )
                HorizontalDivider(
                    color = outline.copy(alpha = 0.3f),
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
                NotificationSwitchRow(
                    title = "Tổng kết cuối ngày",
                    subtitle = "Gửi lúc 21:00 mỗi tối",
                    checked = dailySummaryEnabled,
                    onCheckedChange = onDailySummaryChange,
                    onBg = onBg,
                    onSurfaceVar = onSurfaceVar
                )
            }
        }

        Spacer(modifier = Modifier.height(22.dp))

        // Section CHUNG
        SectionLabel("CHUNG", onSurfaceVar)
        Spacer(modifier = Modifier.height(8.dp))

        Surface(
            shape = RoundedCornerShape(16.dp),
            color = surface,
            shadowElevation = 1.dp,
            modifier = Modifier
                .fillMaxWidth()
                .clickable { showLanguageDialog = true }
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Ngôn ngữ",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Medium,
                    color = onBg,
                    modifier = Modifier.weight(1f)
                )
                Text(
                    text = language,
                    fontSize = 14.sp,
                    color = onSurfaceVar
                )
                Spacer(modifier = Modifier.width(4.dp))
                Icon(
                    imageVector = Icons.Filled.ChevronRight,
                    contentDescription = null,
                    tint = onSurfaceVar,
                    modifier = Modifier.size(18.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(80.dp))
    }

    if (showLanguageDialog) {
        AlertDialog(
            onDismissRequest = { showLanguageDialog = false },
            title = { Text("Chọn ngôn ngữ", fontWeight = FontWeight.Bold) },
            text = {
                Column {
                    listOf("Tiếng Việt", "English").forEach { lang ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    onLanguageChange(lang)
                                    showLanguageDialog = false
                                }
                                .padding(vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            RadioButton(
                                selected = language == lang,
                                onClick = {
                                    onLanguageChange(lang)
                                    showLanguageDialog = false
                                }
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(lang, fontSize = 15.sp)
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { showLanguageDialog = false }) {
                    Text("Đóng")
                }
            }
        )
    }
}

@Composable
private fun SectionLabel(text: String, color: Color) {
    Text(
        text = text,
        fontSize = 12.sp,
        fontWeight = FontWeight.SemiBold,
        color = color,
        letterSpacing = 0.8.sp
    )
}

@Composable
private fun ThemePreviewOption(
    label: String,
    mode: ThemeMode,
    selected: Boolean,
    primaryColor: Color,
    onBg: Color,
    onSurfaceVar: Color,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier.clickable { onClick() }
    ) {
        Surface(
            shape = RoundedCornerShape(12.dp),
            border = BorderStroke(
                width = if (selected) 2.dp else 1.dp,
                color = if (selected) primaryColor else MaterialTheme.colorScheme.outline.copy(alpha = 0.4f)
            ),
            color = Color.Transparent,
            modifier = Modifier
                .fillMaxWidth()
                .height(66.dp)
        ) {
            when (mode) {
                ThemeMode.LIGHT -> MiniThemeMockup(bgColor = Color(0xFFF6F7FA), barColor = Color(0xFFE2E5EC), cardColor = Color.White)
                ThemeMode.DARK -> MiniThemeMockup(bgColor = Color(0xFF111318), barColor = Color(0xFF2B2E3B), cardColor = Color(0xFF1C1F28))
                ThemeMode.SYSTEM -> Row(modifier = Modifier.fillMaxSize()) {
                    Box(modifier = Modifier.weight(1f).fillMaxHeight()) {
                        MiniThemeMockup(bgColor = Color(0xFFF6F7FA), barColor = Color(0xFFE2E5EC), cardColor = Color.White)
                    }
                    Box(modifier = Modifier.weight(1f).fillMaxHeight()) {
                        MiniThemeMockup(bgColor = Color(0xFF111318), barColor = Color(0xFF2B2E3B), cardColor = Color(0xFF1C1F28))
                    }
                }
            }
        }
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = label,
            fontSize = 13.sp,
            fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal,
            color = if (selected) primaryColor else onSurfaceVar
        )
    }
}

@Composable
private fun MiniThemeMockup(
    bgColor: Color,
    barColor: Color,
    cardColor: Color
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(bgColor)
            .padding(8.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Box(
            modifier = Modifier
                .width(34.dp)
                .height(6.dp)
                .background(barColor, RoundedCornerShape(3.dp))
        )
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(16.dp)
                .background(cardColor, RoundedCornerShape(4.dp))
        )
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(16.dp)
                .background(cardColor, RoundedCornerShape(4.dp))
        )
    }
}

@Composable
private fun NotificationSwitchRow(
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    onBg: Color,
    onSurfaceVar: Color
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                fontSize = 15.sp,
                fontWeight = FontWeight.Medium,
                color = onBg
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = subtitle,
                fontSize = 12.sp,
                color = onSurfaceVar
            )
        }
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = SwitchDefaults.colors(
                checkedThumbColor = UTHWhite,
                checkedTrackColor = UTHGreen
            )
        )
    }
}
