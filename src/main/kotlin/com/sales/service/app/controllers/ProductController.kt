package com.sales.service.app.controllers

import com.sales.service.app.dtos.ProductRequest
import com.sales.service.app.response.BaseResponse
import com.sales.service.domain.services.ProductService
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/v1/products")
class ProductController(
    private val productService: ProductService
) {

    @GetMapping
    fun getAll() = ResponseEntity.ok(BaseResponse.success(productService.getAll()))

    @GetMapping("/{id}")
    fun getById(@PathVariable id: Long) =
        ResponseEntity.ok(BaseResponse.success(productService.getById(id)))

    @PostMapping
    fun create(@Valid @RequestBody request: ProductRequest): ResponseEntity<BaseResponse<Any>> {
        val result = productService.create(request)
        return ResponseEntity.status(HttpStatus.CREATED).body(BaseResponse.success(result, "Tạo sản phẩm thành công"))
    }

    @PutMapping("/{id}")
    fun update(@PathVariable id: Long, @Valid @RequestBody request: ProductRequest) =
        ResponseEntity.ok(BaseResponse.success(productService.update(id, request), "Cập nhật thành công"))

    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: Long): ResponseEntity<BaseResponse<Nothing>> {
        productService.delete(id)
        return ResponseEntity.ok(BaseResponse.success(message = "Xoá sản phẩm thành công"))
    }
}
