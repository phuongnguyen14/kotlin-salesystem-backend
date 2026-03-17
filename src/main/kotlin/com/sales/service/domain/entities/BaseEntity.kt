package com.sales.service.domain.entities

import jakarta.persistence.Column
import jakarta.persistence.MappedSuperclass
import jakarta.persistence.PrePersist
import jakarta.persistence.PreUpdate
import java.time.LocalDateTime

@MappedSuperclass
open class BaseEntity {
    @Column(name = "created_at", updatable = false)
    var createdAt: LocalDateTime? = null
    @Column(name = "updated_at")
    var updatedAt: LocalDateTime? = null
    // JPA tự động gọi hàm này trước khi INSERT xuống database
    @PrePersist
    fun prePersist() {
        createdAt = LocalDateTime.now()
        updatedAt = LocalDateTime.now()
    }
    // JPA tự động gọi hàm này trước khi UPDATE xuống database
    @PreUpdate
    fun preUpdate() {
        updatedAt = LocalDateTime.now()
    }
}