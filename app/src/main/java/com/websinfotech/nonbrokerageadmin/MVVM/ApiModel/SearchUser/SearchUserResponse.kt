package com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.SearchUser

data class SearchUserResponse(
    val msg: String,
    val status: String,
    val total_users: String,
    val users: List<User>
)
data class User(
    val mobile: String,
    val name: String,
    val profileimg: String,
    val uid: String
)