package com.websinfotech.nonbrokerageadmin.Adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.exploreproperty.ExplorePropertyResponse
import com.websinfotech.nonbrokerageadmin.R
import com.websinfotech.nonbrokerageadmin.databinding.LayoutItemPropertyBinding
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.exploreproperty.ExplorePropertyResponse.Property

class ExplorePropertyAdapter (val onSearchClick:(Property)->Unit): ListAdapter<Property,   ExplorePropertyAdapter.MyViewHolder>(Diff) {

    inner class MyViewHolder(val binding: LayoutItemPropertyBinding): RecyclerView.ViewHolder(binding.root) {

        fun bind(item: Property) {

            // Handle clicks on the root view
            binding.root.setOnClickListener {
                onSearchClick(item)// Now this matches the expected type
            }
            try {
                binding.buildingName.text = item.pr_name
                binding.tvLocationCity.text = item.address
                binding.tvLocationState.text = item.state
                binding.ratingTv.text= item.avg_rating.toString()
                binding.tvLocationCity.text = item.city.toString()
                binding.ratingTv.text = item.avg_rating.toString()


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

    object Diff: DiffUtil.ItemCallback<Property>() {
        override fun areItemsTheSame(oldItem:Property, newItem: Property): Boolean {
            return oldItem == newItem
        }

        override fun areContentsTheSame(oldItem:Property, newItem: Property): Boolean {
            return oldItem==newItem
        }

    }

}