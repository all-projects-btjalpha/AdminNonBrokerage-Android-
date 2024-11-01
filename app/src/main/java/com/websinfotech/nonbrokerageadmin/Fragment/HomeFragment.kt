package com.websinfotech.nonbrokerageadmin.Fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.websinfotech.nonbrokerageadmin.Adapter.HomeFeaturedAdapter
import com.websinfotech.nonbrokerageadmin.Adapter.HomeFilterOptionsAdapter
import com.websinfotech.nonbrokerageadmin.Adapter.LatestUsersAdapter
import com.websinfotech.nonbrokerageadmin.Adapter.PropertyListingAdapter
import com.websinfotech.nonbrokerageadmin.Adapter.TopUsersAdapter
import com.websinfotech.nonbrokerageadmin.Base.BaseFragment
import com.websinfotech.nonbrokerageadmin.MVVM.ViewModel.MainViewModel
import com.websinfotech.nonbrokerageadmin.Model.DemoModel
import com.websinfotech.nonbrokerageadmin.Model.FeaturedProperty
import com.websinfotech.nonbrokerageadmin.Model.HomeFilterModel
import com.websinfotech.nonbrokerageadmin.R
import com.websinfotech.nonbrokerageadmin.databinding.FragmentHomeBinding
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class HomeFragment : BaseFragment<FragmentHomeBinding>() {

    @Inject
    lateinit var viewModel: MainViewModel
    lateinit var uid : String


    private val homeFilterList = ArrayList<HomeFilterModel>().apply {
        add(HomeFilterModel("House"))
        add(HomeFilterModel("Apartment"))
        add(HomeFilterModel("House"))
        add(HomeFilterModel("Villa"))
        add(HomeFilterModel("Cottage"))
    }
    private val homeFilterOptionsAdapter by lazy {
        HomeFilterOptionsAdapter(onClick = {
//            if (it == "Pay rent") {
//                findNavController().navigate(R.id.action_homeFragment_to_payRentFragment)
//            }else{
//
//                val action = HomeFragmentDirections.actionHomeFragmentToSearchFragment(it)
//                findNavController().navigate(action)
//            }

        })
    }

//    private val featuredAdapter = HomeFeaturedAdapter(onFavoriteClick = {
//
//    },
//        onPropertyClick = {
//            val action = HomeFragmentDirections.actionHomeFragmentToPropertyDetailsFragment(it.property_id,it.uid)
//            findNavController().navigate(action)
//        })

//    private val propertyListingAdapter by lazy { PropertyListingAdapter(
//        onClick = {
//            val action = HomeFragmentDirections.actionHomeFragmentToPropertyDetailsFragment(it.property_id,it.uid)
//            findNavController().navigate(action)
//        }
//    )}
//    private val topUsersAdapter by lazy { TopUsersAdapter(
//        onClick = {
//             val action = HomeFragmentDirections.actionHomeFragmentToUserProfileFragment(it.uid)
//            findNavController().navigate(action)
//        }
//    )}

//    private val latestUsersAdapter by lazy { LatestUsersAdapter(
//        onClicks = {
//            val actions = HomeFragmentDirections.actionHomeFragmentToUserProfileFragment(it.uid)
//            findNavController().navigate(actions)
//        }
//    ) }

    override fun getFragmentBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentHomeBinding = FragmentHomeBinding.inflate(layoutInflater)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setHomeFilterAdapter()
        setPropertyListingAdapter()
        setTopUsersAdapter()
        setTopUsersAdapter()
        setLatestUsersAdapter()
        setFeaturedAdapter()

//        binding.rvToolbar.setOnClickListener {
////            findNavController().navigate(R.id.action_homeFragment_to_userProfileFragment)
//        }

//        binding.tvLatestExplore.setOnClickListener {
//            findNavController().navigate(R.id.action_homeFragment_to_latestUserFragment)
//        }

//        binding.tvTopExplore.setOnClickListener {
//            findNavController().navigate(R.id.action_homeFragment_to_topUserFragment)
//        }

//        binding.explorePropertyList.setOnClickListener {
//            findNavController().navigate(R.id.action_homeFragment_to_explorePropertyFragment)
//        }
//        viewModel.viewProperties()
        viewModel.homePageadmin()
        viewModel.adminHomePageModelLiveData.observe(viewLifecycleOwner){
//          topUsersAdapter.submitList(it.top_users)
//          latestUsersAdapter.submitList(it.latest_users)
//          propertyListingAdapter.submitList(it.properties)
//            featuredAdapter.submitList(it.featured_properties)
        }

        homeFilterOptionsAdapter.submitList(homeFilterList)


//        viewModel.viewPropertiesLiveData.observe(viewLifecycleOwner) {
//            if(it.status == "success") {
//                propertyListingAdapter.submitList(it.properties)
//            }
//        }

//        binding.featuredStateViewAll.setOnClickListener {
//            findNavController().navigate(R.id.action_homeFragment_to_featuredPropertiesFragment2)
//        }
    }

    private fun setHomeFilterAdapter() {
        binding.rvHomeFilter.apply {
            layoutManager =
                LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
            adapter = homeFilterOptionsAdapter
        }
    }

    private fun setPropertyListingAdapter() {
//        binding.rvProperty.apply {
//            adapter = propertyListingAdapter
//            layoutManager = GridLayoutManager(requireContext(), 2)
//        }
    }

    private fun setFeaturedAdapter() {
//        binding.rvFeaturedScroll.apply {
//            adapter = featuredAdapter
//            layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
//        }
    }

    private fun setTopUsersAdapter() {
//        binding.rvTopUser.apply {
//            adapter = topUsersAdapter
//            layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
//        }
    }

    private fun setLatestUsersAdapter() {
//        binding.rvLatestUser.apply {
//            adapter = latestUsersAdapter
//            layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
//        }
    }

}