package com.bulkhead.demo.bulkhead_lab.consumer

import com.bulkhead.demo.bulkhead_lab.SomeEvent
import com.bulkhead.demo.bulkhead_lab.config.SOME_EVENT_TOPIC
import org.springframework.kafka.annotation.KafkaListener
import org.springframework.stereotype.Component
import tools.jackson.databind.ObjectMapper

@Component
class SomeEventConsumer(
    private val objectMapper: ObjectMapper,
    private val processor: SomeEventProcessor,
) {
    @KafkaListener(topics = [SOME_EVENT_TOPIC], groupId = "lab-group")
    fun consume(msg: String) {
        val event = objectMapper.readValue(msg, SomeEvent::class.java)
        processor.process(event)
    }
}