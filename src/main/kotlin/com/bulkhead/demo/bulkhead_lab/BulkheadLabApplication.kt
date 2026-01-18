package com.bulkhead.demo.bulkhead_lab

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class BulkheadLabApplication

fun main(args: Array<String>) {
	runApplication<BulkheadLabApplication>(*args)
}
