package br.com.taskapp.dao

import br.com.taskapp.model.Task
import br.com.taskapp.model.sampleTasks
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class TaskDao {

    companion object {
        private val _tasks = MutableStateFlow<List<Task>>(sampleTasks)
    }

    fun tasks(): StateFlow<List<Task>> = _tasks.asStateFlow()

    fun save(task: Task) {
        _tasks.update { it + task }
    }

    fun remove(task: Task) {
        _tasks.update { it - task }
    }

    fun toggleDone(task: Task) {
        _tasks.update { t ->
            t.map {
                if (it == task) {
                    it.copy(isDone = !it.isDone)
                } else {
                    it
                }
            }
        }
    }
}