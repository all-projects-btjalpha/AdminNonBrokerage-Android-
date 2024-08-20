package com.websinfotech.nonbrokerageadmin.Adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.latestuser.TopUser
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.latestuser.TopUserExploreResponse

import com.websinfotech.nonbrokerageadmin.R
import com.websinfotech.nonbrokerageadmin.databinding.TopUserExploreBinding

class TopUserExploreAdapter(val onClick: (TopUser) -> Unit) : ListAdapter<TopUser, TopUserExploreAdapter.MyViewHolder>(Diff) {

    inner class MyViewHolder(val binding: TopUserExploreBinding): RecyclerView.ViewHolder(binding.root) {

        fun bind(item: TopUser) {
            binding.textView5.text = item.fullname.toString()
            binding.tvNumberSold.text = item.property_count.toString()
            try {
                Glide.with(binding.root.context).load(item.profileimg).placeholder(R.drawable.user_img).into(binding.circleImageView)
            }catch (e:Exception){

            }

            binding.root.setOnClickListener {
                onClick(item)
            }
        }

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        return MyViewHolder(TopUserExploreBinding.inflate(LayoutInflater.from(parent.context),parent,false))
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        holder.bind(getItem(position))

    }

    object Diff: DiffUtil.ItemCallback<TopUser>() {
        override fun areItemsTheSame(oldItem: TopUser, newItem: TopUser): Boolean {
            return oldItem == newItem
        }

        override fun areContentsTheSame(oldItem: TopUser, newItem: TopUser): Boolean {
            return oldItem==newItem
        }

    }

}