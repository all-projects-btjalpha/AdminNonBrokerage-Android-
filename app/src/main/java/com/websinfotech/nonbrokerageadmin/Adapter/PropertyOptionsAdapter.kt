package com.websinfotech.nonbrokerageadmin.Adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.propertydetail.ViewParticularProperty
import com.websinfotech.nonbrokerageadmin.Model.DemoModel
import com.websinfotech.nonbrokerageadmin.databinding.LayoutHouseOptionsBinding
import com.websinfotech.nonbrokerageadmin.databinding.LayoutItemUsersBinding
import com.websinfotech.nonbrokerageadmin.databinding.ProfilePropertyLayoutBinding

class PropertyOptionsAdapter : ListAdapter<ViewParticularProperty.Property, PropertyOptionsAdapter.PropertyOptionsViewHolder>(Diff) {
    class PropertyOptionsViewHolder (private val binding : ProfilePropertyLayoutBinding) : RecyclerView.ViewHolder(binding.root){

        fun bind(demoModel: ViewParticularProperty.Property){

            binding.buildingName.text = demoModel.pr_name.toString()

            if(demoModel.property_images.size >= 4) {
                Glide.with(binding.root.context).load(demoModel.property_images[0]).into(binding.buildingImage)
            }


        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PropertyOptionsViewHolder {

        return  PropertyOptionsViewHolder(ProfilePropertyLayoutBinding.inflate(LayoutInflater.from(parent.context),parent,false))
    }

    override fun onBindViewHolder(holder: PropertyOptionsViewHolder, position: Int) {
        holder.bind(getItem(position))
    }


    object Diff : DiffUtil.ItemCallback<ViewParticularProperty.Property>() {
        override fun areItemsTheSame(oldItem: ViewParticularProperty.Property, newItem: ViewParticularProperty.Property): Boolean {
            return oldItem == newItem
        }

        override fun areContentsTheSame(oldItem: ViewParticularProperty.Property, newItem: ViewParticularProperty.Property): Boolean {
            return oldItem == newItem
        }
    }
}