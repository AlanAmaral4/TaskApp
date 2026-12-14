package br.com.taskapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import br.com.taskapp.dao.TaskDao
import br.com.taskapp.model.Task
import br.com.taskapp.ui.screen.TaskScreenUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class TaskViewModel : ViewModel() {

    private val dao = TaskDao()

    private val _uiState = MutableStateFlow(TaskScreenUiState())
    val uiState = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            dao.tasks().collect { allTasks ->
                _uiState.update { currentState ->
                    val filtered = filterTasks(list = allTasks, text = currentState.filterText)
                    currentState.copy(
                        tasks = filtered,
                        doneCount = filtered.count { it.isDone }
                    )
                }
            }
        }
    }

    private fun filterTasks(
        list: List<Task>,
        text: String
    ): List<Task> {
        return list.filter { task ->
            task.title.contains(text, ignoreCase = true)
                    || task.category.contains(text, ignoreCase = true)
        }
    }

    fun updateFilter(text: String) {
        val allTasks = dao.tasks().value
        val filtered = filterTasks(list = allTasks, text = text)

        _uiState.update { currentState ->
            currentState.copy(
                tasks = filtered,
                filterText = text,
                doneCount = filtered.count { it.isDone }
            )
        }
    }

    fun toggleDone(task: Task) {
        dao.toggleDone(task)
    }

    fun removeTask(task: Task) {
        dao.remove(task)
    }
}