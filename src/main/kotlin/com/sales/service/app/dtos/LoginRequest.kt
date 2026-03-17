package com.sales.service.app.dtos

import jakarta.validation.constraints.NotBlank

data class LoginRequest(
    @field:NotBlank(message = "Username không được để trống")
    val username: String,

    @field:NotBlank(message = "Password không được để trống")
    val password: String
)

data class RegisterRequest(
    @field:NotBlank(message = "Username không được để trống")
    val username: String,

    @field:NotBlank(message = "Password không được để trống")
    val password: String,

    @field:NotBlank(message = "Email không được để trống")
    val email: String,

    @field:NotBlank(message = "Họ tên không được để trống")
    val fullname: String
)
