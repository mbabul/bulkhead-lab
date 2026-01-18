package com.bulkhead.demo.bulkhead_lab.config

import org.apache.kafka.clients.admin.NewTopic
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.kafka.config.TopicBuilder

const val SOME_EVENT_TOPIC = "some-event-topic"

@Configuration
class KafkaConfig {
    @Bean
    fun someEventTopic(): NewTopic {
        return TopicBuilder.name(SOME_EVENT_TOPIC)
            .partitions(1) // force sequential
            .replicas(1)
            .build()
    }
}