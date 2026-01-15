package org.example.todo.TODO.presentation.screen.home

import org.example.todo.TODO.domain.ToDoTask

data class HomeScreenState(

    val tasks : List<ToDoTask>? = null,
    val isLoading : Boolean = true,
    val selectedTask : ToDoTask? = null,
    val taskToDelete : ToDoTask? = null,
    val showActive : Boolean = true

)
