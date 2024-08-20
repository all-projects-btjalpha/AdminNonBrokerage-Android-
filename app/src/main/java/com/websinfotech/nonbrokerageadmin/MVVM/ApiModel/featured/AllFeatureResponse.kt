package com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.featured

data class AllFeatureResponse(
    val featured_property: FeaturedProperty,
    val msg: String,
    val status: String
)