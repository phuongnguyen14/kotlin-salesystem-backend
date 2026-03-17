package com.sales.service.domain.entities

import jakarta.persistence.*
import java.math.BigDecimal

@Entity
@Table(name = "products")
class Product(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,

    @Column(nullable = false)
    var name: String = "",

    @Column(nullable = false)
    var price: BigDecimal = BigDecimal.ZERO,

    // Số lượng tồn kho
    @Column(nullable = false)
    var stockQuantity: Int = 0
) : BaseEntity()
