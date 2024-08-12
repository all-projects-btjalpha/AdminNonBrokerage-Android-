package com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.latestuser

data class TopUserExploreResponse(
    val msg: String,
    val status: String,
    val top_users: List<TopUser>
) {
    data class TopUser(
        val auth_token: String,
        val fullname: String,
        val profileimg: String,
        val property_count: String
    )
}