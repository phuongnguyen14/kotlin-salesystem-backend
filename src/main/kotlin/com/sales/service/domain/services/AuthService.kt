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
import org.springframework.security.authentication.AuthenticationManager
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.security.crypto.password.PasswordEncoder
import com.sales.service.config.security.JwtTokenProvider

@Service
class AuthService(
    private val userRepository: UserRepository,
    private val userKafkaProducer: UserKafkaProducer,
    private val authenticationManager: AuthenticationManager,
    private val passwordEncoder: PasswordEncoder,
    private val jwtTokenProvider: JwtTokenProvider
) {

    fun login(request: LoginRequest): LoginResponse {
        val authentication = authenticationManager.authenticate(
            UsernamePasswordAuthenticationToken(request.username, request.password)
        )
        SecurityContextHolder.getContext().authentication = authentication
        val jwt = jwtTokenProvider.generateJwtToken(authentication)

        val user = userRepository.findByUsername(request.username)
            ?: throw BusinessException(ErrorMessageSales.INVALID_CREDENTIALS)

        return LoginResponse(
            userId = user.id!!,
            username = user.username!!,
            email = user.email!!,
            fullname = user.fullname,
            token = jwt
        )
    }

    fun register(request: RegisterRequest): LoginResponse {
        if (userRepository.findByUsername(request.username) != null) {
            throw BusinessException(ErrorMessageSales.USERNAME_ALREADY_EXISTS)
        }

        val user = User(
            username = request.username,
            email = request.email,
            fullname = request.fullname,
            password = passwordEncoder.encode(request.password)
        )
        val saved = userRepository.save(user)

        // Đồng bộ sang admin-service qua Kafka
        userKafkaProducer.sendUserCreated(saved.id!!, saved.username, saved.email, saved.fullname)

        // Tự động đăng nhập
        val authentication = authenticationManager.authenticate(
            UsernamePasswordAuthenticationToken(request.username, request.password)
        )
        SecurityContextHolder.getContext().authentication = authentication
        val jwt = jwtTokenProvider.generateJwtToken(authentication)

        return LoginResponse(
            userId = saved.id!!,
            username = saved.username!!,
            email = saved.email!!,
            fullname = saved.fullname,
            token = jwt
        )
    }
}
