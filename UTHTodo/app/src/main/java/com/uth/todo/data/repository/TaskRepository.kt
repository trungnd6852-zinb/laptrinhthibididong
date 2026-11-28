package com.uth.todo.data.repository

import com.uth.todo.data.local.TaskDao
import com.uth.todo.data.model.SubTask
import com.uth.todo.data.model.Task
import com.uth.todo.data.model.TaskGroup
import kotlinx.coroutines.flow.Flow

class TaskRepository(private val taskDao: TaskDao) {

    fun getAllTasks(): Flow<List<Task>> = taskDao.getAllTasks()

    fun getPendingTasks(): Flow<List<Task>> = taskDao.getPendingTasks()

    fun getCompletedTasks(): Flow<List<Task>> = taskDao.getCompletedTasks()

    fun getTasksByDate(date: String): Flow<List<Task>> = taskDao.getTasksByDate(date)

    fun getTasksByGroup(group: TaskGroup): Flow<List<Task>> =
        taskDao.getTasksByGroup(group.name)

    suspend fun getTaskById(id: Long): Task? = taskDao.getTaskById(id)

    suspend fun insertTask(task: Task): Long = taskDao.insertTask(task)

    suspend fun updateTask(task: Task) = taskDao.updateTask(task)

    suspend fun deleteTask(task: Task) = taskDao.deleteTask(task)

    fun getCompletedCount(): Flow<Int> = taskDao.getCompletedCount()

    fun getTotalCount(): Flow<Int> = taskDao.getTotalCount()

    fun getCompletedCountByDate(date: String): Flow<Int> = taskDao.getCompletedCountByDate(date)

    fun getTotalCountByDate(date: String): Flow<Int> = taskDao.getTotalCountByDate(date)

    // SubTask
    fun getSubTasks(taskId: Long): Flow<List<SubTask>> = taskDao.getSubTasksByTaskId(taskId)

    suspend fun insertSubTask(subTask: SubTask): Long = taskDao.insertSubTask(subTask)

    suspend fun updateSubTask(subTask: SubTask) = taskDao.updateSubTask(subTask)

    suspend fun deleteSubTask(subTask: SubTask) = taskDao.deleteSubTask(subTask)

    fun getSubTaskCount(taskId: Long): Flow<Int> = taskDao.getSubTaskCount(taskId)

    fun getCompletedSubTaskCount(taskId: Long): Flow<Int> = taskDao.getCompletedSubTaskCount(taskId)
}
