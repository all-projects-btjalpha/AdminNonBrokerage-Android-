package com.websinfotech.nonbrokerageadmin.Fragment

import android.os.Bundle
import android.text.InputType
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import com.websinfotech.nonbrokerageadmin.Base.BaseFragment
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.Login.LoginRequest
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.forget.AdminConfirmPassRequest
import com.websinfotech.nonbrokerageadmin.MVVM.ViewModel.MainViewModel
import com.websinfotech.nonbrokerageadmin.R
import com.websinfotech.nonbrokerageadmin.bottomsheet.PasswordChangeBottomsheetFragment
import com.websinfotech.nonbrokerageadmin.databinding.FragmentFogetPass2Binding
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class FogetPass2Fragment : BaseFragment<FragmentFogetPass2Binding>() {
    private var isPasswordNewVisible: Boolean = false
    private var isPasswordConVisible: Boolean = false

    @Inject
    lateinit var  viewModel : MainViewModel


    override fun getFragmentBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentFogetPass2Binding =FragmentFogetPass2Binding.inflate(layoutInflater)


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)



        binding.tvContinueBtn.setOnClickListener {
            val newPassword = binding.etNewPassAddress.text.toString()
            val confirmPassword = binding.etConfirmPass.text.toString()

            if(newPassword.isEmpty()){
                showErrorSnackBar("Please enter New Password",false)
            }else if(confirmPassword.isEmpty()){
                showErrorSnackBar("Please enter confirm Password",false)
            }else if (newPassword!=confirmPassword){
                showErrorSnackBar("Password Does not match ",false)
            }
            else{
                viewModel.adminForgetPassword(AdminConfirmPassRequest(newPassword,confirmPassword))

            }


//            viewModel.adminForgetPasswordLiveData.observe(viewLifecycleOwner){
//               if (it.status == "success"){
//                   PasswordChangeBottomsheetFragment(onFinishClick = {
//                     findNavController().navigate(R.id.action_fogetPass2Fragment_to_loginFragment)
//                   }).show(childFragmentManager,"PasswordChangeBottomsheetFragment")
//               }
//            }

        }


        binding.tvShownewPwd.setOnClickListener {
            toggleNewPassword()
        }

        binding.tvShowConfirmPwd.setOnClickListener {
            toggleConfirmPassword()
        }


    }

    private fun toggleNewPassword() {
        if (isPasswordNewVisible) {
            binding.etNewPassAddress.inputType =
                InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
            binding.tvShownewPwd.text = "Show password"
        } else {
            binding.etNewPassAddress.inputType =
                InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD
            binding.tvShownewPwd.text = "Hide password"
        }
        // Move cursor to the end of the text
        binding.etNewPassAddress.setSelection(binding.etNewPassAddress.text?.length ?: 0)
        isPasswordNewVisible = !isPasswordNewVisible
    }

    private fun toggleConfirmPassword() {
        if (isPasswordConVisible) {
            binding.etConfirmPass.inputType =
                InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
            binding.tvShowConfirmPwd.text = "Show password"
        } else {
            binding.etConfirmPass.inputType =
                InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD
            binding.tvShowConfirmPwd.text = "Hide password"
        }
        // Move cursor to the end of the text
        binding.etConfirmPass.setSelection(binding.etConfirmPass.text?.length ?: 0)
        isPasswordConVisible = !isPasswordConVisible
    }
}