package com.websinfotech.nonbrokerageadmin.Adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.websinfotech.nonbrokerageadmin.Model.DemoModel
import com.websinfotech.nonbrokerageadmin.databinding.LayoutHouseOptionsBinding
import com.websinfotech.nonbrokerageadmin.databinding.LayoutItemUsersBinding

class PropertyOptionsAdapter : ListAdapter<DemoModel, PropertyOptionsAdapter.PropertyOptionsViewHolder>(Diff) {
    class PropertyOptionsViewHolder (private val binding : LayoutHouseOptionsBinding) : RecyclerView.ViewHolder(binding.root){

        fun bind(demoModel: DemoModel){

        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PropertyOptionsViewHolder {

        return  PropertyOptionsViewHolder(LayoutHouseOptionsBinding.inflate(LayoutInflater.from(parent.context),parent,false))
    }

    override fun onBindViewHolder(holder: PropertyOptionsViewHolder, position: Int) {
        holder.bind(getItem(position))
    }


    object Diff : DiffUtil.ItemCallback<DemoModel>() {
        override fun areItemsTheSame(oldItem: DemoModel, newItem: DemoModel): Boolean {
            return oldItem == newItem
        }

        override fun areContentsTheSame(oldItem: DemoModel, newItem: DemoModel): Boolean {
            return oldItem == newItem
        }
    }
}