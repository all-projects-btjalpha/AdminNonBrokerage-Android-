package com.websinfotech.nonbrokerageadmin.Adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.resolveDefaults
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.viewproperty.Property
import com.websinfotech.nonbrokerageadmin.Model.AdminHomePageModel
import com.websinfotech.nonbrokerageadmin.R

import com.websinfotech.nonbrokerageadmin.databinding.LayoutItemPropertyBinding

class PropertyListingAdapter(val onClick : (AdminHomePageModel.Property) -> Unit)  : ListAdapter<AdminHomePageModel.Property,PropertyListingAdapter.MyViewHolder>(Diff) {
 inner class MyViewHolder( private val binding: LayoutItemPropertyBinding) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item : AdminHomePageModel.Property){
            itemView.setOnClickListener {
                onClick(item)
            }
//            if(item.status.toInt() == 1) {
//                binding.cvBuildingBg.setCardBackgroundColor(ContextCompat.getColor(binding.root.context,R.color.building_active))
//            }
//            else {
//                binding.cvBuildingBg.setCardBackgroundColor(ContextCompat.getColor(binding.root.context,R.color.building_deactive))
//            }

            try {
                binding.tvLocationState.text = item.state.toString()
                binding.tvLocationCity.text = item.city.toString()
                binding.ratingTv.text =item.rating_count.toString()
            }catch (e:Exception){
                //
            }


            if(item.images.size >= 4) {
                Glide.with(binding.root.context).load(item.images[0]).into(binding.buildingImage)
            }

            if(item.pr_name.isNotEmpty()) {
                binding.buildingName.text = item.pr_name
            }
            if(item.address.isNotEmpty()) {
                binding.tvLocationCity.text = item.address
            }

        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
       return  MyViewHolder(LayoutItemPropertyBinding.inflate(LayoutInflater.from(parent.context),parent,false))
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        holder.bind(getItem(position))

    }

    object Diff : DiffUtil.ItemCallback<AdminHomePageModel.Property>() {
        override fun areItemsTheSame(oldItem: AdminHomePageModel.Property, newItem: AdminHomePageModel.Property): Boolean {
            return oldItem == newItem
        }

        override fun areContentsTheSame(oldItem: AdminHomePageModel.Property, newItem: AdminHomePageModel.Property): Boolean {
            return  oldItem == newItem
        }
    }

}