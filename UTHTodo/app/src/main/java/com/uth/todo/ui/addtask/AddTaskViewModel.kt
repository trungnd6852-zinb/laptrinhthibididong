package com.uth.todo.ui.addtask

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.uth.todo.data.model.Task
import com.uth.todo.data.model.TaskGroup
import com.uth.todo.data.model.TaskPriority
import com.uth.todo.data.repository.TaskRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.LocalTime

data class AddTaskUiState(
    val title: String = "",
    val note: String = "",
    val group: TaskGroup = TaskGroup.HOC_TAP,
    val date: LocalDate = LocalDate.now(),
    val time: LocalTime = LocalTime.now().plusHours(1).withMinute(0),
    val isReminderOn: Boolean = true,
    val reminderMinutesBefore: Int = 15,
    val priority: TaskPriority = TaskPriority.VUA,
    val repeatType: String = "Không",
    val isSaving: Boolean = false,
    val isSaved: Boolean = false
)

class AddTaskViewModel(private val repository: TaskRepository) : ViewModel() {

    private val _uiState = MutableStateFlow(AddTaskUiState())
    val uiState: StateFlow<AddTaskUiState> = _uiState

    fun updateTitle(title: String) {
        _uiState.value = _uiState.value.copy(title = title)
    }

    fun updateNote(note: String) {
        _uiState.value = _uiState.value.copy(note = note)
    }

    fun updateGroup(group: TaskGroup) {
        _uiState.value = _uiState.value.copy(group = group)
    }

    fun updateDate(date: LocalDate) {
        _uiState.value = _uiState.value.copy(date = date)
    }

    fun updateTime(time: LocalTime) {
        _uiState.value = _uiState.value.copy(time = time)
    }

    fun updateReminder(isOn: Boolean) {
        _uiState.value = _uiState.value.copy(isReminderOn = isOn)
    }

    fun updatePriority(priority: TaskPriority) {
        _uiState.value = _uiState.value.copy(priority = priority)
    }

    fun updateRepeatType(type: String) {
        _uiState.value = _uiState.value.copy(repeatType = type)
    }

    fun saveTask() {
        val state = _uiState.value
        if (state.title.isBlank()) return

        viewModelScope.launch {
            _uiState.value = state.copy(isSaving = true)
            val task = Task(
                title = state.title.trim(),
                note = state.note.trim(),
                group = state.group,
                date = state.date.toString(),
                time = state.time.toString(),
                isReminderOn = state.isReminderOn,
                reminderMinutesBefore = state.reminderMinutesBefore,
                priority = state.priority,
                repeatType = state.repeatType
            )
            repository.insertTask(task)
            _uiState.value = state.copy(isSaving = false, isSaved = true)
        }
    }
}

class AddTaskViewModelFactory(private val repository: TaskRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        @Suppress("UNCHECKED_CAST")
        return AddTaskViewModel(repository) as T
    }
}
