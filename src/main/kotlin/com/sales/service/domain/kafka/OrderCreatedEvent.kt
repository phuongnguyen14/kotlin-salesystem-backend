package com.sales.service.domain.kafka

data class OrderCreatedEvent(
    val orderId: Long,
    val userId: Long,
    val totalAmount: java.math.BigDecimal
)
