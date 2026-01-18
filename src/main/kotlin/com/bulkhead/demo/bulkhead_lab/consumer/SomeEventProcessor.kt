package com.bulkhead.demo.bulkhead_lab.consumer

import com.bulkhead.demo.bulkhead_lab.SomeEvent
import mu.KLogging
import org.springframework.stereotype.Service

@Service
class SomeEventProcessor {

    fun process(event: SomeEvent) {
        logger.info("START [${event.priority}] Processing task: ${event.id}")

        // simulate processing
        Thread.sleep(1000)

        logger.info("END   [${event.priority}] Finished task: ${event.id}")
    }

    companion object : KLogging()
}