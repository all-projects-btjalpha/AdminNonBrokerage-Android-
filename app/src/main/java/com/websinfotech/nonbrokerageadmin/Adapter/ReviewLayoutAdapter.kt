package com.websinfotech.nonbrokerageadmin.Adapter


import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup

import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class ReviewLayoutAdapter : ListAdapter<Review, ReviewLayoutAdapter.MyViewHolder>(Diff) {

    inner class MyViewHolder(private val binding: LayoutReviewsUserDetailBinding): RecyclerView.ViewHolder(binding.root) {
        fun bind(model: GetSinglePropertyResponse.PropertyDetails.Review) {
            Log.d("ReviewLayoutAdapter", "Binding review: ${model.msg}")
            binding.tvReviewDetail.text = model.comment.toString()
            try {
                Glide.with(binding.root.context).load(model.profileimg).into(binding.imageUser)
            }catch (e:Exception){
                //
            }

            binding.tvTime.text = model.review_date?.let { formatDateTime(it) } ?: "Date not available"
//            binding.tvTime.text = model.reviewDate.toString()
            binding.tvUserName.text = model.fullname.toString()
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        return MyViewHolder(LayoutReviewsUserDetailBinding.inflate(LayoutInflater.from(parent.context), parent, false))
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        val review = getItem(position)
        holder.bind(review)
    }

    object Diff : DiffUtil.ItemCallback<GetSinglePropertyResponse.PropertyDetails.Review>() {
        override fun areItemsTheSame(oldItem: GetSinglePropertyResponse.PropertyDetails.Review, newItem: GetSinglePropertyResponse.PropertyDetails.Review): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: GetSinglePropertyResponse.PropertyDetails.Review, newItem: GetSinglePropertyResponse.PropertyDetails.Review): Boolean {
            return oldItem == newItem
        }
    }


    private fun formatDateTime(datetime: String): String {
        return try {
            val inputFormat = java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss", java.util.Locale.getDefault())
            val outputFormat = java.text.SimpleDateFormat("dd MMM yyyy, hh:mm a", java.util.Locale.getDefault())
            val date = inputFormat.parse(datetime)
            outputFormat.format(date ?: java.util.Date())
        } catch (e: Exception) {
            "Invalid date"
        }
    }
}
