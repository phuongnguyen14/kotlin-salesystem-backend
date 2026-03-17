package com.sales.service.domain.exceptions

enum class ErrorMessageSales(override val messageText: String) : BaseErrorMessage {
    SUCCESS("Thành công"),
    ORDER_NOT_FOUND("Không tìm thấy đơn hàng"),
    PRODUCT_OUT_OF_STOCK("Sản phẩm đã hết hàng"),
    USER_NOT_FOUND("Không tìm thấy người dùng"),
    PRODUCT_NOT_FOUND("Không tìm thấy sản phẩm"),
    INVALID_CREDENTIALS("Tên đăng nhập hoặc mật khẩu không đúng"),
    USERNAME_ALREADY_EXISTS("Tên đăng nhập đã tồn tại"),

    ;

    val code: String
        get() = this.name
}
