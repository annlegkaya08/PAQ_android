package com.example.domain.repository

import com.example.domain.model.Task
import com.example.domain.model.TaskEvent
import com.example.domain.model.TaskId
import kotlinx.coroutines.flow.Flow
import java.time.Instant

interface TaskRepository{
    suspend fun create(task: Task, initialEvents: List<TaskEvent>)

    //атомарное обновление задачи
    suspend fun update(task: Task)

    suspend fun setDeleted(id: TaskId, deletedAt: Instant?, updatedAt: Instant)

    suspend fun get(id: TaskId): Task?

    suspend fun getActiveScheduled(): List<Task>

    fun observeActive(): Flow<List<Task>>
}
