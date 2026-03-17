package com.sales.service.domain.entities

import jakarta.persistence.*

@Entity
@Table(name = "users")
class User (

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,

    @Column(name = "username", unique = true)
    var username: String? = "",

    @Column(name = "email")
    var email: String? = "",

    @Column(name = "fullname")
    var fullname: String? = "",

    @Column(name = "password")
    var password: String? = ""

) : BaseEntity()