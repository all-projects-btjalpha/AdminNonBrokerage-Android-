package com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.approvedispproveprop

data class ActiveInactiveUserResponse(
    val active_users: List<ActiveUser>,
    val inactive_users: List<InactiveUser>,
    val msg: String,
    val status: String
) {
    data class ActiveUser(
        val fullname: String,
        val profileimg: String,
        val property_count: String,
        val uid: String
    )

    data class InactiveUser(
        val fullname: String,
        val profileimg: String,
        val property_count: String,
        val uid: String
    )
}