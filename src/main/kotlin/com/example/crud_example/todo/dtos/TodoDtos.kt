package com.example.crud_example.todo.dtos

import com.example.crud_example.todo.entity.Todo
import java.time.LocalDate

data class TodoDtoRequest(
    val title : String
) {
    fun toEntity() : Todo = Todo(
        id = null,
        title = title,
    )
}

data class TodoDtoResponse(
    val id : Long,
    val title : String,
)
