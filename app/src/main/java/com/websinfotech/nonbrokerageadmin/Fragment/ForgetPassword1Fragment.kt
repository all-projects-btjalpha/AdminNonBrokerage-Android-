package com.websinfotech.nonbrokerageadmin.Fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import com.websinfotech.nonbrokerageadmin.Base.BaseFragment
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.Login.LoginRequest
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.forget.AdminForgetEmailRequest
import com.websinfotech.nonbrokerageadmin.MVVM.ViewModel.MainViewModel
import com.websinfotech.nonbrokerageadmin.R
import com.websinfotech.nonbrokerageadmin.databinding.FragmentForgetPassword1Binding
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class ForgetPassword1Fragment : BaseFragment<FragmentForgetPassword1Binding>() {
    @Inject
    lateinit var  viewModel : MainViewModel


    override fun getFragmentBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentForgetPassword1Binding = FragmentForgetPassword1Binding.inflate(layoutInflater)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)


        binding.tvLoginBtn.setOnClickListener {
            val email = binding.etEmailAddress.text.toString()
            if(email.isEmpty()){
                showErrorSnackBar("Please enter email",false)
            }else{
                viewModel.adminForgetEmail(AdminForgetEmailRequest(email))
            }


//            viewModel.adminForgetEmailLiveData.observe(viewLifecycleOwner){
//             if (it.status=="success"){
//                 findNavController().navigate(R.id.action_forgetPassword1Fragment_to_fogetPass2Fragment)
//             }
//            }

        }
    }

}