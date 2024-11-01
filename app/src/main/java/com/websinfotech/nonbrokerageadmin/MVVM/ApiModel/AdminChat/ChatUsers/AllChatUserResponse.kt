package com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.AdminChat.ChatUsers

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

data class AllChatUserResponse(
    val status: String,
    val users: List<User>
)
@Parcelize
data class User(
    val auth_token: String,
    val fullname: String,
    val mobile: String,
    val profile_img: String
) : Parcelable
