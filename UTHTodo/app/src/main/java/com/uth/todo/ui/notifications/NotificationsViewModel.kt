package com.uth.todo.ui.notifications

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

enum class NotificationType {
    UPCOMING, OVERDUE, DONE, REMINDER
}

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
        // Theo yêu cầu Thực hành 1 (MVVM): sau 10 giây, cho danh sách về rỗng -> hiển thị emptyView
        viewModelScope.launch {
            delay(10_000)
            _notifications.value = emptyList()
        }
    }

    fun markAllAsRead() {
        _notifications.value = _notifications.value.map { it.copy(isUnread = false) }
    }

    fun reloadSamples() {
        _notifications.value = sampleNotifications()
    }

    private fun sampleNotifications(): List<NotificationItem> = listOf(
        NotificationItem(
            id = 1,
            title = "Sắp đến hạn",
            message = "Ôn chương 3 – Cấu trúc dữ liệu lúc 14:00.",
            timeLabel = "13:45",
            isUnread = true,
            type = NotificationType.UPCOMING
        ),
        NotificationItem(
            id = 2,
            title = "Đã quá hạn",
            message = "Bài đọc tham khảo môn Mạng máy tính chưa xong.",
            timeLabel = "10:10",
            isUnread = true,
            type = NotificationType.OVERDUE
        ),
        NotificationItem(
            id = 3,
            title = "Làm tốt lắm",
            message = "Bạn đã xong 2 việc trong sáng nay.",
            timeLabel = "11:30",
            isUnread = false,
            type = NotificationType.DONE
        ),
        NotificationItem(
            id = 4,
            title = "Nhắc việc",
            message = "Họp nhóm đồ án trong tuần này.",
            timeLabel = "Hôm qua",
            isUnread = false,
            type = NotificationType.REMINDER
        )
    )
}
