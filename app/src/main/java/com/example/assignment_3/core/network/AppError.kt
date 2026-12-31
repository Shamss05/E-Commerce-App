package com.example.assignment_3.core.network

import java.io.IOException

sealed class AppError(val message: String, val error: Throwable) {
    object InternetConnectionError : AppError("No internet connection.", IOException("No Internet"))
    class TimeoutError(error: Throwable) : AppError("Connection timed out. Please try again.", error)
    class SSLError(error: Throwable) : AppError("Secure connection failed.", error)
    class NetworkError(error: Throwable) : AppError("Network error occurred. Please check your connection.", error)

    class BadRequestError(message: String, error: Throwable) : AppError(message, error)
    class UnauthorizedError(message: String, error: Throwable) : AppError(message, error)
    class ForbiddenError(message: String, error: Throwable) : AppError(message, error)
    class NotFoundError(message: String, error: Throwable) : AppError(message, error)
    class ConflictError(message: String, error: Throwable) : AppError(message, error)
    class ValidationError(message: String, error: Throwable) : AppError(message, error)
    class TooManyRequestsError(message: String, error: Throwable) : AppError(message, error)
    class ClientError(val code: Int, message: String, error: Throwable) : AppError(message, error)

    class ServerError(val code: Int, message: String, error: Throwable) : AppError(message, error)
    class SerializationError(error: Throwable) : AppError("Failed to parse server response.", error)
    class UnknownError(message: String, error: Throwable) : AppError(message, error)
}
