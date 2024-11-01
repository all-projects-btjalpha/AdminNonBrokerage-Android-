package com.websinfotech.nonbrokerageadmin.Firebasechat.Adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.firestore.auth.User
import com.websinfotech.nonbrokerageadmin.Firebasechat.Model.Users
import com.websinfotech.nonbrokerageadmin.databinding.ItemUserListBinding

class UserListAdapter(val onClick :  (Users)-> Unit) : ListAdapter<Users,UserListAdapter.MyViewHolder>(Diff){
  inner  class MyViewHolder (val binding : ItemUserListBinding) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item : Users){
            binding.userName.text = item.username
            itemView.setOnClickListener {
                onClick(item)
            }
        }


    }
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): MyViewHolder {
        return  MyViewHolder(ItemUserListBinding.inflate(LayoutInflater.from(parent.context),parent,false))
    }

    override fun onBindViewHolder(holder: UserListAdapter.MyViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    object  Diff : DiffUtil.ItemCallback<Users>() {
        override fun areItemsTheSame(oldItem: Users, newItem: Users): Boolean {
            return  oldItem == newItem
        }

        override fun areContentsTheSame(oldItem: Users, newItem: Users): Boolean {
            return  oldItem == newItem
        }
    }

}