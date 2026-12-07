package com.uth.todo.ui.notifications

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

enum class NotificationType { UPCOMING, OVERDUE, DONE, REMINDER }

data class NotificationItem(
    val id: Long,
    val title: String,
    val message: String,
    val timeLabel: String,
    val isUnread: Boolean,
    val type: NotificationType
)

class NotificationsViewModel : ViewModel() {
    private val _notifications = MutableStateFlow(sampleNotifications())
    val notifications: StateFlow<List<NotificationItem>> = _notifications

    init {
        viewModelScope.launch {
            delay(10_000)
            _notifications.value = emptyList()
        }
    }

    fun markAllAsRead() {
        _notifications.value = _notifications.value.map { it.copy(isUnread = false) }
    }

    private fun sampleNotifications(): List<NotificationItem> = listOf(
        NotificationItem(1, "Sắp đến hạn", "Ôn chương 3 – Cấu trúc dữ liệu lúc 14:00.", "13:45", true, NotificationType.UPCOMING),
        NotificationItem(2, "Đã quá hạn", "Bài đọc tham khảo môn Mạng máy tính chưa xong.", "10:10", true, NotificationType.OVERDUE),
        NotificationItem(3, "Làm tốt lắm", "Bạn đã xong 2 việc trong sáng nay.", "11:30", false, NotificationType.DONE),
        NotificationItem(4, "Nhắc việc", "Họp nhóm đồ án trong tuần này.", "Hôm qua", false, NotificationType.REMINDER)
    )
}
