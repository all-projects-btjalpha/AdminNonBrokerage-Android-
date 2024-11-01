package com.websinfotech.nonbrokerageadmin.Fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import com.websinfotech.nonbrokerageadmin.Base.BaseFragment
import com.websinfotech.nonbrokerageadmin.Base.MySharedPreferences
import com.websinfotech.nonbrokerageadmin.R
import com.websinfotech.nonbrokerageadmin.databinding.FragmentSplash2Binding
import kotlinx.coroutines.DelicateCoroutinesApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch


class SplashFragment : BaseFragment<FragmentSplash2Binding>() {
    override fun getFragmentBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentSplash2Binding  = FragmentSplash2Binding.inflate(layoutInflater)


    @OptIn(DelicateCoroutinesApi::class)
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)



//        GlobalScope.launch(Dispatchers.Main) {
//            delay(2000)
//
//            val sharedPrefs = MySharedPreferences(requireContext())
//            val isLoggedIn = sharedPrefs.getLoginStatus()
//            if (isLoggedIn){
//              //  findNavController().navigate(R.id.action_splashFragment_to_homeFragment)
//                findNavController().navigate(R.id.action_splashFragment_to_paymentFragment)
//            }else {
//                findNavController().navigate(R.id.action_splashFragment_to_loginFragment)
//            }
//        }


    }

}