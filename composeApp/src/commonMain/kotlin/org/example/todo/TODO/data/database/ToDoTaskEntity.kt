package org.example.todo.TODO.data.database

import io.realm.kotlin.types.RealmObject
import io.realm.kotlin.types.annotations.PrimaryKey
import org.mongodb.kbson.BsonObjectId
import org.mongodb.kbson.ObjectId

class ToDoTaskEntity : RealmObject {
    @PrimaryKey
    var _id : ObjectId = BsonObjectId.Companion() //auto generated everytime
    var title: String = ""
    var description: String = ""
    var favorite: Boolean = false
    var completed: Boolean = false

}