package com.websinfotech.nonbrokerageadmin.Adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.adminhome.FeaturedPropertyModel

import com.websinfotech.nonbrokerageadmin.databinding.LayoutFeaturedEstatesBinding

class HomeFeaturedAdapter(val onFavoriteClick : (FeaturedPropertyModel) -> Unit, val onPropertyClick : (FeaturedPropertyModel) -> Unit) : ListAdapter<FeaturedPropertyModel, HomeFeaturedAdapter.MyViewHolder>(Diff) {
    inner class MyViewHolder(val binding: LayoutFeaturedEstatesBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(model: FeaturedPropertyModel) {


            try {
                Glide.with(binding.root.context).load(model.images[0]).into(binding.buildingImage)
                binding.propertyName.text = model.pr_name
                binding.addressCity.text = model.city_name.toString()
                binding.addressState.text = model.state_name.toString()
                binding.priceTv.text = ("₹ " + model.price)
                binding.propertyCategory.text = model.category
                binding.ratingTv.text = model.rating_count.toString()

            }catch (e:Exception){

            }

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
        holder.bind(getItem(position))
    }


    object Diff : DiffUtil.ItemCallback<FeaturedPropertyModel>() {
        override fun areItemsTheSame(oldItem: FeaturedPropertyModel, newItem: FeaturedPropertyModel): Boolean {
            return oldItem == newItem
        }

        override fun areContentsTheSame(oldItem: FeaturedPropertyModel, newItem: FeaturedPropertyModel): Boolean {
            return oldItem == newItem
        }
    }


}