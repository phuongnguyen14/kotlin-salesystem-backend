package com.sales.service.app.dtos

import jakarta.validation.constraints.Min
import jakarta.validation.constraints.NotNull

data class ItemRequest(
    @field:NotNull(message = "Product ID không được để trống")
    val productId: Long,

    @field:Min(value = 1, message = "Số lượng mua phải lớn hơn 0")
    val quantity: Int
)
