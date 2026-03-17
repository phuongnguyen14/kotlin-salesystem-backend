package com.sales.service.domain.kafka

import org.springframework.kafka.core.KafkaTemplate
import org.springframework.stereotype.Component
import tools.jackson.databind.ObjectMapper

@Component
class OrderKafkaProducer(
    private val kafkaTemplate: KafkaTemplate<String, String>,
    private val objectMapper: ObjectMapper
) {
    companion object {
        const val TOPIC_ORDER_CREATED = "sales.order.created"
    }

    fun sendOrderCreatedEvent(event: OrderCreatedEvent) {
        val message = objectMapper.writeValueAsString(event)
        kafkaTemplate.send(TOPIC_ORDER_CREATED, message)
        println("📤 [Sales→Kafka] Gửi đơn hàng mới #${event.orderId} cho Admin duyệt")
    }
}
