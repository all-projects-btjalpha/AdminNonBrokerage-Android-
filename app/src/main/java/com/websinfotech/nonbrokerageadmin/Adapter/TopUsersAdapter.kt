package com.websinfotech.nonbrokerageadmin.Adapter


import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.constraintlayout.motion.widget.MotionScene.Transition.TransitionOnClick
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.websinfotech.nonbrokerageadmin.Model.DemoModel
import com.websinfotech.nonbrokerageadmin.databinding.LayoutItemUsersBinding

class TopUsersAdapter(val onClick: (DemoModel) -> Unit) :
    ListAdapter<DemoModel, TopUsersAdapter.MyViewHolder>(Diff) {

    inner class MyViewHolder(private val binding: LayoutItemUsersBinding) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: DemoModel) {
            itemView.setOnClickListener {
                onClick(item)
            }
        }
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): MyViewHolder {
        return MyViewHolder(
            LayoutItemUsersBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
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