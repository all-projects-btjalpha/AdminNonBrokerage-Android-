package com.websinfotech.nonbrokerageadmin.Adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.ActiveAndInactiveUsers.InactiveUser

import com.websinfotech.nonbrokerageadmin.R
import com.websinfotech.nonbrokerageadmin.databinding.LayoutActiveInactiveUserBinding

class InActiveUserAdapter(val onClick : (String) -> Unit ) : ListAdapter<InactiveUser, InActiveUserAdapter.MyViewHolder>(Diff) {

    inner class MyViewHolder(val binding: LayoutActiveInactiveUserBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(model: InactiveUser) {
            binding.tvName.text = model.fullname
            binding.tvTotalPropertyCount.text = "Total Property" +" "+model.property_count.toString()
            Glide.with(binding.root.context).load(model.profileimg).placeholder(R.drawable.profile_account).into(binding.ivProfileimg)
            itemView.setOnClickListener {
                onClick(model.uid)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        return MyViewHolder(LayoutActiveInactiveUserBinding.inflate(LayoutInflater.from(parent.context), parent, false))
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    object Diff : DiffUtil.ItemCallback<InactiveUser>() {
        override fun areItemsTheSame(oldItem: InactiveUser, newItem: InactiveUser): Boolean {
            return oldItem == newItem// Replace with actual unique identifier
        }

        override fun areContentsTheSame(oldItem: InactiveUser, newItem: InactiveUser): Boolean {
            return oldItem == newItem
        }
    }
}
