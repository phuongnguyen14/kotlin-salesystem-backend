package com.sales.service.app.response

import java.math.BigDecimal

data class OrderResponse(
    val orderId: Long?,
    val userId: Long?,
    val status: String,
    val totalAmount: BigDecimal,
    val message: String? = "Đã tiếp nhận đơn hàng"
)
