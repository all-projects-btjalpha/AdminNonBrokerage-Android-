package com.websinfotech.nonbrokerageadmin.Adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.search.SearchResponse.SearchLocationProperty.Property
import com.websinfotech.nonbrokerageadmin.R
import com.websinfotech.nonbrokerageadmin.databinding.LayoutFoundPropertiesBinding


class SearchItemAdapter (val onclick: (Property) -> Unit) : ListAdapter<Property, SearchItemAdapter.MyViewHolder>(diff) {
    inner  class MyViewHolder (val binding : LayoutFoundPropertiesBinding) : RecyclerView.ViewHolder(binding.root){
        var favoritList = 0
        fun bind(item : Property){
            Glide.with(binding.root.context).load(item.images[0]).placeholder(R.drawable.image27) .into(binding.searchImage)
            binding.tvPrice.text  = "₹ "+item.price
            binding.tvBridgeland.text=item.pr_name
            binding.tvLocationCitySearch.text = uppercaseLowerCase(item.city_name)+","
            binding.tvLocationStateSearch.text = uppercaseLowerCase(item.state_name)
            binding.propertyCategorySearch.text = item.category
            itemView.setOnClickListener {
                onclick(item)
            }



        }
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): MyViewHolder {
        return  MyViewHolder(LayoutFoundPropertiesBinding.inflate(LayoutInflater.from(parent.context),parent,false))
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        val item = getItem(position)
        holder.bind(item)
    }


    object diff : DiffUtil.ItemCallback<Property>() {
        override fun areItemsTheSame(oldItem: Property, newItem: Property): Boolean {
            return oldItem.property_id == newItem.property_id
        }

        override fun areContentsTheSame(oldItem: Property, newItem: Property): Boolean {
            return oldItem == newItem
        }
    }


    fun uppercaseLowerCase( text : String) : String {
        return   text.replaceFirstChar { it.uppercase() }.lowercase().replaceFirstChar { it.uppercase() }
    }
}



