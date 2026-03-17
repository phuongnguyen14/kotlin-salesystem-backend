package com.sales.service.app.controllers

import com.sales.service.app.response.BaseResponse
import com.sales.service.domain.exceptions.BusinessException
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.validation.FieldError
import org.springframework.web.bind.MethodArgumentNotValidException
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice

@RestControllerAdvice
class GlobalExceptionHandler {

    // Bắt lỗi nghiệp vụ (VD: ORDER_NOT_FOUND, PRODUCT_OUT_OF_STOCK...)
    @ExceptionHandler(BusinessException::class)
    fun handleBusinessException(ex: BusinessException): ResponseEntity<BaseResponse<Nothing>> {
        return ResponseEntity
            .status(HttpStatus.BAD_REQUEST)
            .body(BaseResponse.error(ex.code, ex.message ?: "Lỗi hệ thống"))
    }

    // Bắt lỗi validation (VD: quantity < 1, userId = null...)
    @ExceptionHandler(MethodArgumentNotValidException::class)
    fun handleValidationException(ex: MethodArgumentNotValidException): ResponseEntity<BaseResponse<Nothing>> {
        val errorMessages = ex.bindingResult.allErrors
            .map { error ->
                val fieldName = (error as? FieldError)?.field ?: "field"
                "$fieldName: ${error.defaultMessage}"
            }
            .joinToString(", ")

        return ResponseEntity
            .status(HttpStatus.BAD_REQUEST)
            .body(BaseResponse.error("VALIDATION_ERROR", errorMessages))
    }

    // Bắt tất cả các lỗi không mong đợi còn lại
    @ExceptionHandler(Exception::class)
    fun handleGeneralException(ex: Exception): ResponseEntity<BaseResponse<Nothing>> {
        return ResponseEntity
            .status(HttpStatus.INTERNAL_SERVER_ERROR)
            .body(BaseResponse.error("INTERNAL_ERROR", ex.message ?: "Lỗi hệ thống không xác định"))
    }
}
