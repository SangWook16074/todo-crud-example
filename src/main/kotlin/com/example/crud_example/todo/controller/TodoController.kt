package com.example.crud_example.todo.controller

import com.example.crud_example.todo.dtos.TodoDtoRequest
import com.example.crud_example.todo.dtos.TodoDtoResponse
import com.example.crud_example.todo.service.TodoService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*


@RestController
@RequestMapping("/api/todo")
class TodoController(
    private val todoService: TodoService
) {

    @GetMapping
    private fun getAllTodos() : ResponseEntity<List<TodoDtoResponse>> {
        val result = todoService.getAllTodos()
        return ResponseEntity.status(HttpStatus.OK).body(result)
    }

    @PostMapping
    private fun createTodo(@RequestBody todoDtoRequest: TodoDtoRequest) : ResponseEntity<TodoDtoResponse> {
        val result = todoService.createTodo(todoDtoRequest)
        return ResponseEntity.status(HttpStatus.CREATED).body(result)
    }

    @DeleteMapping("/{id}")
    private fun deleteTodo(@PathVariable id : Long) : ResponseEntity<Any> {
        todoService.deleteTodo(id)
        return ResponseEntity.ok().build()
    }
}