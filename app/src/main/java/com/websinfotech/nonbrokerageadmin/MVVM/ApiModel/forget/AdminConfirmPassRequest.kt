package com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.forget

data class AdminConfirmPassRequest(
    val confirmPassword: String,
    val newPassword: String
)