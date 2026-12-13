package br.com.taskapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import br.com.taskapp.dao.TaskDao
import br.com.taskapp.model.Task
import br.com.taskapp.ui.screen.TaskFormScreenUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class TaskFormViewModel : ViewModel() {

    private val dao = TaskDao()

    private val _uiState = MutableStateFlow(TaskFormScreenUiState())
    val uiState = _uiState.asStateFlow()

    fun updateTitle(newTitle: String) {
        _uiState.update { currentState ->
            currentState.copy(
                title = newTitle
            )
        }
    }

    fun updateCategory(newCategory: String) {
        _uiState.update { currentState ->
            currentState.copy(
                category = newCategory
            )
        }
    }

    fun save(): Boolean {
        val state = _uiState.value
        val title = state.title.trim()
        val category = state.category.trim()

        if (title.isBlank() || category.isBlank()) {
            return false
        }
        val newTask = Task(title = title, category = category,)
        dao.save(newTask)
        return true
    }
}