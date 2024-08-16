package com.websinfotech.nonbrokerageadmin.Adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.websinfotech.nonbrokerageadmin.Model.AdminHomePageModel.LatestUser
import com.websinfotech.nonbrokerageadmin.R
import com.websinfotech.nonbrokerageadmin.databinding.LayoutItemUsersBinding

class LatestUsersAdapter(val onClicks: (LatestUser) -> Unit) :
    ListAdapter<LatestUser, LatestUsersAdapter.MyViewHolder>(Diff) {

    class MyViewHolder(val binding: LayoutItemUsersBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(item: LatestUser, onClicks: (LatestUser) -> Unit) {
            binding.tvName.text = item.fullname

            try {
                Glide.with(binding.root.context)
                    .load(item.profileimg.firstOrNull())
                    .error(R.drawable.user_image)
                    .placeholder(R.drawable.user_image)
                    .into(binding.userImage)
            } catch (e: Exception) {
                // Handle the exception (e.g., log the error)
            }

            itemView.setOnClickListener {
                onClicks(item)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        val binding = LayoutItemUsersBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return MyViewHolder(binding)
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        val item = getItem(position)
        holder.bind(item, onClicks)
    }

    object Diff : DiffUtil.ItemCallback<LatestUser>() {
        override fun areItemsTheSame(oldItem: LatestUser, newItem: LatestUser): Boolean {
            return oldItem == newItem // Assuming LatestUser has an 'id' property
        }

        override fun areContentsTheSame(oldItem: LatestUser, newItem: LatestUser): Boolean {
            return oldItem == newItem
        }
    }
}
