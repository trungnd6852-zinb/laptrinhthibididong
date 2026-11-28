package com.uth.todo.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.time.LocalDate
import java.time.LocalTime

enum class TaskGroup(val displayName: String) {
    HOC_TAP("Học tập"),
    CUOC_SONG("Cuộc sống")
}

enum class TaskPriority(val displayName: String) {
    THAP("Thấp"),
    VUA("Vừa"),
    CAO("Cao")
}

@Entity(tableName = "tasks")
data class Task(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val title: String,
    val note: String = "",
    val group: TaskGroup = TaskGroup.HOC_TAP,
    val date: String = LocalDate.now().toString(),       // ISO format
    val time: String = LocalTime.now().toString(),       // ISO format
    val isReminderOn: Boolean = false,
    val reminderMinutesBefore: Int = 15,
    val priority: TaskPriority = TaskPriority.VUA,
    val isCompleted: Boolean = false,
    val repeatType: String = "Không",  // Không / Hàng ngày / Hàng tuần
    val createdAt: Long = System.currentTimeMillis()
)
