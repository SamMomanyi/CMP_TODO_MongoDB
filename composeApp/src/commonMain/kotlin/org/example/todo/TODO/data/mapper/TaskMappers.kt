package org.example.todo.TODO.data.mapper

import org.example.todo.TODO.data.database.ToDoTaskEntity
import org.example.todo.TODO.domain.ToDoTask
import org.mongodb.kbson.BsonObjectId

//from room to domain
fun ToDoTaskEntity.toToDoTask() : ToDoTask{
    return ToDoTask(
        id = this._id.toHexString() ,
        title = this.title,
        description = this.description,
        favorite = this.favorite,
        completed = this.completed
    )
}
//from domain to room

fun ToDoTask.toToDoTaskEntity() : ToDoTaskEntity{
    val domainTask = this
    return ToDoTaskEntity().apply {
        // Only convert back if the String is a valid ID,
        // otherwise let Realm generate a new one

        if (domainTask.id.isNotEmpty()) {
            this._id = BsonObjectId(domainTask.id)
        }
        this.title = domainTask.title
        this.description = domainTask.description
        this.favorite = domainTask.favorite
        this.completed = domainTask.completed
    }
}