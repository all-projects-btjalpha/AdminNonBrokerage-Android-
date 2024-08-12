package com.websinfotech.nonbrokerageadmin.Adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.websinfotech.nonbrokerageadmin.Model.AdminHomePageModel.LatestUser
import com.websinfotech.nonbrokerageadmin.Model.DemoModel
import com.websinfotech.nonbrokerageadmin.R
import com.websinfotech.nonbrokerageadmin.databinding.LayoutItemUsersBinding

class LatestUsersAdapter : ListAdapter<LatestUser, LatestUsersAdapter.MyViewHolder>(Diff) {
    class MyViewHolder(val binding: LayoutItemUsersBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(item: LatestUser) {
              binding.tvName.text = item.fullname


               try {

                   Glide.with(binding.root.context)
                       .load(item.profileimg.firstOrNull())
                       .error(R.drawable.user_image)
                       .placeholder(R.drawable.user_image)
                       .into(binding.userImage)
               }catch (e:Exception){
                   //
               }
        }

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        return MyViewHolder(
            LayoutItemUsersBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {

        holder.bind(getItem(position))
    }

    object Diff : DiffUtil.ItemCallback<LatestUser>() {
        override fun areItemsTheSame(oldItem: LatestUser, newItem: LatestUser): Boolean {
            return oldItem == newItem
        }

        override fun areContentsTheSame(oldItem: LatestUser, newItem: LatestUser): Boolean {
            return oldItem == newItem
        }
    }
}