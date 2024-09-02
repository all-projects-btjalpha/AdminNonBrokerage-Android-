package com.websinfotech.nonbrokerageadmin.Fragment

import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import androidx.recyclerview.widget.LinearLayoutManager
import com.bumptech.glide.Glide
import com.websinfotech.nonbrokerageadmin.Adapter.ReviewLayoutAdapter
import com.websinfotech.nonbrokerageadmin.Base.BaseFragment
import com.websinfotech.nonbrokerageadmin.Base.MySharedPreferences
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.propertydetail.GetPropertyDetailRequest
import com.websinfotech.nonbrokerageadmin.MVVM.ViewModel.MainViewModel
import com.websinfotech.nonbrokerageadmin.R
import com.websinfotech.nonbrokerageadmin.databinding.FragmentReviewBinding
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class ReviewFragment : BaseFragment<FragmentReviewBinding>() {

    val args: ReviewFragmentArgs by navArgs()
    @Inject
    lateinit var viewModel: MainViewModel
    private val reviewLayoutAdapter by lazy {
        ReviewLayoutAdapter()
    }


    override fun getFragmentBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentReviewBinding = FragmentReviewBinding.inflate(layoutInflater)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)


        binding.imgBackBtn.setOnClickListener {

            findNavController().navigateUp()

        }

        setReviewAdapter()




        viewModel.adminGetPropertyDetail(GetPropertyDetailRequest(args.propertyId,args.uid))
        viewModel.adminGetPropertyDetailLiveDate.observe(viewLifecycleOwner) { data ->
            val reviews = data.reviews ?: emptyList()
            reviewLayoutAdapter.submitList(reviews)
            try {
                println(data.property_images[0])
                Glide.with(requireContext()).load(data.property_images[0]).placeholder(R.drawable.image27).into(binding.prpImage)
            }catch (e:Exception){

            }

            binding.tvPropertyName.text = data.property_details.pr_name.toString()
//            binding.avgRating.text = data.reviews[0].rating.toString()
            binding.adress1.text = data.property_details.city_name+" "+data.property_details.state_name.toString()
            binding.tvAppartment.text = data.property_details.list_type.toString()

        }
    }

    private fun setReviewAdapter() {
        binding.rvReview.apply {
            adapter = reviewLayoutAdapter
            layoutManager = LinearLayoutManager(requireContext())
        }
    }
}