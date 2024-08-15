package com.websinfotech.nonbrokerageadmin.Adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.exploreproperty.ExplorePropertyResponse
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.latestuser.TopUserExploreResponse
import com.websinfotech.nonbrokerageadmin.R
import com.websinfotech.nonbrokerageadmin.databinding.LayoutItemPropertyBinding
import com.websinfotech.nonbrokerageadmin.databinding.TopUserExploreBinding

class ExplorePropertyAdapter : ListAdapter<ExplorePropertyResponse.Property, ExplorePropertyAdapter.MyViewHolder>(Diff) {

    inner class MyViewHolder(val binding: LayoutItemPropertyBinding): RecyclerView.ViewHolder(binding.root) {

        fun bind(item: ExplorePropertyResponse.Property) {
//            binding.textView5.text = item.pr_name.toString()
//            binding.tvNumberSold.text = item.city.toString()

            binding.buildingName.text = item.pr_name
            binding.buildingLocation.text = item.state.toString() +""+item.city.toString()
            try {
                Glide.with(binding.root.context).load(item.property_images[0]).placeholder(R.drawable.user_img).into(binding.buildingImage)
//                Glide.with(binding.root.context)
//                    .load(item.profileimg)
//                    .error(R.drawable.user_image)
//                    .placeholder(R.drawable.user_image)
//                    .into(binding.circleImageView)
            }catch (e:Exception){
                //
            }
        }

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        return MyViewHolder(LayoutItemPropertyBinding.inflate(LayoutInflater.from(parent.context),parent,false))
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        holder.bind(getItem(position))

    }

    object Diff: DiffUtil.ItemCallback<ExplorePropertyResponse.Property>() {
        override fun areItemsTheSame(oldItem: ExplorePropertyResponse.Property, newItem: ExplorePropertyResponse.Property): Boolean {
            return oldItem == newItem
        }

        override fun areContentsTheSame(oldItem:ExplorePropertyResponse.Property, newItem: ExplorePropertyResponse.Property): Boolean {
            return oldItem==newItem
        }

    }

}