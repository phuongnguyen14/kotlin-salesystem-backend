package com.sales.service.domain.entities

import jakarta.persistence.*
import java.math.BigDecimal

@Entity
@Table(name = "orders")
class Order(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    var user: User? = null,

    @Column(nullable = false)
    var totalAmount: BigDecimal = BigDecimal.ZERO,

    // PENDING, APPROVED, REJECTED, RETURN_REQUESTED
    @Column(nullable = false)
    var status: String = "PENDING"
) : BaseEntity() {

    // Mối quan hệ danh sách chi tiết đơn hàng (1 Đơn - Nhiều chi tiết)
    @OneToMany(mappedBy = "order", cascade = [CascadeType.ALL], orphanRemoval = true)
    var items: MutableList<OrderItem> = mutableListOf()
}
