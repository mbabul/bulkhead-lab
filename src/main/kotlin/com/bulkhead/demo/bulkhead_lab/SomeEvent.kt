package com.bulkhead.demo.bulkhead_lab

enum class Priority { HIGH, LOW }

data class SomeEvent(
    val id: String,
    val priority: Priority,
)
