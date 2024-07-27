package com.websinfotech.nonbrokerageadmin.Fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.websinfotech.nonbrokerageadmin.Adapter.PropertyListingAdapter
import com.websinfotech.nonbrokerageadmin.Adapter.PropertyOptionsAdapter
import com.websinfotech.nonbrokerageadmin.Base.BaseFragment
import com.websinfotech.nonbrokerageadmin.R
import com.websinfotech.nonbrokerageadmin.databinding.FragmentUserProfileBinding


class UserProfileFragment : BaseFragment<FragmentUserProfileBinding>() {

    private val propertyOptionsAdapter by lazy {
        PropertyOptionsAdapter()
    }


    override fun getFragmentBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentUserProfileBinding  = FragmentUserProfileBinding.inflate(layoutInflater)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)







    }

}