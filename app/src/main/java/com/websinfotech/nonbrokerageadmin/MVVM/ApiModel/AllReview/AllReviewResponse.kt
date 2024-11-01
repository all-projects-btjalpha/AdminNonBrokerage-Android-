package com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.AllReview

data class AllReviewResponse(
    val msg: String,
    val ratings: List<Rating>,
    val status: String,
    val total_reviews: String
)

data class Rating(
    val datetime: String,
    val fullname: String,
    val msg: String,
    val profileimg: String,
    val rating: String,
    val rating_id: String,
    val uid: String
)