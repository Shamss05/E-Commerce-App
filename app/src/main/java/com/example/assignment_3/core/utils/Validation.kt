package com.example.assignment_3.core.utils

private val EMAIL_REGEX = Regex(
    "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
)

fun String.isValidEmail(): Boolean {
    return this.isNotBlank() && EMAIL_REGEX.matches(this)
}

fun String.isValidPassword(): Boolean {
    return this.isNotBlank() && this.length >= 6
}

fun String.isValidName(): Boolean {
    return this.isNotBlank() && this.trim().length >= 3
}

private val PHONE_REGEX = Regex("^01[0125][0-9]{8}$")

fun String.isValidPhone(): Boolean {
    return this.isNotBlank() && PHONE_REGEX.matches(this)
}

private val PRODUCT_ID_REGEX = Regex("^[a-zA-Z0-9_-]{1,64}$")

fun String.isValidProductId(): Boolean {
    return PRODUCT_ID_REGEX.matches(this)
}
