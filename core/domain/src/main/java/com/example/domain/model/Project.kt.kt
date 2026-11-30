package com.example.domain.model

import java.time.Instant

//группа задач с простым выделением

data class Project(
    val id: ProjectId,
    val name: String,
    val createdAt: Instant,
    val updatedAt: Instant,
    val deletedAt: Instant? = null,
    val emoji: String? = null,
    val colorHex: String? = null,
    val header: String? = null,
) {
    val isDeleted: Boolean get() = deletedAt != null
}

