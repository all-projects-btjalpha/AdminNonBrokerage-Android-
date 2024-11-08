package com.websinfotech.nonbrokerageadmin.Fragment.AdminChat

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import androidx.recyclerview.widget.LinearLayoutManager
import com.bumptech.glide.Glide
import com.websinfotech.nonbrokerageadmin.Adapter.AdminChat.ChatWithUsersAdapter
import com.websinfotech.nonbrokerageadmin.Base.BaseFragment
import com.websinfotech.nonbrokerageadmin.Fragment.UserProfileFragmentArgs
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.AdminChat.FetchMessages.FetchMessagesRequest
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.AdminChat.SendMessages.SendMessagesRequest
import com.websinfotech.nonbrokerageadmin.MVVM.ViewModel.MainViewModel
import com.websinfotech.nonbrokerageadmin.R
import com.websinfotech.nonbrokerageadmin.databinding.FragmentChat2Binding
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class ChatFragment : BaseFragment<FragmentChat2Binding>() {

    @Inject
    lateinit var mainViewModel: MainViewModel

    private val chatAdapter by lazy {
        ChatWithUsersAdapter()
    }
    private val args: ChatFragmentArgs by navArgs()


    override fun getFragmentBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentChat2Binding  = FragmentChat2Binding.inflate(layoutInflater)


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.ivBack.setOnClickListener {
            findNavController().navigateUp()
        }


        binding.sendMessageButton.setOnClickListener {
            val messages = binding.chatMessageInput.text.toString().trim()
            if(messages.isNotEmpty()){
                sendMessages(messages)
                binding.chatMessageInput.text.clear()
                binding.chatRecyclerView.scrollToPosition(chatAdapter.itemCount - 1)
            }

        }

        CoroutineScope(Dispatchers.Main).launch {
            while (true) {
                delay(3000)
                fetchMessagesApiCall()
            }
        }


        setToolBar()
        setAdapter()
        fetchMessagesApiCall()
        fetchMessagesResponse()
    }

    private fun fetchMessagesApiCall(){
        mainViewModel.fetchMessagesFun(FetchMessagesRequest(args.userId))
    }
    private fun fetchMessagesResponse(){
        mainViewModel.fetchMessagesLiveData.observe(viewLifecycleOwner){
            chatAdapter.submitList(it.messages)

        }
    }
    private  fun sendMessages(messages : String){
        mainViewModel.sendMessagesFun(SendMessagesRequest(messages,args.userId))

    }
    private fun setAdapter(){
        binding.chatRecyclerView.apply {
            adapter = chatAdapter
            itemAnimator = null
            layoutManager = LinearLayoutManager(requireContext())
//            (layoutManager as LinearLayoutManager).reverseLayout = true
        }
    }
    private fun setToolBar(){
        try {
            Glide.with(requireContext()).load(args.UserImage).placeholder(R.drawable.dealer_img).error(R.drawable.dealer_img) .into(binding.chatUserImage)
            binding.tvChatUserName.text = args.UserName
            binding.tvChatUserNo.text = "+91 "+args.userPhoneNumber
            binding.ivCall.setOnClickListener {
                val phoneNumber = "tel:${args.userPhoneNumber}"
                val intent = Intent(Intent.ACTION_DIAL)
                intent.data = Uri.parse(phoneNumber)
                startActivity(intent)
            }
        }catch (_ : Exception){

        }

    }



}