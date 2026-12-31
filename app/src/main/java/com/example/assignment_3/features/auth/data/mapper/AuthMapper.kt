package com.example.assignment_3.features.auth.data.mapper

import com.example.assignment_3.features.auth.data.models.AuthResponseDto
import com.example.assignment_3.features.auth.domain.entities.User

fun AuthResponseDto.toUser(): User = User(
    name = user?.name.orEmpty(),
    email = user?.email.orEmpty(),
    role = user?.role.orEmpty()
)
