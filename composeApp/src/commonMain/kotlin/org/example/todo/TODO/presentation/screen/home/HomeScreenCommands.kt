package org.example.todo.TODO.presentation.screen.home

import org.example.todo.TODO.domain.ToDoTask

sealed interface HomeScreenCommands {

    data class onSelect (val data : ToDoTask): HomeScreenCommands
    data class onDelete (val data : ToDoTask) : HomeScreenCommands
    data class onFavourite(val data : ToDoTask) : HomeScreenCommands
    data class onComplete(val data : ToDoTask) : HomeScreenCommands
    object displayDialog : HomeScreenCommands
}