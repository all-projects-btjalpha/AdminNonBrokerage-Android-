package com.websinfotech.nonbrokerageadmin.Adapter


import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup

import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.websinfotech.nonbrokerageadmin.Base.DateFormat
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.AllReview.Rating
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.GetSinglePropertyResponse
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.propertydetail.GetPropertyDetailResponse
import com.websinfotech.nonbrokerageadmin.R
import com.websinfotech.nonbrokerageadmin.databinding.LayoutReviewsUserDetailBinding

class ReviewLayoutAdapter(val onClick : (Rating) -> Unit) : ListAdapter<Rating, ReviewLayoutAdapter.MyViewHolder>(Diff) {

    inner class MyViewHolder(val binding: LayoutReviewsUserDetailBinding): RecyclerView.ViewHolder(binding.root) {

        fun bind(item: Rating) {
            try {
                binding.tvReviewDetail.text = item.msg
                Glide.with(binding.root.context).load(item.profileimg)
                    .placeholder(R.drawable.dealer_img).error(R.drawable.dealer_img)
                    .into(binding.imageUser)
                binding.ratingVar.rating = item.rating.toFloat()
                binding.tvTime.text = DateFormat().formatDateTime(item.datetime) ?: "Date not available"
                binding.tvUserName.text = item.fullname.toString()
            } catch (_: Exception) {


            }

            binding.ivDelete.setOnClickListener {
                onClick(item)
            }


        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        return MyViewHolder(LayoutReviewsUserDetailBinding.inflate(LayoutInflater.from(parent.context), parent, false))
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        val review = getItem(position)
        holder.bind(review)
    }

    object Diff : DiffUtil.ItemCallback<Rating>() {
        override fun areItemsTheSame(oldItem: Rating, newItem: Rating): Boolean {
            return oldItem == newItem
        }

        override fun areContentsTheSame(oldItem: Rating, newItem: Rating): Boolean {
            return oldItem == newItem
        }
    }



}
