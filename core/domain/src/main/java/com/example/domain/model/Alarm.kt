package com.example.domain.model

import java.time.Instant

data class AlarmSpec(
    val eventId: EventId,
    val taskId: TaskId,
    val title: String,
    val triggerAt: Instant,
    val durationSec: Int,
    val vibrate: Boolean,
    val soundId: String,
)

data class AlarmPermissions(
    val exactAlarms: Boolean, //12+ Android
    val fullScreen: Boolean,  //14+
    val notifications: Boolean, //13+
) {
    val allGranted: Boolean get() = exactAlarms && fullScreen && notifications
}