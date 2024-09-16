package com.websinfotech.nonbrokerageadmin.Adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.exploreproperty.ExplorePropertyResponse
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.featurerequest.FeatureRequestListResponse.FeaturedPropertyRequest.Property
import com.websinfotech.nonbrokerageadmin.R
import com.websinfotech.nonbrokerageadmin.databinding.LayoutFeatureRequestListBinding

class FeatureRequestListAdapter(val onSearchClick:(Property)->Unit) : ListAdapter<Property, FeatureRequestListAdapter.MyViewHolder>(DiffCallback()) {

    inner class MyViewHolder(private val binding: LayoutFeatureRequestListBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(item: Property) {

            binding.root.setOnClickListener {
                onSearchClick(item)// Now this matches the expected type
            }
            try {
                binding.tvPropertyName.text = item.pr_name.toString()
                binding.tvPrice.text = "₹"+" " +item.price.toString() +"/" +item.plan_type.toString()
                binding.cityState.text = item.city_name.toString() +" "+item.state_name.toString() +" "+item.pincode.toString()
                binding.tvAddress1.text = item.address.toString()
                binding.tvBedroom.text = item.bedroom.toString() +"  BedRoom"
                binding.tvBathroom.text = item.bathroom.toString() +" BathRoom"
                binding.tvTotalRoom.text = item.total_rooms.toString() +" Rooms"
                binding.tvBalcony.text  = item.balcony.toString()+" Balcony"

                Glide.with(binding.root.context).load(item.images[0]).placeholder(R.drawable.user_img).into(binding.ivPropertyImage)

            }catch (e:Exception){

            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        val binding = LayoutFeatureRequestListBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return MyViewHolder(binding)
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class DiffCallback : DiffUtil.ItemCallback<Property>() {
        override fun areItemsTheSame(
            oldItem: Property,
            newItem: Property
        ): Boolean {
            return oldItem == newItem// Use a unique identifier for the item
        }

        override fun areContentsTheSame(
            oldItem: Property,
            newItem: Property
        ): Boolean {
            return oldItem == newItem // If the entire item object is used for comparison
        }
    }
}
