package com.example.crud_example.todo.service

import com.example.crud_example.todo.dtos.TodoDtoRequest
import com.example.crud_example.todo.entity.Todo
import com.example.crud_example.todo.repository.TodoRepository
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals


class TodoServiceTest {
    private var repository = mockk<TodoRepository>()

    private val todoService = TodoService(repository)

    @Test
    fun `TODO 전체 조회 테스트`() {
        every { repository.findAll() } returns listOf()
        val result = todoService.getAllTodos()

        verify(exactly = 1) { repository.findAll() }

        assertEquals(result.size, 0)
    }

    @Test
    fun `TODO 생성 테스트`() {
        val testTodo = TodoDtoRequest(
            title = "todo"
        )

        val todo = Todo(
            id = 1,
            title = "todo"
        )

        every { repository.save(any()) } returns todo

        val result = todoService.createTodo(testTodo)

        verify(exactly = 1) { repository.save(any()) }

        assertEquals(result.id, 1L)
        assertEquals(result.title, "todo")
    }
}