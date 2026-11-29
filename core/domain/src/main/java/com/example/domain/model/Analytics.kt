package com.example.domain.model

enum class AnalyticsEvent(val wireName: String) {
    ONBOARDING_STARTED("onboarding_started"),
    ONBOARDING_COMPLETED("onboarding_completed"),
    TASK_CREATED("task_created"),
    TASK_COMPLETED("task_completed"),
    TASK_SKIPPED("task_skipped"),
    SUBSCRIPTION_STARTED("subscription_started"),
    SUBSCRIPTION_CANCELLED("subscription_cancelled"),
    PAYWALL_SHOWN("paywall_shown"),
}

fun interface Analytics {
    fun track(event: AnalyticsEvent, params: Map<String, String>)

    fun track(event: AnalyticsEvent) {
        track(event, emptyMap())
    }
}
