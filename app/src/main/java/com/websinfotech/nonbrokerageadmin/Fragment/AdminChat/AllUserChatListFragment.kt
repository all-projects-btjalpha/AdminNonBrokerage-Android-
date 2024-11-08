package com.websinfotech.nonbrokerageadmin.Fragment.AdminChat

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.activity.OnBackPressedCallback
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.websinfotech.nonbrokerageadmin.Adapter.AdminChat.ChatUserAdapter
import com.websinfotech.nonbrokerageadmin.Base.BaseFragment
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.AdminChat.ChatUsers.AllChatUsersRequest
import com.websinfotech.nonbrokerageadmin.MVVM.ViewModel.MainViewModel
import com.websinfotech.nonbrokerageadmin.R
import com.websinfotech.nonbrokerageadmin.databinding.FragmentAllUserChatListBinding
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject


@AndroidEntryPoint
class AllUserChatListFragment : BaseFragment<FragmentAllUserChatListBinding>() {

    @Inject
    lateinit var mainViewModel: MainViewModel

    private val chatUserAdapter by lazy {
        ChatUserAdapter(
            onClick = {
                if(it.profile_img==null){
                    val action = AllUserChatListFragmentDirections.actionAllUserChatListFragmentToChatFragment3(it.auth_token,"",it.fullname,it.mobile)
                    findNavController().navigate(action)
                }else{
                    val action = AllUserChatListFragmentDirections.actionAllUserChatListFragmentToChatFragment3(it.auth_token,it.profile_img,it.fullname,it.mobile)
                    findNavController().navigate(action)
                }

            }
        )
    }


    override fun getFragmentBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentAllUserChatListBinding  = FragmentAllUserChatListBinding.inflate(layoutInflater)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        requireActivity().onBackPressedDispatcher.addCallback(viewLifecycleOwner, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                // Custom back navigation - navigate to customerManageFragment
                findNavController().navigate(R.id.action_allUserChatListFragment_to_customerManageFragment)
            }
        })

        binding.chatWithUser.apply {
            toolbarBack.visibility = View.GONE
            toolbarTitle.text = "Chat With Users"
        }



        setAdapter()
        chatUserApiCall()
        chatUserResponse()
    }

    private fun setAdapter(){
        binding.rvChatUser.apply {
            adapter = chatUserAdapter
            layoutManager = GridLayoutManager(requireContext(),2)
        }
    }
    private fun chatUserApiCall(){
        mainViewModel.chatUserFun(AllChatUsersRequest("e84598dd71eb99b8538f174f02e6196c"))
    }
    private fun chatUserResponse(){
        mainViewModel.chatUsersLiveData.observe(viewLifecycleOwner){
            chatUserAdapter.submitList(it.users)
        }
    }


}