package com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.latestuser

data class LatestUserResponse(
    val msg: String,
    val status: String,
    val users: List<User>
) {
    data class User(
        val name: String,
        val profileimg: String,
        val uid: String
    )
}