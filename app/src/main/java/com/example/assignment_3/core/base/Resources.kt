package com.example.assignment_3.core.base

import com.example.assignment_3.core.network.AppError

enum class Status {
    SUCCESS,
    ERROR,
    LOADING,
    INITIAL
}

sealed class Resources<out T>(
    val status: Status,
    val data: T?,
    val error: AppError?
) {
    class Initial<out T> : Resources<T>(Status.INITIAL, null, null)
    class Loading<out T> : Resources<T>(Status.LOADING, null, null)
    class Error<out T>(error: AppError?) : Resources<T>(Status.ERROR, null, error)
    class Success<out T>(data: T?) : Resources<T>(Status.SUCCESS, data, null)
}
