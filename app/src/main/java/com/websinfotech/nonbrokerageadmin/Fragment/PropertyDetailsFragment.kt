package com.websinfotech.nonbrokerageadmin.Fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.navArgs
import com.bumptech.glide.Glide
import com.websinfotech.nonbrokerageadmin.Base.BaseFragment
import com.websinfotech.nonbrokerageadmin.MVVM.ApproveOrDisapprove.ApproveOrDisapproveRequest
import com.websinfotech.nonbrokerageadmin.MVVM.ViewModel.MainViewModel
import com.websinfotech.nonbrokerageadmin.R
import com.websinfotech.nonbrokerageadmin.databinding.FragmentPropertyDetailsBinding
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class PropertyDetailsFragment : BaseFragment<FragmentPropertyDetailsBinding>() {

    @Inject
    lateinit var viewModel: MainViewModel
    lateinit var flagStatus: String


    override fun getFragmentBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentPropertyDetailsBinding  = FragmentPropertyDetailsBinding.inflate(layoutInflater)


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val args: PropertyDetailsFragmentArgs by navArgs()


        val property = args.property
        binding.tvApprove.setOnClickListener {
            loader.show()
            flagStatus = "1"
            viewModel.approveAndDisapproveLiveData(ApproveOrDisapproveRequest(flagStatus, property.property_id))

        }
        flagStatus = property.status
        showButtons(flagStatus)

        binding.tvDisapprove.setOnClickListener {
            loader.show()
            flagStatus = "0"
            viewModel.approveAndDisapproveLiveData(ApproveOrDisapproveRequest(flagStatus,property.property_id))
        }


        viewModel.approveOrDisapproveLiveData.observe(viewLifecycleOwner) {
            if(it.status == "success") {
                showErrorSnackBar("Status Changes successfully",false)
                loader.dismiss()
                showButtons(flagStatus)
            }
        }
        binding.tvMarkFeature.setOnClickListener {

        }

        if(property.property_images.size >= 4) {
            Glide.with(requireContext()).load(property.property_images[0]).into(binding.bigImage)

        }
    }

    private fun showButtons(flagStatus: String) {
        if(flagStatus == "1") {
            binding.tvApprove.visibility = View.GONE
            binding.tvDisapprove.visibility = View.VISIBLE
        }
        else {
            binding.tvDisapprove.visibility = View.GONE
            binding.tvApprove.visibility = View.VISIBLE
        }
    }

}