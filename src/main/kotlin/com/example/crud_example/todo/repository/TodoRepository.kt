package com.example.crud_example.todo.repository

import com.example.crud_example.todo.entity.Todo
import org.springframework.data.repository.CrudRepository

interface TodoRepository : CrudRepository<Todo, Long>