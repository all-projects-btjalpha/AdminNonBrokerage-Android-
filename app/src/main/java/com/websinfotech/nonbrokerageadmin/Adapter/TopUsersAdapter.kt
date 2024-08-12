package com.websinfotech.nonbrokerageadmin.Adapter


import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.constraintlayout.motion.widget.MotionScene.Transition.TransitionOnClick
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.websinfotech.nonbrokerageadmin.Model.AdminHomePageModel.TopUser
import com.websinfotech.nonbrokerageadmin.Model.DemoModel
import com.websinfotech.nonbrokerageadmin.R
import com.websinfotech.nonbrokerageadmin.databinding.LayoutItemUsersBinding

class TopUsersAdapter(val onClick: (TopUser) -> Unit ) :
    ListAdapter<TopUser, TopUsersAdapter.MyViewHolder>(Diff) {

    inner class MyViewHolder(private val binding: LayoutItemUsersBinding) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: TopUser) {
            binding.tvName.text = item.name.toString()
            try {

                Glide.with(binding.root.context)
                    .load(item.profileimg)
                    .error(R.drawable.user_image)
                    .placeholder(R.drawable.user_image)
                    .into(binding.userImage)
            }catch (e:Exception){
                //
            }
            itemView.setOnClickListener {
                onClick(item)
//                onUserClickListener.userId(item.uid)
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

    object Diff : DiffUtil.ItemCallback<TopUser>() {
        override fun areItemsTheSame(oldItem: TopUser, newItem: TopUser): Boolean {
            return oldItem == newItem
        }

        override fun areContentsTheSame(oldItem: TopUser, newItem: TopUser): Boolean {
            return oldItem == newItem
        }
    }

    interface onClickUserIdTokeTopUserInterface{
        fun userId(userId : String)
    }
}