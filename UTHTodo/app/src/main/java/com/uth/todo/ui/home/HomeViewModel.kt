package com.uth.todo.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.uth.todo.data.model.Task
import com.uth.todo.data.model.TaskGroup
import com.uth.todo.data.repository.TaskRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.time.LocalDate

class HomeViewModel(private val repository: TaskRepository) : ViewModel() {

    private val today = LocalDate.now().toString()

    val todayTasks: StateFlow<List<Task>> = repository.getTasksByDate(today)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val todayCompletedCount: StateFlow<Int> = repository.getCompletedCountByDate(today)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    val todayTotalCount: StateFlow<Int> = repository.getTotalCountByDate(today)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    val allTasks: StateFlow<List<Task>> = repository.getAllTasks()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val hocTapCount: StateFlow<Int> = repository.getTasksByGroup(TaskGroup.HOC_TAP)
        .map { tasks -> tasks.count { !it.isCompleted } }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    val cuocSongCount: StateFlow<Int> = repository.getTasksByGroup(TaskGroup.CUOC_SONG)
        .map { tasks -> tasks.count { !it.isCompleted } }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    fun toggleTaskCompletion(task: Task) {
        viewModelScope.launch {
            repository.updateTask(task.copy(isCompleted = !task.isCompleted))
        }
    }
}

class HomeViewModelFactory(private val repository: TaskRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        @Suppress("UNCHECKED_CAST")
        return HomeViewModel(repository) as T
    }
}
