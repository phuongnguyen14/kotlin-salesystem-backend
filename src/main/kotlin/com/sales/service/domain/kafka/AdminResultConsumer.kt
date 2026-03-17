package com.sales.service.domain.kafka

import com.sales.service.domain.repositories.OrderRepository
import org.springframework.kafka.annotation.KafkaListener
import org.springframework.stereotype.Component
import tools.jackson.databind.ObjectMapper

// Event nhận từ admin-service sau khi duyệt/từ chối đơn
data class OrderStatusEvent(
    val orderId: Long,
    val status: String,
    val reason: String? = null
)

@Component
class AdminResultConsumer(
    private val orderRepository: OrderRepository,
    private val objectMapper: ObjectMapper
) {
    // Lắng nghe kết quả duyệt đơn từ admin-service
    @KafkaListener(topics = ["admin.order.result"], groupId = "sales-group")
    fun handleOrderResult(message: String) {
        val event = objectMapper.readValue(message, OrderStatusEvent::class.java)
        val order = orderRepository.findById(event.orderId).orElse(null) ?: run {
            println("⚠️ [Sales] Không tìm thấy đơn #${event.orderId} trong sales_db")
            return
        }
        order.status = event.status
        orderRepository.save(order)
        println(
            "🔄 [Sales] Đơn #${event.orderId} → Admin cập nhật: ${event.status}" +
                    if (event.reason != null) " (Lý do: ${event.reason})" else ""
        )
    }
}
