package com.sales.service.app.controllers

import com.sales.service.app.dtos.OrderRequest
import com.sales.service.app.response.BaseResponse
import com.sales.service.domain.services.OrderService
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/v1/orders")
class OrderController(
    private val orderService: OrderService
) {

    // POST /api/v1/orders → Tạo đơn hàng mới
    @PostMapping
    fun createOrder(
        @Valid @RequestBody request: OrderRequest
    ): ResponseEntity<BaseResponse<Any>> {
        val result = orderService.createOrder(request)
        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(BaseResponse.success(result, "Đã tạo đơn hàng, đang chờ duyệt"))
    }

    // GET /api/v1/orders/{id} → Lấy chi tiết đơn theo ID
    @GetMapping("/{id}")
    fun getOrderById(@PathVariable id: Long): ResponseEntity<BaseResponse<Any>> {
        val result = orderService.getOrderById(id)
        return ResponseEntity.ok(BaseResponse.success(result))
    }

    // GET /api/v1/orders?userId={userId} → Lịch sử đơn hàng của người dùng
    @GetMapping
    fun getOrdersByUser(@RequestParam userId: Long): ResponseEntity<BaseResponse<Any>> {
        val result = orderService.getOrdersByUser(userId)
        return ResponseEntity.ok(BaseResponse.success(result))
    }
}
