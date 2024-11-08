package com.websinfotech.nonbrokerageadmin.Fragment

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.activity.OnBackPressedCallback
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.GridLayoutManager
import com.websinfotech.nonbrokerageadmin.Adapter.Search.SearchUserAdapter
import com.websinfotech.nonbrokerageadmin.Base.BaseFragment
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.SearchUser.searchUserRequest
import com.websinfotech.nonbrokerageadmin.MVVM.ViewModel.MainViewModel
import com.websinfotech.nonbrokerageadmin.R
import com.websinfotech.nonbrokerageadmin.databinding.FragmentSearchBinding
import com.websinfotech.nonbrokerageadmin.databinding.FragmentSearchUserBinding
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class SearchUserFragment : BaseFragment<FragmentSearchUserBinding>() {

    @Inject
    lateinit var mainViewModel: MainViewModel

    private val searchUserAdapter by lazy {
        SearchUserAdapter(onClick = {
            val action = SearchUserFragmentDirections.actionSearchUserFragmentToUserProfileFragment(it)
            findNavController().navigate(action)
        })
    }


    override fun getFragmentBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentSearchUserBinding = FragmentSearchUserBinding.inflate(layoutInflater)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.toolbarBack.setOnClickListener {
            findNavController().navigate(R.id.action_searchUserFragment_to_customerManageFragment)
        }


        requireActivity().onBackPressedDispatcher.addCallback(viewLifecycleOwner, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                // Custom back navigation - navigate to customerManageFragment
                findNavController().navigate(R.id.action_searchUserFragment_to_customerManageFragment)
            }
        })


        binding.etSearchBar.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {

            }

            override fun onTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {
                searchUserApiCall(p0.toString())
            }

            override fun afterTextChanged(p0: Editable?) {

            }
        })

        searchUserAdapter()
        searchUserApiCall("")
    }


    private fun searchUserAdapter() {
        binding.rvSearchUser.apply {
            adapter = searchUserAdapter
            layoutManager = GridLayoutManager(requireContext(), 2)
        }
    }

    private fun searchUserApiCall(search: String) {
        mainViewModel.getSearchUserViewModel(searchUserRequest("1", search))
        mainViewModel.searchUserLiveData.observe(viewLifecycleOwner) {

            searchUserAdapter.submitList(it.users)
        }
    }


}