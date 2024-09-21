package com.websinfotech.nonbrokerageadmin.Fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.GridLayoutManager
import com.websinfotech.nonbrokerageadmin.Adapter.LatestUsersAdapter
import com.websinfotech.nonbrokerageadmin.Adapter.TopUserExploreAdapter
import com.websinfotech.nonbrokerageadmin.Adapter.TopUsersAdapter
import com.websinfotech.nonbrokerageadmin.Base.BaseFragment
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.latestuser.LatestUserRequest
import com.websinfotech.nonbrokerageadmin.MVVM.ViewModel.MainViewModel
import com.websinfotech.nonbrokerageadmin.Model.DemoModel
import com.websinfotech.nonbrokerageadmin.R
import com.websinfotech.nonbrokerageadmin.databinding.FragmentTopUserBinding
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject


@AndroidEntryPoint
class TopUserFragment : BaseFragment<FragmentTopUserBinding>() {
    @Inject
    lateinit var mainViewModel: MainViewModel

    private val topUserExploreAdapter by lazy {
       TopUserExploreAdapter(onClick = {
//           val action = TopUserFragmentDirections.actionTopUserFragmentToUserProfileFragment(it.uid)
//           findNavController().navigate(action)
       })
    }

    override fun getFragmentBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentTopUserBinding  = FragmentTopUserBinding.inflate(layoutInflater)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        mainViewModel.topUserExplore(LatestUserRequest("1"))
        mainViewModel.topUserExploreLiveData.observe(viewLifecycleOwner){
//            topUserExploreAdapter.submitList(it.top_users)
        }

//        binding.imgBackBtn.toolbarBack.setOnClickListener {
//            findNavController().navigateUp()
//        }
        settopUserAdapter()
    }

    private fun settopUserAdapter() {
        binding.rvTopExplore.apply {
            adapter = topUserExploreAdapter
            layoutManager = GridLayoutManager(requireContext(), 2)
        }
    }

}