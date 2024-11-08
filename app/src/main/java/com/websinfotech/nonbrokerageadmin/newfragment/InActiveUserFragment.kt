package com.websinfotech.nonbrokerageadmin.newfragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.websinfotech.nonbrokerageadmin.Adapter.ActiveIAdapter
import com.websinfotech.nonbrokerageadmin.Adapter.InActiveUserAdapter
import com.websinfotech.nonbrokerageadmin.Base.BaseFragment
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.ActiveAndInactiveUsers.ActiveAndInactiveRequest
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.featurerequest.FeatureListRequest
import com.websinfotech.nonbrokerageadmin.MVVM.ViewModel.MainViewModel
import com.websinfotech.nonbrokerageadmin.R
import com.websinfotech.nonbrokerageadmin.databinding.FragmentInActiveUserBinding
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject


@AndroidEntryPoint
class InActiveUserFragment(val inActiveUser : (String) -> Unit) : BaseFragment<FragmentInActiveUserBinding>() {
    @Inject
    lateinit var viewModel: MainViewModel

    private val inActiveUserAdapter by lazy {
        InActiveUserAdapter(onClick = {
            val action =
                CustomerManageFragmentDirections.actionCustomerManageFragmentToUserProfileFragment(it)
            findNavController().navigate(action)
        })
    }

    override fun getFragmentBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentInActiveUserBinding =FragmentInActiveUserBinding.inflate(layoutInflater)


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setAdapter()
        viewModel.activeInactiveUser(ActiveAndInactiveRequest("1"))
        viewModel.activeInactiveUserLiveData.observe(viewLifecycleOwner){
            if (it!=null){
                inActiveUserAdapter.submitList(it.inactive_users)
            }
        }

    }

    private fun setAdapter() {
        binding.recyclerActive.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerActive.adapter = inActiveUserAdapter
    }


}