package com.sales.service.config.security

import io.jsonwebtoken.*
import io.jsonwebtoken.io.Decoders
import io.jsonwebtoken.security.Keys
import org.slf4j.LoggerFactory
import org.springframework.beans.factory.annotation.Value
import org.springframework.security.core.Authentication
import org.springframework.stereotype.Component
import java.security.Key
import java.util.*

@Component
class JwtTokenProvider(
    @Value("\${jwt.secret}") private val jwtSecret: String,
    @Value("\${jwt.expiration}") private val jwtExpirationMs: Long
) {
    private val logger = LoggerFactory.getLogger(JwtTokenProvider::class.java)

    private val key: Key
        get() = Keys.hmacShaKeyFor(Decoders.BASE64.decode(jwtSecret))

    fun generateJwtToken(authentication: Authentication): String {
        val userPrincipal = authentication.principal as CustomUserDetails
        
        return Jwts.builder()
            .subject((userPrincipal.username))
            .issuedAt(Date())
            .expiration(Date((Date()).time + jwtExpirationMs))
            .signWith(key)
            .compact()
    }

    fun getUserNameFromJwtToken(token: String): String {
        return Jwts.parser()
            .verifyWith(key as javax.crypto.SecretKey)
            .build()
            .parseSignedClaims(token)
            .payload
            .subject
    }

    fun validateJwtToken(authToken: String): Boolean {
        try {
            Jwts.parser().verifyWith(key as javax.crypto.SecretKey).build().parseSignedClaims(authToken)
            return true
        } catch (e: MalformedJwtException) {
            logger.error("Invalid JWT token: {}", e.message)
        } catch (e: ExpiredJwtException) {
            logger.error("JWT token is expired: {}", e.message)
        } catch (e: UnsupportedJwtException) {
            logger.error("JWT token is unsupported: {}", e.message)
        } catch (e: IllegalArgumentException) {
            logger.error("JWT claims string is empty: {}", e.message)
        }
        return false
    }
}
