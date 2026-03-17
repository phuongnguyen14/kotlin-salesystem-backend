package com.sales.service.app.response

data class BaseResponse<T>(
    val code: String,
    val message: String,
    val data: T? = null
) {
    companion object {
        fun <T> success(data: T? = null, message: String = "Thành công"): BaseResponse<T> {
            return BaseResponse(code = "SUCCESS", message = message, data = data)
        }

        fun <T> error(code: String, message: String): BaseResponse<T> {
            return BaseResponse(code = code, message = message, data = null)
        }
    }
}
