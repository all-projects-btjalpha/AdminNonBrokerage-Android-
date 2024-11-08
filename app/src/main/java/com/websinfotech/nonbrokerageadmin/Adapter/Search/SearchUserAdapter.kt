package com.websinfotech.nonbrokerageadmin.Adapter.Search

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.SearchUser.User
import com.websinfotech.nonbrokerageadmin.R
import com.websinfotech.nonbrokerageadmin.databinding.ItemUserBinding

class SearchUserAdapter(val onClick: (String) -> Unit) :
    ListAdapter<User, SearchUserAdapter.MyViewHolder>(Diff) {
    inner class MyViewHolder(val binding: ItemUserBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(item: User) {
            Glide.with(binding.root).load(item.profileimg).placeholder(R.drawable.dealer_img)
                .error(R.drawable.dealer_img).into(binding.circleImageView)
            binding.tvUserName.text = item.name

            itemView.setOnClickListener {
                onClick(item.uid)
            }
        }
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): MyViewHolder {
        return MyViewHolder(
            ItemUserBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )
    }

    override fun onBindViewHolder(holder: SearchUserAdapter.MyViewHolder, position: Int) {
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