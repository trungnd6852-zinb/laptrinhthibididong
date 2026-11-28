package com.uth.todo.ui.taskdetail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.uth.todo.data.model.SubTask
import com.uth.todo.data.model.Task
import com.uth.todo.data.repository.TaskRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class TaskDetailViewModel(
    private val repository: TaskRepository,
    private val taskId: Long
) : ViewModel() {

    private val _task = MutableStateFlow<Task?>(null)
    val task: StateFlow<Task?> = _task

    val subTasks: StateFlow<List<SubTask>> = repository.getSubTasks(taskId)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val subTaskCount: StateFlow<Int> = repository.getSubTaskCount(taskId)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    val completedSubTaskCount: StateFlow<Int> = repository.getCompletedSubTaskCount(taskId)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    init {
        loadTask()
    }

    private fun loadTask() {
        viewModelScope.launch {
            _task.value = repository.getTaskById(taskId)
        }
    }

    fun toggleTaskCompletion() {
        viewModelScope.launch {
            _task.value?.let { t ->
                val updated = t.copy(isCompleted = !t.isCompleted)
                repository.updateTask(updated)
                _task.value = updated
            }
        }
    }

    fun deleteTask() {
        viewModelScope.launch {
            _task.value?.let { repository.deleteTask(it) }
        }
    }

    fun addSubTask(title: String) {
        if (title.isBlank()) return
        viewModelScope.launch {
            repository.insertSubTask(SubTask(taskId = taskId, title = title.trim()))
        }
    }

    fun toggleSubTask(subTask: SubTask) {
        viewModelScope.launch {
            repository.updateSubTask(subTask.copy(isCompleted = !subTask.isCompleted))
        }
    }

    fun deleteSubTask(subTask: SubTask) {
        viewModelScope.launch {
            repository.deleteSubTask(subTask)
        }
    }
}

class TaskDetailViewModelFactory(
    private val repository: TaskRepository,
    private val taskId: Long
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        @Suppress("UNCHECKED_CAST")
        return TaskDetailViewModel(repository, taskId) as T
    }
}
