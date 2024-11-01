package com.websinfotech.nonbrokerageadmin.MVVM.ApproveOrDisapprove

data class ApproveOrDisapproveRequest(
    val approved: String,
    val property_id: String,
    val uid: String
)