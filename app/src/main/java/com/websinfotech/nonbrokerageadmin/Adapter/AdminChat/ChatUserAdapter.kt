package com.websinfotech.nonbrokerageadmin.Adapter.AdminChat

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.AdminChat.ChatUsers.User
import com.websinfotech.nonbrokerageadmin.R
import com.websinfotech.nonbrokerageadmin.databinding.ItemUserListBinding

class ChatUserAdapter(val onClick: (User) -> Unit) :
    ListAdapter<User, ChatUserAdapter.MyViewHolder>(Diff) {
    inner class MyViewHolder(val binding: ItemUserListBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(item: User) {
            try {
                Glide.with(binding.root).load(item.profile_img).placeholder(R.drawable.dealer_img).error(R.drawable.dealer_img).into(binding.imageViewUser)
                binding.userName.text = item.fullname
                binding.userPhone.text = "+91 "+item.mobile

            }catch (_: Exception){

            }

            itemView.setOnClickListener {
                onClick(item)
            }

        }

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        return MyViewHolder(
            ItemUserListBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        )
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        holder.bind(getItem(position))

    }


    object Diff : DiffUtil.ItemCallback<User>() {
        override fun areItemsTheSame(oldItem: User, newItem: User): Boolean {
            return oldItem == newItem
        }

        override fun areContentsTheSame(oldItem: User, newItem: User): Boolean {
            return oldItem == newItem
        }
    }

}
