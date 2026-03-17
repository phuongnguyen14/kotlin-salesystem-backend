package com.sales.service.domain.services

import com.sales.service.app.dtos.LoginRequest
import com.sales.service.app.dtos.RegisterRequest
import com.sales.service.app.response.LoginResponse
import com.sales.service.domain.entities.User
import com.sales.service.domain.exceptions.BusinessException
import com.sales.service.domain.exceptions.ErrorMessageSales
import com.sales.service.domain.kafka.UserKafkaProducer
import com.sales.service.domain.repositories.UserRepository
import org.springframework.stereotype.Service

@Service
class AuthService(
    private val userRepository: UserRepository,
    private val userKafkaProducer: UserKafkaProducer
) {

    /**
     * Đăng nhập đơn giản: kiểm tra username + password (plain text cho mục đích training).
     * Thực tế nên dùng BCrypt + JWT.
     */
    fun login(request: LoginRequest): LoginResponse {
        val user = userRepository.findByUsername(request.username)
            ?: throw BusinessException(ErrorMessageSales.INVALID_CREDENTIALS)

        if (user.password != request.password) {
            throw BusinessException(ErrorMessageSales.INVALID_CREDENTIALS)
        }

        return LoginResponse(
            userId = user.id!!,
            username = user.username!!,
            email = user.email!!,
            fullname = user.fullname
        )
    }

    /**
     * Đăng ký tài khoản mới.
     */
    fun register(request: RegisterRequest): LoginResponse {
        if (userRepository.findByUsername(request.username) != null) {
            throw BusinessException(ErrorMessageSales.USERNAME_ALREADY_EXISTS)
        }

        val user = User(
            username = request.username,
            email = request.email,
            fullname = request.fullname,
            password = request.password
        )
        val saved = userRepository.save(user)

        // Đồng bộ sang admin-service qua Kafka
        userKafkaProducer.sendUserCreated(saved.id!!, saved.username, saved.email, saved.fullname)

        return LoginResponse(
            userId = saved.id!!,
            username = saved.username!!,
            email = saved.email!!,
            fullname = saved.fullname
        )
    }
}
