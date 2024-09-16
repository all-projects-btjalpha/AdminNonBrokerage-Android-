package com.websinfotech.nonbrokerageadmin.Fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.bumptech.glide.Glide
import com.websinfotech.nonbrokerageadmin.Adapter.AllFeaturedAdapter
import com.websinfotech.nonbrokerageadmin.Adapter.HomeFeaturedAdapter
import com.websinfotech.nonbrokerageadmin.Base.BaseFragment
import com.websinfotech.nonbrokerageadmin.MVVM.ViewModel.MainViewModel
import com.websinfotech.nonbrokerageadmin.R
import com.websinfotech.nonbrokerageadmin.databinding.FragmentFeaturedPropertiesBinding
import com.websinfotech.nonbrokerageadmin.extensions.load
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class FeaturedPropertiesFragment : BaseFragment<FragmentFeaturedPropertiesBinding>() {
    val adapter = AllFeaturedAdapter(onPropertyClick = {

    }, onFavoriteClick = {

    })

    @Inject
    lateinit var viewModel: MainViewModel

    override fun getFragmentBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentFeaturedPropertiesBinding = FragmentFeaturedPropertiesBinding.inflate(layoutInflater)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)


        setFeaturedPropertiesFragment()


        viewModel.featuredPropertyVM()

        viewModel.featuredPropertyLiveData.observe(viewLifecycleOwner) {
            adapter.submitList(it.featured_property.properties)
            binding.tvEstateCount.text = it.featured_property.properties.size.toString()
            println(it.featured_property.properties[0].images)
            Glide.with(requireContext()).load(it.featured_property.properties[0].images[1]).into(binding.featuredImg1)
            Glide.with(requireContext()).load(it.featured_property.properties[0].images[2]).into(binding.featuredImg2)
            Glide.with(requireContext()).load(it.featured_property.properties[0].images[3]).into(binding.featuredImg3)

//            binding.featuredImg1.load(it.featured_property.properties[0].images[3])
//            binding.featuredImg2.load(it.featured_property.properties[0].images[1])
//            binding.featuredImg3.load(it.featured_property.properties[0].images[2])
        }
        binding.searchBox.setOnClickListener {
            findNavController().navigate(R.id.action_featuredPropertiesFragment2_to_searchFragment)
        }

        binding.backButton.setOnClickListener {
            findNavController().navigateUp()
        }
    }

    private fun setFeaturedPropertiesFragment() {
        binding.rvFeatured.layoutManager = LinearLayoutManager(requireContext())
        binding.rvFeatured.adapter = adapter

    }
}