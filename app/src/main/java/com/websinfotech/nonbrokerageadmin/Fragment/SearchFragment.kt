package com.websinfotech.nonbrokerageadmin.Fragment

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.activity.OnBackPressedCallback
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.websinfotech.nonbrokerageadmin.Adapter.SearchItemAdapter
import com.websinfotech.nonbrokerageadmin.Base.BaseFragment
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.search.SearchRequest
import com.websinfotech.nonbrokerageadmin.MVVM.ViewModel.MainViewModel
import com.websinfotech.nonbrokerageadmin.R
import com.websinfotech.nonbrokerageadmin.databinding.FragmentSearchBinding
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class SearchFragment : BaseFragment<FragmentSearchBinding>() {

    @Inject
    lateinit var mainViewModel: MainViewModel
    private var searchKey =""
    private var bottomSheet: SearchFilterFragment? = null
    private var isBottomSheetShowing = false
    private val searchAdapter by lazy {
        SearchItemAdapter(onclick = {
             val action =SearchFragmentDirections.actionSearchFragmentToPropertyDetailsFragment(it.property_id,it.uid)
            findNavController().navigate(action)
        })
    }

    override fun getFragmentBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentSearchBinding = FragmentSearchBinding.inflate(layoutInflater)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.toolbarBack.setOnClickListener {
            findNavController().navigate(R.id.action_searchFragment_to_customerManageFragment)
        }
        requireActivity().onBackPressedDispatcher.addCallback(viewLifecycleOwner, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                // Custom back navigation - navigate to customerManageFragment
                findNavController().navigate(R.id.action_searchFragment_to_customerManageFragment)
            }
        })

        searchApiCall(searchKey)
        setAdapter()

        binding.etSearchBar.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {

            }

            override fun onTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {
                searchApiCall( p0.toString())
            }

            override fun afterTextChanged(p0: Editable?) {

            }
        })
        searchKey= binding.etSearchBar.text.toString()
        // Assuming this is within your Fragment or Activity
        binding.cvSearchFilter.setOnClickListener {
            if (isBottomSheetShowing) {
                // Dismiss the BottomSheet
                bottomSheet?.dismiss()
                isBottomSheetShowing = false
            } else {
                // Show the BottomSheet
                bottomSheet = SearchFilterFragment(clickOnFilter = {
                    searchApiCall(it)
                })
                bottomSheet?.show(childFragmentManager, SearchFilterFragment::class.java.simpleName)
                isBottomSheetShowing = true
            }
        }

        searchAPIResponse()

    }

    private fun searchAPIResponse() {
        mainViewModel.searchLiveData.observe(viewLifecycleOwner) { response ->

            // Check if the response is null
            if (response != null) {

                if (response.status == "success") {
                    searchAdapter.submitList(response.search_location_property.properties)
                } else {
                    // Handle other cases or errors here
                }
            } else {
                // Handle the case where 'response' is null
                // Maybe show a message to the user or log the issue
            }
        }
    }


    private fun searchApiCall(text: String) {
        mainViewModel.searchViewModel(SearchRequest("1",text))

    }

    private fun setAdapter() {
     binding.rvSearchResult.layoutManager = LinearLayoutManager(requireContext())
        binding.rvSearchResult.adapter = searchAdapter
    }


}