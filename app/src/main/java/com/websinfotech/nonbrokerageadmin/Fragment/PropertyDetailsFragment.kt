package com.websinfotech.nonbrokerageadmin.Fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.navArgs
import com.bumptech.glide.Glide
import com.websinfotech.nonbrokerageadmin.Base.BaseFragment
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.addfeature.AddFeatureRename
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.deleteprop.DeletePropertyRequest
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.propertydetail.GetPropertyDetailRequest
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

//    private val args: UserProfileFragmentArgs by navArgs()

    private val args : PropertyDetailsFragmentArgs by navArgs()
    lateinit var flagStatus: String


    override fun getFragmentBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentPropertyDetailsBinding  = FragmentPropertyDetailsBinding.inflate(layoutInflater)


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
//        val args: PropertyDetailsFragmentArgs by navArgs()




        viewModel.adminGetPropertyDetail(GetPropertyDetailRequest(args.propertyId,args.uid))



        viewModel.adminGetPropertyDetailLiveDate.observe(viewLifecycleOwner){
            binding.propertName.text = it.property_details.pr_name.toString()
            binding.tvLocation.text = it.property_details.state +""+it.property_details.city+""+it.property_details.address.toString()
            binding.tvRent.text = it.property_details.list_type.toString()
            binding.userName.text = it.user_details.fullname.toString()
            binding.tvRooms.text = it.property_details.total_rooms.toString()+""+ "Rooms"
            binding.tvBedroom.text = it.property_details.bedroom.toString()+""+ "Bed Room"
            binding.tvBathroom.text = it.property_details.bathroom.toString()+""+ "BathRoom"
//            binding.tvBathroom.text = it.property_details.bathroom.toString()+""+ "Bed Room"



            if (it.property_details.status=="1"){
                binding.tvApprove.visibility = View.GONE
                binding.tvDisapprove.visibility = View.VISIBLE
            }

            if (it.property_details.status=="0"){
                binding.tvDisapprove.visibility = View.GONE
                binding.tvApprove.visibility = View.VISIBLE
            }


            try {
                Glide.with(requireContext()).load(it.property_images[0]).into(binding.bigImage)
                Glide.with(requireContext()).load(it.property_images[1]).into(binding.smallImage1)
                Glide.with(requireContext()).load(it.property_images[2]).into(binding.smallImage2)
                Glide.with(requireContext()).load(it.user_details.profileimg[0]).into(binding.userImage)

            }catch (e:Exception){

            }
        }

        val property = args.propertyId
        binding.tvApprove.setOnClickListener {
            loader.show()
            flagStatus = "1"
            viewModel.approveAndDisapproveLiveData(ApproveOrDisapproveRequest(flagStatus, args.propertyId))

        }
        flagStatus = property
        showButtons(flagStatus)

        binding.tvDisapprove.setOnClickListener {
            loader.show()
            flagStatus = "0"
            viewModel.approveAndDisapproveLiveData(ApproveOrDisapproveRequest(flagStatus,args.propertyId))
        }

        binding.tvDeleteFeature.setOnClickListener {
          viewModel.deleteProperty(DeletePropertyRequest(args.propertyId))
            viewModel.deletePropertyLiveData.observe(viewLifecycleOwner){
                if (it.status=="success"){
                    showErrorSnackBar("Deleted Successfully",false)
                }
            }
        }

        viewModel.approveOrDisapproveLiveData.observe(viewLifecycleOwner) {
            if(it.status == "success") {
                showErrorSnackBar("Status Changes successfully",false)
                loader.dismiss()
                showButtons(flagStatus)
            }
        }
        binding.tvMarkFeature.setOnClickListener {
           viewModel.adminAddFeature(AddFeatureRename(args.propertyId,"Yes"))
            viewModel.adminAddFeatureLiveData.observe(viewLifecycleOwner){
                if (it.status.equals("success")){
                    showErrorSnackBar("Property Featured Successfully",false)
                }
            }
        }

    }

    private fun showButtons(flagStatus: String) {
//        if(flagStatus == "1") {
//            binding.tvApprove.visibility = View.GONE
//            binding.tvDisapprove.visibility = View.VISIBLE
//        }
//        else {
//            binding.tvDisapprove.visibility = View.GONE
//            binding.tvApprove.visibility = View.VISIBLE
//        }
    }

}