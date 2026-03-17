package com.sales.service.app.controllers

import com.sales.service.app.dtos.LoginRequest
import com.sales.service.app.dtos.RegisterRequest
import com.sales.service.app.response.BaseResponse
import com.sales.service.domain.services.AuthService
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/v1/auth")
class AuthController(
    private val authService: AuthService
) {

    /**
     * POST /api/v1/auth/login
     * Body: { "username": "...", "password": "..." }
     */
    @PostMapping("/login")
    fun login(@Valid @RequestBody request: LoginRequest): ResponseEntity<BaseResponse<Any>> {
        val result = authService.login(request)
        return ResponseEntity.ok(BaseResponse.success(result, "Đăng nhập thành công"))
    }

    /**
     * POST /api/v1/auth/register
     * Body: { "username": "...", "password": "...", "email": "...", "fullname": "..." }
     */
    @PostMapping("/register")
    fun register(@Valid @RequestBody request: RegisterRequest): ResponseEntity<BaseResponse<Any>> {
        val result = authService.register(request)
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(BaseResponse.success(result, "Đăng ký thành công"))
    }
}
