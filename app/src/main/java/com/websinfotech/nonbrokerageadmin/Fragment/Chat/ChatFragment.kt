package com.nonbrokerage.Fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.websinfotech.nonbrokerageadmin.Adapter.Chat.ChatAdapter
import com.websinfotech.nonbrokerageadmin.Model.ChatMessage
import com.websinfotech.nonbrokerageadmin.databinding.FragmentChatBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class ChatFragment : Fragment() {

    private lateinit var auth: FirebaseAuth
    private lateinit var firestore: FirebaseFirestore
    private lateinit var binding: FragmentChatBinding
    private lateinit var chatAdapter: ChatAdapter
    private val messagesList = mutableListOf<ChatMessage>()
    private val currentUserId = "6SgL4gxT38QvgtxOmrWuislFjFJ3"

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        binding = FragmentChatBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupFirebase()
        setupChat()
    }

    private fun setupFirebase() {
        auth = FirebaseAuth.getInstance()
        firestore = FirebaseFirestore.getInstance()
    }

    private fun setupChat() {
        chatAdapter = ChatAdapter(currentUserId)
        binding.rvMessages.adapter = chatAdapter
        binding.rvMessages.layoutManager = LinearLayoutManager(requireContext())

        loadMessages()

        binding.btnSend.setOnClickListener {
            val messageText = binding.etMessage.text.toString()
            if (messageText.isNotBlank()) {
                sendMessage(messageText)
                binding.etMessage.text.clear()
            }
        }
    }

    private fun loadMessages() {
        firestore.collection("messages")
            .addSnapshotListener { snapshot, e ->
                if (e != null) {
                    return@addSnapshotListener
                }

                if (snapshot != null) {
                    messagesList.clear()
                    for (doc in snapshot.documents) {
                        val message = doc.toObject(ChatMessage::class.java)
                        message?.let { messagesList.add(it) }
                    }
                    chatAdapter.submitList(messagesList.toList())
                }
            }
    }

    private fun sendMessage(message: String) {
        val chatMessage = ChatMessage(
            senderId = currentUserId,
            receiverId = "user_id", // Specify the user ID you want to send the message to
            message = message,
            timestamp = System.currentTimeMillis(),
            isAdmin = true
        )
        firestore.collection("messages").add(chatMessage)
            .addOnSuccessListener {
                println("Admin message sent: $message")
            }
            .addOnFailureListener { e ->
                println("Error sending admin message: ${e.message}")
            }
    }
}

