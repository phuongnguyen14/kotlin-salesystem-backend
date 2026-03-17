package com.sales.service.domain.exceptions

class BusinessException(val error: BaseErrorMessage) : RuntimeException(error.messageText) {
    val code: String = (error as? Enum<*>)?.name ?: "UNKNOWN_ERROR"
}
