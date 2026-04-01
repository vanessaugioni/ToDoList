package br.edu.satc.todolistcompose.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import br.edu.satc.todolistcompose.data.TaskEntity
import br.edu.satc.todolistcompose.data.TaskRepository
import kotlinx.coroutines.launch

class TaskViewModel(
    private val repository: TaskRepository
) : ViewModel() {

    var taskList = mutableStateListOf<TaskEntity>()
        private set

    init {
        loadTasks()
    }

    fun loadTasks() {
        viewModelScope.launch {
            val tasks = repository.getTasks()
            taskList.clear()
            taskList.addAll(tasks)
        }
    }

    fun addTask(title: String, description: String) {
        viewModelScope.launch {
            repository.insert(
                TaskEntity(
                    title = title,
                    description = description,
                    isCompleted = false
                )
            )
            loadTasks()
        }
    }
}