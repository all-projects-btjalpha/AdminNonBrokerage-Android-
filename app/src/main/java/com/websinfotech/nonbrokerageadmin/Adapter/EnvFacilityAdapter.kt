package com.websinfotech.nonbrokerageadmin.Adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.websinfotech.nonbrokerageadmin.databinding.EnvfacitityBinding
import com.websinfotech.nonbrokerageadmin.databinding.LayoutItemUserBinding

class   EnvFacilityAdapter : ListAdapter<String, EnvFacilityAdapter.MyViewHolder>(Diff) {
    class MyViewHolder(private val binding: EnvfacitityBinding) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: String) {
            binding.tvCategoryHouse.text = item
        }
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): EnvFacilityAdapter.MyViewHolder {
        return MyViewHolder(
            EnvfacitityBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )
    }

    override fun onBindViewHolder(holder: EnvFacilityAdapter.MyViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    object Diff : DiffUtil.ItemCallback<String>() {
        override fun areItemsTheSame(oldItem: String, newItem: String): Boolean {
            return oldItem == newItem
        }

        override fun areContentsTheSame(oldItem: String, newItem: String): Boolean {
            return oldItem == newItem
        }
    }
}