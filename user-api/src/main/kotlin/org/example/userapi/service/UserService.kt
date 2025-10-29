package org.example.userapi.service

import jakarta.inject.Singleton
import org.example.userapi.contracts.UserCreateRequest
import org.example.userapi.dao.entity.UserEntity
import org.example.userapi.dao.repository.UserRepository
import java.util.UUID

@Singleton
class UserService(private val userRepository: UserRepository) {

    fun create(req: UserCreateRequest) {
        userRepository.save(UserEntity(
            id = UUID.randomUUID(),
            username = req.username,
            password = req.password,
            email = req.email,
        ))
    }
}

