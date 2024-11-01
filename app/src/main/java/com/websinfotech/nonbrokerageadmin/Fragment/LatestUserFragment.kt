package com.websinfotech.nonbrokerageadmin.Fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.GridLayoutManager
import com.websinfotech.nonbrokerageadmin.Adapter.LatestUserExploreAdapter
import com.websinfotech.nonbrokerageadmin.Adapter.LatestUsersAdapter
import com.websinfotech.nonbrokerageadmin.Base.BaseFragment
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.latestuser.LatestUserRequest
import com.websinfotech.nonbrokerageadmin.MVVM.ViewModel.MainViewModel
import com.websinfotech.nonbrokerageadmin.Model.DemoModel
import com.websinfotech.nonbrokerageadmin.R
import com.websinfotech.nonbrokerageadmin.databinding.FragmentLatestUserBinding
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject
@AndroidEntryPoint
class LatestUserFragment : BaseFragment<FragmentLatestUserBinding>() {
    @Inject
    lateinit var viewModel: MainViewModel

    private val latestUsersAdapter by lazy {
        LatestUserExploreAdapter(onClick = {
//            val action = LatestUserFragmentDirections.actionLatestUserFragmentToUserProfileFragment(it.uid)
//            findNavController().navigate(action)
        })
    }
    private var demoList = ArrayList<DemoModel>().apply {
        add(DemoModel("",""))
        add(DemoModel("",""))
        add(DemoModel("",""))
        add(DemoModel("",""))
    }

    override fun getFragmentBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentLatestUserBinding = FragmentLatestUserBinding.inflate(layoutInflater)


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel.latestUserApi(LatestUserRequest("1"))
        viewModel.latestUserApiLiveData.observe(viewLifecycleOwner){
            latestUsersAdapter.submitList(it.users)
        }


        binding.imgBackBtn.toolbarBack.setOnClickListener {
            findNavController().navigateUp()
        }
        setLatestUserAdapter()

    }

    private fun setLatestUserAdapter() {
        binding.rvLatestUser.apply {
            adapter = latestUsersAdapter
            layoutManager = GridLayoutManager(requireContext(), 2)
        }

    }

}