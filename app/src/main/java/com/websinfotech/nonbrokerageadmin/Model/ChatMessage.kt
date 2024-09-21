package com.websinfotech.nonbrokerageadmin.Model

data class ChatMessage(
    val senderId: String = "",
    val receiverId: String = "",
    val message: String = "",
    val timestamp: Long = 0L,
    val isAdmin: Boolean = false
)
