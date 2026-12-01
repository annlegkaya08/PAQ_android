package com.example.domain.repository

import com.example.domain.model.AlarmPermissions
import com.example.domain.model.AlarmSpec
import com.example.domain.model.EventId

//Постановка будильников в систему TODO()
interface AlarmScheduler {
    fun replaceAll(alarms: List<AlarmSpec>)

    fun cancel(eventId: EventId)

    fun permissions(): AlarmPermissions
}