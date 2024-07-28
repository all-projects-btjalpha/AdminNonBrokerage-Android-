package com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.Login

data class LoginResponse(
    val msg: String,
    val status: String,
    val userdata: Userdata
)

data class Userdata(
    val email: String,
    val mobile: String,
    val name: String,
    val uid: String
)