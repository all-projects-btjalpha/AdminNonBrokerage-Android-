package com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.homepageadmin

data class HomePageAdminResponse(
    val active_user_count: String,
    val approved_property_count: String,
    val disapproved_property_count: String,
    val failed_payment_count: String,
    val featured_property_count: String,
    val inactive_user_count: String,
    val msg: String,
    val status: String,
    val success_payment_count: String,
    val total_failed_price: String,
    val total_success_price: String,
    val total_user_count: String
)