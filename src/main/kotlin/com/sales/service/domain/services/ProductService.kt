package com.sales.service.domain.services

import com.sales.service.app.dtos.ProductRequest
import com.sales.service.domain.entities.Product
import com.sales.service.domain.exceptions.BusinessException
import com.sales.service.domain.exceptions.ErrorMessageSales
import com.sales.service.domain.repositories.ProductRepository
import org.springframework.stereotype.Service

@Service
open class ProductService(
    private val productRepository: ProductRepository
) {

    fun getAll(): List<Product> = productRepository.findAll()

    fun getById(id: Long): Product =
        productRepository.findById(id).orElseThrow {
            BusinessException(ErrorMessageSales.PRODUCT_NOT_FOUND)
        }

    fun create(request: ProductRequest): Product {
        val product = Product().apply {
            name = request.name
            price = request.price
            stockQuantity = request.stockQuantity
        }
        return productRepository.save(product)
    }

    fun update(id: Long, request: ProductRequest): Product {
        val product = getById(id)
        product.apply {
            name = request.name
            price = request.price
            stockQuantity = request.stockQuantity
        }
        return productRepository.save(product)
    }

    fun delete(id: Long) {
        val product = getById(id)
        productRepository.delete(product)
    }
}
