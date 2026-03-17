package com.sales.service.domain.kafka

data class UserEvent(
    val userId: Long,
    val username: String?,
    val email: String?,
    val fullname: String?,
    val action: String  // CREATED, UPDATED, DELETED
)
