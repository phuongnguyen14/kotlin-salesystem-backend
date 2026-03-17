package com.sales.service.app.dtos

import jakarta.validation.constraints.Email
import jakarta.validation.constraints.NotBlank

data class UserRequest(
    @field:NotBlank(message = "Username không được để trống")
    val username: String,

    @field:Email(message = "Email không đúng định dạng")
    @field:NotBlank(message = "Email không được để trống")
    val email: String,

    @field:NotBlank(message = "Họ tên không được để trống")
    val fullname: String
)
