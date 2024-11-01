package com.websinfotech.nonbrokerageadmin.Fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.websinfotech.nonbrokerageadmin.Adapter.ExplorePropertyAdapter
import com.websinfotech.nonbrokerageadmin.Adapter.FeatureRequestListAdapter
import com.websinfotech.nonbrokerageadmin.Base.BaseFragment
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.featurerequest.FeatureListRequest
import com.websinfotech.nonbrokerageadmin.MVVM.ViewModel.MainViewModel
import com.websinfotech.nonbrokerageadmin.R
import com.websinfotech.nonbrokerageadmin.databinding.FragmentFeaturedRequestListBinding
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class FeaturedRequestListFragment : BaseFragment<FragmentFeaturedRequestListBinding>() {
    @Inject
    lateinit var viewModel: MainViewModel

    private val featureRequestListAdapter by lazy {
        FeatureRequestListAdapter(onSearchClick ={
           // val action = FeaturedRequestListFragmentDirections.actionFeaturedRequestListFragmentToPropertyDetailsFragment(it.property_id,it.uid.toString())

        })
    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)


        setReviewAdapter()

        viewModel.featuredRequestList(FeatureListRequest("1"))
        viewModel.featuredRequestListLiveData.observe(viewLifecycleOwner){
            featureRequestListAdapter.submitList(it.featured_property_request.properties)
        }
    }

    private fun setReviewAdapter() {
        binding.rvfeatureUser.apply {
            adapter = featureRequestListAdapter
            layoutManager = LinearLayoutManager(requireContext())
        }
    }

    override fun getFragmentBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentFeaturedRequestListBinding = FragmentFeaturedRequestListBinding.inflate(layoutInflater)

}