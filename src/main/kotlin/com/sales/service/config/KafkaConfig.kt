package com.sales.service.config

import org.apache.kafka.clients.admin.NewTopic
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
open class KafkaConfig {

    // Tự động tạo topic khi app khởi động (nếu chưa tồn tại)
    @Bean
    open fun orderCreatedTopic(): NewTopic {
        return NewTopic("sales.order.created", 1, 1)
    }
}
