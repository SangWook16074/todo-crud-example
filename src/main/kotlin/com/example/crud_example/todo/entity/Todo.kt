package com.example.crud_example.todo.entity

import com.example.crud_example.todo.dtos.TodoDtoResponse
import jakarta.persistence.*

@Entity
class Todo(
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    val id : Long?,

    @Column
    var title : String,

) {
    fun toResponse() : TodoDtoResponse = TodoDtoResponse(
        id = id!!,
        title = title,
    )
}
