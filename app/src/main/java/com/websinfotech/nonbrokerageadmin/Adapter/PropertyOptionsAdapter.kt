package com.websinfotech.nonbrokerageadmin.Adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.propertydetail.ViewParticularProperty
import com.websinfotech.nonbrokerageadmin.R
import com.websinfotech.nonbrokerageadmin.databinding.ProfilePropertyLayoutBinding

class PropertyOptionsAdapter(private val onClick: (ViewParticularProperty.Property) -> Unit) :
    ListAdapter<ViewParticularProperty.Property, PropertyOptionsAdapter.PropertyOptionsViewHolder>(Diff) {

    class PropertyOptionsViewHolder(private val binding: ProfilePropertyLayoutBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(property: ViewParticularProperty.Property, onClick: (ViewParticularProperty.Property) -> Unit) {
            binding.buildingName.text = property.pr_name.toString()
            binding.ivVerify.visibility = View.VISIBLE

            if (property.property_images.isNotEmpty()) {
                Glide.with(binding.root.context)
                    .load(property.property_images[0])
                    .into(binding.buildingImage)
            }

            try {
                binding.buildingLocation.text = property.address.toString()
                binding.rating.text = property.avg_rating.toString()
                if (property.status =="1"){
                    binding.ivVerify.setImageResource(R.drawable.tickmark)
                }else{
                    binding.ivVerify.setImageResource(R.drawable.verified)
                }
            }
            catch (e:Exception){

            }

            itemView.setOnClickListener {
                onClick(property)
            }
        }
    }


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PropertyOptionsViewHolder {
        val binding = ProfilePropertyLayoutBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return PropertyOptionsViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PropertyOptionsViewHolder, position: Int) {
        val item = getItem(position)
        holder.bind(item, onClick)
    }

    object Diff : DiffUtil.ItemCallback<ViewParticularProperty.Property>() {
        override fun areItemsTheSame(oldItem: ViewParticularProperty.Property, newItem: ViewParticularProperty.Property): Boolean {
            return oldItem.id == newItem.id // Assuming 'id' is a unique identifier
        }

        override fun areContentsTheSame(oldItem: ViewParticularProperty.Property, newItem: ViewParticularProperty.Property): Boolean {
            return oldItem == newItem
        }
    }
}
