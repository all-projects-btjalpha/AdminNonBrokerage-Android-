package com.websinfotech.nonbrokerageadmin.Adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.latestuser.LatestUserResponse
import com.websinfotech.nonbrokerageadmin.R
import com.websinfotech.nonbrokerageadmin.databinding.TopUserExploreBinding

class LatestUserExploreAdapter(val onClick: (LatestUserResponse.User) -> Unit) : ListAdapter<LatestUserResponse.User, LatestUserExploreAdapter.MyViewHolder>(
    Diff
) {

    inner class MyViewHolder(val binding: TopUserExploreBinding): RecyclerView.ViewHolder(binding.root) {

        fun bind(item: LatestUserResponse.User) {
            try {
                binding.textView5.text = item.name.toString()
                if(item.profileimg != "") {
                    Glide.with(binding.root.context).load(item.profileimg).placeholder(R.drawable.user_img).into(binding.circleImageView)
                }
            }catch (_:Exception){
                //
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
        holder.binding.topUserNumber.text = "# "+(position+1).toString()
    }

    object Diff: DiffUtil.ItemCallback<LatestUserResponse.User>() {
        override fun areItemsTheSame(oldItem: LatestUserResponse.User, newItem: LatestUserResponse.User): Boolean {
            return oldItem == newItem
        }

        override fun areContentsTheSame(oldItem: LatestUserResponse.User, newItem:LatestUserResponse.User): Boolean {
            return oldItem==newItem
        }

    }
}