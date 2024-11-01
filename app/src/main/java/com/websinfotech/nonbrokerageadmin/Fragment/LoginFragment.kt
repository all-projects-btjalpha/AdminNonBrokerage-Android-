package com.websinfotech.nonbrokerageadmin.Fragment

import android.os.Bundle
import android.text.InputType
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import com.websinfotech.nonbrokerageadmin.Base.BaseFragment
import com.websinfotech.nonbrokerageadmin.Base.MySharedPreferences
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.Login.LoginRequest
import com.websinfotech.nonbrokerageadmin.MVVM.ViewModel.MainViewModel
import com.websinfotech.nonbrokerageadmin.R
import com.websinfotech.nonbrokerageadmin.databinding.FragmentLoginBinding
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class LoginFragment : BaseFragment<FragmentLoginBinding>() {
    private var isPasswordVisible: Boolean = false

    @Inject
    lateinit var  viewModel : MainViewModel

    override fun getFragmentBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentLoginBinding  = FragmentLoginBinding.inflate(layoutInflater)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
          binding.tvShowPwd.setOnClickListener {
              togglePasswordVisibility()
          }

//
//        binding.tvForgotPwd.setOnClickListener {
//            findNavController().navigate(R.id.action_loginFragment_to_forgetPassword1Fragment)
//        }



        binding.tvLoginBtn.setOnClickListener {

            val email = binding.etEmailAddress.text.toString()
            val password = binding.etPassword.text.toString()


            if(email.isEmpty()){
               showErrorSnackBar("Please enter email",false)
            }else if(password.isEmpty()){
               showErrorSnackBar("Please enter password",false)
            }else{

                viewModel.loginViewModel(LoginRequest(email,password))
            }


//
//            viewModel.loginLiveData.observe(viewLifecycleOwner){
//                if(it.status=="success"){
//                    val sharedPrefs = MySharedPreferences(requireContext())
//                    sharedPrefs.setLoginStatus(true)
//                    val navController = findNavController()
//                    navController.navigate(R.id.action_loginFragment_to_homeFragment)
//
//                }
//            }

        }



    }

    private fun togglePasswordVisibility() {
        if (isPasswordVisible) {
            binding.etPassword.inputType =
                InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
            binding.tvShowPwd.text = "Show password"
        } else {
            binding.etPassword.inputType =
                InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD
            binding.tvShowPwd.text = "Hide password"
        }
        // Move cursor to the end of the text
        binding.etPassword.setSelection(binding.etPassword.text?.length ?: 0)
        isPasswordVisible = !isPasswordVisible
    }

}