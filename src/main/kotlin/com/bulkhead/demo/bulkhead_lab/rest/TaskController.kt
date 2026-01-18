package com.bulkhead.demo.bulkhead_lab.rest

import com.bulkhead.demo.bulkhead_lab.Priority
import com.bulkhead.demo.bulkhead_lab.SomeEvent
import com.bulkhead.demo.bulkhead_lab.config.SOME_EVENT_TOPIC
import org.springframework.kafka.core.KafkaTemplate
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import tools.jackson.databind.ObjectMapper
import java.util.UUID

@RestController
@RequestMapping("/api/tasks")
class TaskController(
    private val kafkaTemplate: KafkaTemplate<String, String>,
    private val objectMapper: ObjectMapper,
) {
    // Simulate Low priority event
    @PostMapping("/spam-low/{number}")
    fun produceLowPriorityBatch(@PathVariable("number") number: Int) {
        repeat(number) {
            val event = SomeEvent(UUID.randomUUID().toString(), Priority.LOW)
            kafkaTemplate.send(SOME_EVENT_TOPIC, objectMapper.writeValueAsString(event))
        }
    }

    // Simulate High priority event
    @PostMapping("/send-high")
    fun produceHighPriority() {
        val event = SomeEvent(UUID.randomUUID().toString(), Priority.HIGH)
        kafkaTemplate.send(SOME_EVENT_TOPIC, objectMapper.writeValueAsString(event))
    }
}