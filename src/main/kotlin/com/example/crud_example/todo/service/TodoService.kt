package com.example.crud_example.todo.service

import com.example.crud_example.todo.dtos.TodoDtoRequest
import com.example.crud_example.todo.dtos.TodoDtoResponse
import com.example.crud_example.todo.repository.TodoRepository
import jakarta.transaction.Transactional
import org.springframework.stereotype.Service


@Service
@Transactional
class TodoService(
    private val todoRepository: TodoRepository
) {

    fun getAllTodos() : List<TodoDtoResponse> {
        val todos = todoRepository.findAll()
        return todos.map { it.toResponse() }
    }

    fun createTodo(todoRequest : TodoDtoRequest) : TodoDtoResponse {
        val todo = todoRepository.save(todoRequest.toEntity())
        return todo.toResponse()
    }

    fun deleteTodo(id : Long) : Unit {
        todoRepository.deleteById(id)
    }
}