package org.example.userapi.contracts

import io.micronaut.core.annotation.Introspected
import io.micronaut.serde.annotation.Serdeable
import jakarta.validation.constraints.Min

@Serdeable
@Introspected
data class UserCreateRequest(
    @field:Min(5)
    val username: String,
    val password: String,
    val email: String
)