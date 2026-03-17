package com.sales.service.app.controllers

import com.sales.service.app.dtos.UserRequest
import com.sales.service.app.response.BaseResponse
import com.sales.service.domain.services.UserService
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/v1/users")
class UserController(
    private val userService: UserService
) {

    @GetMapping
    fun getAll() = ResponseEntity.ok(BaseResponse.success(userService.getAll()))

    @GetMapping("/{id}")
    fun getById(@PathVariable id: Long) =
        ResponseEntity.ok(BaseResponse.success(userService.getById(id)))

    @PostMapping
    fun create(@Valid @RequestBody request: UserRequest): ResponseEntity<BaseResponse<Any>> {
        val result = userService.create(request)
        return ResponseEntity.status(HttpStatus.CREATED).body(BaseResponse.success(result, "Tạo người dùng thành công"))
    }

    @PutMapping("/{id}")
    fun update(@PathVariable id: Long, @Valid @RequestBody request: UserRequest) =
        ResponseEntity.ok(BaseResponse.success(userService.update(id, request), "Cập nhật thành công"))

    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: Long): ResponseEntity<BaseResponse<Nothing>> {
        userService.delete(id)
        return ResponseEntity.ok(BaseResponse.success(message = "Xoá người dùng thành công"))
    }
}
