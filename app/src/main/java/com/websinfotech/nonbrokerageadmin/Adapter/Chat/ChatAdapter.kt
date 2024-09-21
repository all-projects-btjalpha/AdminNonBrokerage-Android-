package com.websinfotech.nonbrokerageadmin.Adapter.Chat

import com.websinfotech.nonbrokerageadmin.Model.ChatMessage
import com.websinfotech.nonbrokerageadmin.databinding.ItemChatMessageBinding
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView


class ChatAdapter(private val currentUserId: String) :
    ListAdapter<ChatMessage, ChatAdapter.ChatViewHolder>(ChatDiffCallback()) {

    inner class ChatViewHolder(val binding: ItemChatMessageBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(message: ChatMessage) {
            // Check if the message is from the admin or a regular user
            if (message.isAdmin) {
                binding.tvMessageSent.text = message.message
                binding.tvMessageSent.visibility = View.VISIBLE
                binding.tvMessageReceived.visibility = View.GONE
            } else {
                // Normal user message handling
                if (message.senderId == currentUserId) {
                    binding.tvMessageSent.text = message.message
                    binding.tvMessageSent.visibility = View.VISIBLE
                    binding.tvMessageReceived.visibility = View.GONE
                } else {
                    binding.tvMessageReceived.text = message.message
                    binding.tvMessageReceived.visibility = View.VISIBLE
                    binding.tvMessageSent.visibility = View.GONE
                }
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ChatViewHolder {
        val binding =
            ItemChatMessageBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ChatViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ChatViewHolder, position: Int) {
        val message = getItem(position)
        holder.bind(message)
    }

    class ChatDiffCallback : DiffUtil.ItemCallback<ChatMessage>() {
        override fun areItemsTheSame(oldItem: ChatMessage, newItem: ChatMessage): Boolean {
            return oldItem.timestamp == newItem.timestamp // Assuming timestamp is unique
        }

        override fun areContentsTheSame(oldItem: ChatMessage, newItem: ChatMessage): Boolean {
            return oldItem == newItem
        }
    }
}
