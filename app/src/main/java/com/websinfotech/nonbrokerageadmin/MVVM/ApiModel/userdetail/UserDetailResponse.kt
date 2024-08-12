package com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.userdetail

data class UserDetailResponse(
    val msg: String,
    val property_count: Int,
    val review_count: Int,
    val status: String,
    val user: User
) {
    data class User(
        val auth_token: String,
        val fullname: String,
        val profileimg: String
    )
}