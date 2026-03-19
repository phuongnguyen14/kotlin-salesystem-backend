package com.sales.service.app.dtos

import jakarta.validation.constraints.Min
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import java.math.BigDecimal

data class ProductRequest(
    @field:NotBlank(message = "Tên sản phẩm không được để trống")
    val name: String,

    @field:NotNull(message = "Giá không được để trống")
    @field:Min(value = 0, message = "Giá phải >= 0")
    var price: BigDecimal,

    @field:Min(value = 0, message = "Số lượng tồn kho phải >= 0")
    val stockQuantity: Int = 0
)
