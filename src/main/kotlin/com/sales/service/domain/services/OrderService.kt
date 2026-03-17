package com.sales.service.domain.services

import com.sales.service.app.dtos.OrderRequest
import com.sales.service.app.response.OrderResponse
import com.sales.service.domain.entities.Order
import com.sales.service.domain.entities.OrderItem
import com.sales.service.domain.exceptions.BusinessException
import com.sales.service.domain.exceptions.ErrorMessageSales
import com.sales.service.domain.kafka.OrderCreatedEvent
import com.sales.service.domain.kafka.OrderKafkaProducer
import com.sales.service.domain.repositories.OrderRepository
import com.sales.service.domain.repositories.ProductRepository
import com.sales.service.domain.repositories.UserRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.math.BigDecimal

@Service
open class OrderService(
    private val userRepository: UserRepository,
    private val productRepository: ProductRepository,
    private val orderRepository: OrderRepository,
    private val orderKafkaProducer: OrderKafkaProducer
) {

    @Transactional
    open fun createOrder(request: OrderRequest): OrderResponse {
        // 1. Kiểm tra User tồn tại không
        val userItem = userRepository.findById(request.userId).orElseThrow {
            BusinessException(ErrorMessageSales.USER_NOT_FOUND)
        }

        val newOrder = Order().apply {
            this.user = userItem
            this.status = "PENDING"
        }

        var totalOrderPrice = BigDecimal.ZERO

        // 2. Lặp qua từng món đồ khách mua để kiểm tra giá và tồn kho
        request.items.forEach { itemRequest ->
            val productOpt = productRepository.findById(itemRequest.productId)

            if (productOpt.isEmpty) {
                // Có thể tạo thêm PRODUCT_NOT_FOUND, ở đây dùng tạm Product out of stock
                throw BusinessException(ErrorMessageSales.PRODUCT_OUT_OF_STOCK)
            }

            val productItem = productOpt.get()

            // 3. Kiểm tra số lượng tồn kho (bài toán thực tế gọi Kafka để kế toán check, nhưng ở đây có thể check chặn thô trước)
            if (productItem.stockQuantity < itemRequest.quantity) {
                throw BusinessException(ErrorMessageSales.PRODUCT_OUT_OF_STOCK)
            }

            // 4. (Tùy chọn) trừ kho cứng tại đây, hoặc sau khi duyệt Kafka tuỳ nghiệp vụ. Ở đây chỉ ghi nhận tạm
            // product.stockQuantity -= itemRequest.quantity
            // productRepository.save(product)

            val itemPrice = productItem.price
            val itemTotal = itemPrice.multiply(BigDecimal(itemRequest.quantity))
            totalOrderPrice = totalOrderPrice.add(itemTotal)

            val newOrderItem = OrderItem().apply {
                this.order = newOrder
                this.product = productItem
                this.quantity = itemRequest.quantity
                this.priceAtPurchase = itemPrice
            }

            newOrder.items.add(newOrderItem)
        }

        newOrder.totalAmount = totalOrderPrice

        // 5. Lưu xuống DB
        val savedOrder = orderRepository.save(newOrder)
        orderKafkaProducer.sendOrderCreatedEvent(
            OrderCreatedEvent(
                orderId = savedOrder.id!!,
                userId = savedOrder.user!!.id!!,
                totalAmount = savedOrder.totalAmount
            )
        )
        // 6. Trả kết quả về
        return OrderResponse(
            orderId = savedOrder.id,
            userId = savedOrder.user?.id,
            totalAmount = savedOrder.totalAmount,
            status = savedOrder.status
        )
    }

    fun getOrderById(id: Long): OrderResponse {
        val order = orderRepository.findById(id).orElseThrow {
            BusinessException(ErrorMessageSales.ORDER_NOT_FOUND)
        }
        return OrderResponse(
            orderId = order.id,
            userId = order.user?.id,
            totalAmount = order.totalAmount,
            status = order.status
        )
    }

    fun getOrdersByUser(userId: Long): List<OrderResponse> {
        return orderRepository.findByUserId(userId).map { order ->
            OrderResponse(
                orderId = order.id,
                userId = order.user?.id,
                totalAmount = order.totalAmount,
                status = order.status
            )
        }.sortedByDescending { it.orderId }
    }

}
