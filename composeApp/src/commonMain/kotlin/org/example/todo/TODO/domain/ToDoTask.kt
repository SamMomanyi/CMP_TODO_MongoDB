package org.example.todo.TODO.domain




data class ToDoTask(

    var id : String, //auto generated everytime
    var title: String = "",
    var description: String = "",
    var favorite: Boolean = false,
    var completed: Boolean = false

)