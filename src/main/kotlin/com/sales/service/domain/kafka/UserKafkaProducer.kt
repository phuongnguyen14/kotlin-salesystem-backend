package com.sales.service.domain.kafka

import org.springframework.kafka.core.KafkaTemplate
import org.springframework.stereotype.Component
import tools.jackson.databind.ObjectMapper

@Component
class UserKafkaProducer(
    private val kafkaTemplate: KafkaTemplate<String, String>,
    private val objectMapper: ObjectMapper
) {
    companion object {
        const val TOPIC_USER_SYNC = "sales.user.sync"
    }

    fun sendUserCreated(userId: Long, username: String?, email: String?, fullname: String?) {
        send(UserEvent(userId, username, email, fullname, "CREATED"))
    }

    fun sendUserUpdated(userId: Long, username: String?, email: String?, fullname: String?) {
        send(UserEvent(userId, username, email, fullname, "UPDATED"))
    }

    fun sendUserDeleted(userId: Long, username: String?, email: String?, fullname: String?) {
        send(UserEvent(userId, username, email, fullname, "DELETED"))
    }

    private fun send(event: UserEvent) {
        val message = objectMapper.writeValueAsString(event)
        kafkaTemplate.send(TOPIC_USER_SYNC, message)
        println("[Sales→Kafka] User ${event.action}: #${event.userId} — ${event.username}")
    }
}
