package com.websinfotech.nonbrokerageadmin.Fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.websinfotech.nonbrokerageadmin.Adapter.LatestUsersAdapter
import com.websinfotech.nonbrokerageadmin.Adapter.PropertyListingAdapter
import com.websinfotech.nonbrokerageadmin.Adapter.TopUsersAdapter
import com.websinfotech.nonbrokerageadmin.Base.BaseFragment
import com.websinfotech.nonbrokerageadmin.MVVM.ViewModel.MainViewModel
import com.websinfotech.nonbrokerageadmin.Model.DemoModel
import com.websinfotech.nonbrokerageadmin.R
import com.websinfotech.nonbrokerageadmin.databinding.FragmentHomeBinding
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class HomeFragment : BaseFragment<FragmentHomeBinding>() {

    @Inject
    lateinit var viewModel: MainViewModel

    private val propertyListingAdapter by lazy { PropertyListingAdapter(
        onClick = {
            val action = HomeFragmentDirections.actionHomeFragmentToPropertyDetailsFragment(it)
            findNavController().navigate(action)
        }
    )}
    private val topUsersAdapter by lazy { TopUsersAdapter(
        onClick = {
            findNavController().navigate(R.id.action_homeFragment_to_userProfileFragment)
        }
    ) }
    private val latestUsersAdapter by lazy { LatestUsersAdapter() }
    private var demoList = ArrayList<DemoModel>().apply {
        add(DemoModel(""))
        add(DemoModel(""))
        add(DemoModel(""))
        add(DemoModel(""))
    }

    override fun getFragmentBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentHomeBinding = FragmentHomeBinding.inflate(layoutInflater)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setPropertyListingAdapter()
        setTopUsersAdapter()
        setTopUsersAdapter()
        setLatestUsersAdapter()

        binding.rvToolbar.setOnClickListener {
            findNavController().navigate(R.id.action_homeFragment_to_userProfileFragment)
        }

        viewModel.viewProperties()

        viewModel.viewPropertiesLiveData.observe(viewLifecycleOwner) {
            if(it.status == "success") {
                propertyListingAdapter.submitList(it.properties)
            }
        }



    }

    private fun setPropertyListingAdapter() {
        binding.rvProperty.apply {
            adapter = propertyListingAdapter
            layoutManager = GridLayoutManager(requireContext(), 2)
        }

    }

    private fun setTopUsersAdapter() {
        binding.rvTopUser.apply {
            adapter = topUsersAdapter
            layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        }
        topUsersAdapter.submitList(demoList)
    }

    private fun setLatestUsersAdapter() {
        binding.rvLatestUser.apply {
            adapter = latestUsersAdapter
            layoutManager =
                LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        }
        latestUsersAdapter.submitList(demoList)
    }

}