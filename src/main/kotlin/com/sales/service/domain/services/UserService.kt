package com.sales.service.domain.services

import com.sales.service.app.dtos.UserRequest
import com.sales.service.domain.entities.User
import com.sales.service.domain.exceptions.BusinessException
import com.sales.service.domain.exceptions.ErrorMessageSales
import com.sales.service.domain.kafka.UserKafkaProducer
import com.sales.service.domain.repositories.UserRepository
import org.springframework.stereotype.Service

@Service
open class UserService(
    private val userRepository: UserRepository,
    private val userKafkaProducer: UserKafkaProducer
) {

    fun getAll(): List<User> = userRepository.findAll()

    fun getById(id: Long): User =
        userRepository.findById(id).orElseThrow {
            BusinessException(ErrorMessageSales.USER_NOT_FOUND)
        }

    fun create(request: UserRequest): User {
        val user = User(
            username = request.username,
            email = request.email,
            fullname = request.fullname
        )
        val saved = userRepository.save(user)
        // Bắn Kafka để admin-service đồng bộ
        userKafkaProducer.sendUserCreated(saved.id!!, saved.username, saved.email, saved.fullname)
        return saved
    }

    fun update(id: Long, request: UserRequest): User {
        val user = getById(id)
        user.username = request.username
        user.email = request.email
        user.fullname = request.fullname
        val saved = userRepository.save(user)
        // Bắn Kafka để admin-service cập nhật
        userKafkaProducer.sendUserUpdated(saved.id!!, saved.username, saved.email, saved.fullname)
        return saved
    }
    fun delete(id: Long) {
        val user = getById(id)
        userRepository.delete(user)
        // Bắn Kafka để admin-service xoá user
        userKafkaProducer.sendUserDeleted(user.id!!, user.username, user.email, user.fullname)
    }
}
