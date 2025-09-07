package com.vanshika.todostateflowapp

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

class TaskViewModel : ViewModel(){
    private val _taskList = MutableStateFlow<List<Task>>(emptyList())
    val taskList: StateFlow<List<Task>> = _taskList

    private var nextId = 1

    fun addTask(name: String){
        val task = Task(nextId++, name)
        _taskList.update { it + task }
    }

    fun removeTask(task: Task){
        _taskList.update { it.filterNot { it.id == task.id } }
    }
}