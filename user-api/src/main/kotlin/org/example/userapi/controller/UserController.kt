package org.example.userapi.controller

import io.micronaut.http.MediaType
import io.micronaut.http.annotation.Controller
import io.micronaut.http.annotation.Post
import io.micronaut.validation.Validated
import jakarta.validation.Valid
import org.example.userapi.contracts.UserCreateRequest
import org.example.userapi.service.UserService

@Controller("/api/v1/users")
@Validated
class UserController(private val userService: UserService) {

    @Post(consumes = [MediaType.APPLICATION_JSON])
    fun createUser(@Valid request: UserCreateRequest) {
        userService.create(request)
    }
}