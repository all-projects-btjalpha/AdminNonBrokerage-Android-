package com.websinfotech.nonbrokerageadmin.Model

import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.adminhome.FeaturedPropertyModel

data class AdminHomePageModel(
    val latest_users: List<LatestUser>,
    val msg: String,
    val properties: List<Property>,
    val status: String,
    val top_users: List<TopUser>,
    val featured_properties:List<FeaturedPropertyModel>
) {
    data class LatestUser(
        val fullname: String,
        val profileimg: String,
        val uid: String
    )

    data class Property(
        val address: String,
        val avg_rating: Any,
        val bathroom: String,
        val bedroom: String,
        val category: String,
        val city: String,
        val date: String,
        val facilities: List<String>,
        val featured: String,
        val id: String,
        val images: List<String>,
        val lats: String,
        val list_type: String,
        val longs: String,
        val phone_code: String,
        val phone_number: Any,
        val pincode: String,
        val pr_name: String,
        val price: String,
        val prop_desc: String,
        val property_id: String,
        val rating_count: String,
        val state: String,
        val status: String,
        val time: String,
        val total_rooms: String,
        val trash: String,
        val uid: String
    )

    data class TopUser(
        val name: String,
        val profileimg: Any,
        val property_count: String,
        val uid: String
    )
}