package com.ayub.khosa.firebasechatappapplicationcompose.utils



sealed class FlowBackResponse<out T> {
    object Loading : FlowBackResponse<Nothing>()

    data class Success<out T>(
        val data: T
    ) : FlowBackResponse<T>()

    data class Error(
        val message: String
    ) : FlowBackResponse<Nothing>()
}