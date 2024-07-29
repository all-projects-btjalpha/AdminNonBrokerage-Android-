package com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.viewproperty

data class ViewPropertiesResponse(
    val msg: String,
    val properties: List<Property>,
    val status: String
)