package com.websinfotech.nonbrokerageadmin.Fragment

import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.GridLayoutManager
import com.websinfotech.nonbrokerageadmin.Adapter.ExplorePropertyAdapter
import com.websinfotech.nonbrokerageadmin.Adapter.TopUserExploreAdapter
import com.websinfotech.nonbrokerageadmin.Base.BaseFragment
import com.websinfotech.nonbrokerageadmin.MVVM.ViewModel.MainViewModel
import com.websinfotech.nonbrokerageadmin.R
import com.websinfotech.nonbrokerageadmin.databinding.FragmentExplorePropertyBinding
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint

class ExplorePropertyFragment : BaseFragment<FragmentExplorePropertyBinding>() {

    @Inject
    lateinit var mainViewModel: MainViewModel

    private val topPropertyExploreAdapter by lazy {
        ExplorePropertyAdapter(onSearchClick = {
            val action = ExplorePropertyFragmentDirections.actionExplorePropertyFragmentToPropertyDetailsFragment(it.property_id,it.uid)
            findNavController().navigate(action)
        }
        )
    }

    override fun getFragmentBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentExplorePropertyBinding = FragmentExplorePropertyBinding.inflate(inflater, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

//        binding.imgBackBtn.toolbarBack.setOnClickListener {
//            findNavController().navigate(R.id.action_explorePropertyFragment_to_homeFragment)
//        }

        mainViewModel.adminExploreProperty()
        mainViewModel.adminExplorePropertyLiveData.observe(viewLifecycleOwner) { response ->
            Log.d("ExplorePropertyResponse", response.toString()) // Check this log
            if (response != null) {
                topPropertyExploreAdapter.submitList(response.properties)
            }
        }

        setAdapterExploreProperty()
    }

    private fun setAdapterExploreProperty() {
        binding.rvTopExploreProperties.apply {
            adapter = topPropertyExploreAdapter
            layoutManager = GridLayoutManager(requireContext(), 2)
        }
    }
}


