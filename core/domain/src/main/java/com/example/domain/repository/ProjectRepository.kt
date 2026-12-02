package com.example.domain.repository

import com.example.domain.model.Project
import com.example.domain.model.ProjectId
import kotlinx.coroutines.flow.Flow
import java.time.Instant

interface ProjectRepository {
    fun observeActive(): Flow<List<Project>>

    suspend fun get(id: ProjectId): Project?

    //Создать или заменить проект с тем же id
    suspend fun save(project: Project)

    suspend fun setDeleted(id: ProjectId, deletedAt: Instant?, updatedAt: Instant)
}