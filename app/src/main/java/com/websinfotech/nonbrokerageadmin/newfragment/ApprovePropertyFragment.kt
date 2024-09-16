package com.websinfotech.nonbrokerageadmin.newfragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.websinfotech.nonbrokerageadmin.Adapter.ApprovedPropertyAdapter
import com.websinfotech.nonbrokerageadmin.Base.BaseFragment
import com.websinfotech.nonbrokerageadmin.Model.DemoModel
import com.websinfotech.nonbrokerageadmin.R
import com.websinfotech.nonbrokerageadmin.databinding.FragmentApprovePropertyBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class ApprovePropertyFragment : BaseFragment<FragmentApprovePropertyBinding>() {


    val adapter = ApprovedPropertyAdapter(onDemoModetClick = {
    })

    override fun getFragmentBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentApprovePropertyBinding = FragmentApprovePropertyBinding.inflate(layoutInflater)


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val demoList: MutableList<DemoModel> = mutableListOf()

// Adding items to the list
        demoList.add(DemoModel("Example1",""))
        demoList.add(DemoModel("Example2",""))

        setAdapter()

        adapter.submitList(demoList)
    }

    private fun setAdapter() {
        binding.rvProperty.layoutManager = LinearLayoutManager(requireContext())
        binding.rvProperty.adapter = adapter
    }
}