package com.websinfotech.nonbrokerageadmin.Adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.websinfotech.nonbrokerageadmin.Model.FeaturedProperty
import com.websinfotech.nonbrokerageadmin.databinding.LayoutFeaturedEstatesBinding

class HomeFeaturedAdapter(val onFavoriteClick : (FeaturedProperty) -> Unit, val onPropertyClick : (FeaturedProperty) -> Unit) : ListAdapter<FeaturedProperty, HomeFeaturedAdapter.MyViewHolder>(Diff) {
    inner class MyViewHolder(val binding: LayoutFeaturedEstatesBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(model: FeaturedProperty) {
            Glide.with(binding.root.context).load(model.images[0]).into(binding.buildingImage)
            binding.propertyName.text = model.pr_name
            binding.address.text = model.address
            binding.priceTv.text = ("₹ " + model.price)
            binding.propertyCategory.text = model.category
            binding.heartIcon.setOnClickListener {
                onFavoriteClick(model)
            }
            binding.root.setOnClickListener {
                onPropertyClick(model)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
       return  MyViewHolder(LayoutFeaturedEstatesBinding.inflate(LayoutInflater.from(parent.context),parent,false))
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
//        holder.bind(getItem(position))
    }


    object Diff : DiffUtil.ItemCallback<FeaturedProperty>() {
        override fun areItemsTheSame(oldItem: FeaturedProperty, newItem: FeaturedProperty): Boolean {
            return oldItem == newItem
        }

        override fun areContentsTheSame(oldItem: FeaturedProperty, newItem: FeaturedProperty): Boolean {
            return oldItem == newItem
        }
    }


}