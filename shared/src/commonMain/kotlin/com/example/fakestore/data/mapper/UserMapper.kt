package com.example.fakestore.data.mapper

import com.example.fakestore.data.remote.dto.UserDto
import com.example.fakestore.domain.model.User

fun UserDto.toDomain(): User = User(
    id = id,
    userName = username,
    email = email,
    firstName = name.firstname,
    lastName = name.lastname,
)