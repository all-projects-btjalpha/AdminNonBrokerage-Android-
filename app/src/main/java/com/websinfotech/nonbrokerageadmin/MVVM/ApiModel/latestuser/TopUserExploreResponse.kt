package com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.latestuser

data class TopUserExploreResponse(
    val msg: String,
    val status: String,
    val top_users: List<TopUser>
)