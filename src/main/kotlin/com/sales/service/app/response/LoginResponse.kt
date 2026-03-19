package com.sales.service.app.response

data class LoginResponse(
    val userId: Long,
    val username: String,
    val email: String,
    val fullname: String? = null,
    val token: String? = null
)
