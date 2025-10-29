package org.example.userapi.dao.entity

import io.micronaut.data.annotation.Id
import io.micronaut.data.annotation.MappedEntity
import io.micronaut.serde.annotation.Serdeable
import java.time.OffsetDateTime
import java.util.*

@Serdeable
@MappedEntity("users")
class UserEntity(

    @field:Id
    val id: UUID,
    val username: String,
    var password: String,
    val email: String,
    val createdAt: OffsetDateTime = OffsetDateTime.now(),
    var updatedAt: OffsetDateTime? = null
)
