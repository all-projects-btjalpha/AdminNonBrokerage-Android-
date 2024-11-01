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
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.websinfotech.nonbrokerageadmin.Adapter.ReviewLayoutAdapter
import com.websinfotech.nonbrokerageadmin.Base.BaseFragment
import com.websinfotech.nonbrokerageadmin.Base.MySharedPreferences
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.AllReview.AllReviewRequest
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.DeleteAPIs.DeleteRating.DeleteReviewRequest
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.propertydetail.GetPropertyDetailRequest
import com.websinfotech.nonbrokerageadmin.MVVM.ViewModel.MainViewModel
import com.websinfotech.nonbrokerageadmin.R
import com.websinfotech.nonbrokerageadmin.databinding.FragmentReviewBinding
import dagger.hilt.android.AndroidEntryPoint
import okhttp3.internal.filterList
import javax.inject.Inject

@AndroidEntryPoint
class ReviewFragment : BaseFragment<FragmentReviewBinding>() {

    val args: ReviewFragmentArgs by navArgs()

    private var page = 1
    private var totalCount = 0

    @Inject
    lateinit var viewModel: MainViewModel
    private val reviewLayoutAdapter by lazy {
        ReviewLayoutAdapter(onClick = {
            deleteReviewApiCall(it.rating_id)
        })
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



        setProperty()
        setReviewAdapter()
        setPagination()
        getAllReviewResponse()
        reviewListApiCall(page)



    }

    private fun setReviewAdapter() {
        binding.rvReview.apply {
            adapter = reviewLayoutAdapter
            layoutManager = LinearLayoutManager(requireContext())
        }
    }

    private fun setProperty(){
        viewModel.adminGetPropertyDetail(GetPropertyDetailRequest(args.propertyId,args.uid))
        viewModel.adminGetPropertyDetailLiveDate.observe(viewLifecycleOwner) { data ->
            try {
                Glide.with(requireContext()).load(data.property_images[0]).placeholder(R.drawable.image27).into(binding.prpImage)
                binding.tvPropertyName.text = data.property_details.pr_name.toString()
//            binding.avgRating.text = data.reviews[0].rating.toString()
                binding.adress1.text = data.property_details.city_name+" "+data.property_details.state_name.toString()
                binding.tvAppartment.text = data.property_details.list_type.toString()
            }catch (_:Exception){

            }



        }

    }


    private fun setPagination() {
        binding.rvReview.setOnScrollChangeListener { view, _, _, _, _ ->
            if (view?.canScrollVertically(RecyclerView.VERTICAL) == false) {
                if (reviewLayoutAdapter.currentList.size < totalCount) {
                    page++
                    reviewListApiCall(page)
                }
            }
        }
    }

    private fun getAllReviewResponse() {
        viewModel.allReviewLiveData.observe(viewLifecycleOwner) { response ->
            totalCount = response.total_reviews.toInt()

            val ratingsList = response.ratings
            if (ratingsList != null) {
                if (page > 1) {
                    val mList = reviewLayoutAdapter.currentList.toMutableList()
                    mList.addAll(ratingsList)
                    reviewLayoutAdapter.submitList(mList)
                } else {
                    reviewLayoutAdapter.submitList(ratingsList)
                }
            } else {
                // Handle the case where ratings is null, e.g., log an error or show a message
                Log.e("ReviewFragment", "Ratings are null")
            }
        }
    }


    private fun reviewListApiCall(page: Int) {
        viewModel.allReviewFun(AllReviewRequest(page.toString(), args.propertyId))
    }

    private fun deleteReviewApiCall(id: String) {
        viewModel.deleteReviewFun(DeleteReviewRequest(id))

        // Filter the current list, removing the item that matches the id
        val newList = reviewLayoutAdapter.currentList.filter { review ->
            review.rating_id != id
        }

        // Update the adapter with the new filtered list
        reviewLayoutAdapter.submitList(newList)
    }


}