package com.uth.todo.data.local

import com.uth.todo.data.model.SubTask
import com.uth.todo.data.model.Task
import com.uth.todo.data.model.TaskGroup
import com.uth.todo.data.model.TaskPriority
import com.uth.todo.data.repository.TaskRepository
import kotlinx.coroutines.flow.first
import java.time.LocalDate

object SampleDataSeeder {

    suspend fun seedIfEmpty(repository: TaskRepository) {
        val existing = repository.getAllTasks().first()
        if (existing.isNotEmpty()) return

        val today = LocalDate.now()
        val tomorrow = today.plusDays(1)
        val laterThisWeek = today.plusDays(3)

        val task1Id = repository.insertTask(
            Task(
                title = "Tập thể dục 30 phút",
                note = "",
                group = TaskGroup.CUOC_SONG,
                date = today.toString(),
                time = "06:30",
                isReminderOn = true,
                priority = TaskPriority.VUA,
                isCompleted = true
            )
        )

        val task2Id = repository.insertTask(
            Task(
                title = "Nộp bài tập Lập trình di động",
                note = "Nộp file .zip lên hệ thống của trường. Nhớ kèm ảnh chụp màn hình app chạy trên máy ảo.",
                group = TaskGroup.HOC_TAP,
                date = today.toString(),
                time = "09:00",
                isReminderOn = true,
                priority = TaskPriority.CAO,
                isCompleted = true
            )
        )
        repository.insertSubTask(SubTask(taskId = task2Id, title = "Hoàn thiện màn hình đăng nhập", isCompleted = true))
        repository.insertSubTask(SubTask(taskId = task2Id, title = "Chụp ảnh màn hình app", isCompleted = true))
        repository.insertSubTask(SubTask(taskId = task2Id, title = "Nén file và nộp bài", isCompleted = false))

        val task3Id = repository.insertTask(
            Task(
                title = "Ôn chương 3 – Cấu trúc dữ liệu",
                note = "Tập trung phần cây nhị phân và bảng băm.",
                group = TaskGroup.HOC_TAP,
                date = today.toString(),
                time = "14:00",
                isReminderOn = true,
                priority = TaskPriority.VUA,
                isCompleted = false
            )
        )
        repository.insertSubTask(SubTask(taskId = task3Id, title = "Đọc lại slide bài giảng", isCompleted = true))
        repository.insertSubTask(SubTask(taskId = task3Id, title = "Làm 10 bài tập cuối chương", isCompleted = false))

        repository.insertTask(
            Task(
                title = "Đi chợ mua đồ cho tuần",
                note = "Rau xanh, ức gà, trứng, sữa tươi.",
                group = TaskGroup.CUOC_SONG,
                date = today.toString(),
                time = "17:30",
                isReminderOn = true,
                priority = TaskPriority.THAP,
                isCompleted = false
            )
        )

        repository.insertTask(
            Task(
                title = "Gọi điện về nhà",
                note = "",
                group = TaskGroup.CUOC_SONG,
                date = tomorrow.toString(),
                time = "21:00",
                isReminderOn = true,
                priority = TaskPriority.VUA,
                isCompleted = false
            )
        )

        repository.insertTask(
            Task(
                title = "Họp nhóm đồ án",
                note = "Phân công làm slide báo cáo tuần 4.",
                group = TaskGroup.HOC_TAP,
                date = laterThisWeek.toString(),
                time = "20:00",
                isReminderOn = true,
                priority = TaskPriority.CAO,
                isCompleted = false
            )
        )
    }
}
