package com.sales.service.app.dtos

import jakarta.validation.constraints.NotEmpty
import jakarta.validation.constraints.NotNull

data class OrderRequest(
    @field:NotNull(message = "User ID không được để trống")
    var userId: Long,

    @field:NotEmpty(message = "Giỏ hàng không được để trống")
    val items: List<ItemRequest>
)
