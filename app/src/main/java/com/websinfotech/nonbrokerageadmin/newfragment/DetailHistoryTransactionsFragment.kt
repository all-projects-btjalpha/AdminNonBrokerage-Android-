package com.websinfotech.nonbrokerageadmin.newfragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.websinfotech.nonbrokerageadmin.Adapter.DetaiTransactionAdapter
import com.websinfotech.nonbrokerageadmin.Adapter.PaymentAdapter
import com.websinfotech.nonbrokerageadmin.Base.BaseFragment
import com.websinfotech.nonbrokerageadmin.MVVM.ViewModel.MainViewModel
import com.websinfotech.nonbrokerageadmin.R
import com.websinfotech.nonbrokerageadmin.databinding.FragmentDetailHistoryTransactionsBinding
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class DetailHistoryTransactionsFragment : BaseFragment<FragmentDetailHistoryTransactionsBinding>() {

    private lateinit var paymentAdapter: DetaiTransactionAdapter
    @Inject
    lateinit var viewModel : MainViewModel


    override fun getFragmentBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentDetailHistoryTransactionsBinding =FragmentDetailHistoryTransactionsBinding.inflate(layoutInflater)


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.commonToolbar.toolbarBack.setOnClickListener {
            findNavController().navigateUp()
        }


        //payment history api
        viewModel.paymentHistoryGet()
        viewModel.paymentHistoryGetLiveData.observe(viewLifecycleOwner){
            if (it.status=="success"){
                paymentAdapter.submitList(it.payment_history)
            }
            else{

                binding.llNoPaymentHistory.visibility=View.VISIBLE
                binding.recyclerDetailTransaction.visibility=View.GONE
            }
        }



        paymentAdapter = DetaiTransactionAdapter()
        binding.recyclerDetailTransaction.apply {
            layoutManager = LinearLayoutManager(requireContext()) // or GridLayoutManager, StaggeredGridLayoutManager as per your need
            adapter = paymentAdapter
        }
    }
}