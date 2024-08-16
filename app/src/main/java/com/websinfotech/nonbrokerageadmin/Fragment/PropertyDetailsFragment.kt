package com.websinfotech.nonbrokerageadmin.Fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.navigation.fragment.findNavController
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
import com.websinfotech.nonbrokerageadmin.extensions.load
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class PropertyDetailsFragment : BaseFragment<FragmentPropertyDetailsBinding>() {

    @Inject
    lateinit var viewModel: MainViewModel

//    private val args: UserProfileFragmentArgs by navArgs()

    private val args : PropertyDetailsFragmentArgs by navArgs()
    lateinit var flagStatus: String

    var listImages:MutableMap<ImageView,String> = mutableMapOf()
    override fun getFragmentBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentPropertyDetailsBinding  = FragmentPropertyDetailsBinding.inflate(layoutInflater)


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
//        val args: PropertyDetailsFragmentArgs by navArgs()



        binding.imgBackBtn.setOnClickListener {
            findNavController().navigate(R.id.action_propertyDetailsFragment_to_homeFragment)
        }



        viewModel.adminGetPropertyDetail(GetPropertyDetailRequest(args.propertyId,args.uid))



        viewModel.adminGetPropertyDetailLiveDate.observe(viewLifecycleOwner){
            val images = it.property_images ?: emptyList()


            binding.propertName.text = it.property_details.pr_name.toString()
            binding.tvLocation.text = it.property_details.state +""+it.property_details.city+""+it.property_details.address.toString()
            binding.tvRent.text = it.property_details.list_type.toString()
            binding.userName.text = it.user_details.fullname.toString()
            binding.tvRooms.text = it.property_details.total_rooms.toString()+" "+ "Rooms"
            binding.tvBedroom.text = it.property_details.bedroom.toString()+" "+ "Bed Room"
            binding.tvBathroom.text = it.property_details.bathroom.toString()+" "+ "BathRoom"
            binding.price.text = "Rs. "+it.property_details.price.toString()
            binding.location1.text = it.property_details.city_name+" "+it.property_details.state_name
            binding.location2.text = it.property_details.pincode.toString()
            binding.pricePermonth.text = "Rs "+it.property_details.price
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


                listImages[binding.bigImage] = images[0]
                listImages[binding.smallImage1] = images[1]
                listImages[binding.smallImage2] = images[2]
                listImages[binding.moreImg] = images[3]

                Glide.with(requireContext()).load(it.property_images[0]).into(binding.bigImage)
                Glide.with(requireContext()).load(it.property_images[1]).into(binding.smallImage1)
                Glide.with(requireContext()).load(it.property_images[2]).into(binding.smallImage2)
                Glide.with(requireContext()).load(it.user_details.profileimg[0]).into(binding.userImage)

                Glide.with(requireContext()).load(it.user_details.profileimg).placeholder(R.drawable.user_image).into(binding.userImage)
            }catch (e:Exception) {

            }



            binding.smallImage1.setOnClickListener {
                Glide.with(requireContext()).load(images[1]).into(binding.bigImage)
                Glide.with(requireContext()).load(images[0]).into(binding.smallImage1)
                swapImages(binding.bigImage, binding.smallImage1)
            }
            binding.smallImage2.setOnClickListener {
                Glide.with(requireContext()).load(images[2]).into(binding.bigImage)
                binding.smallImage2.load(images[1])
                swapImages(binding.bigImage, binding.smallImage2)
            }
            binding.moreImg.setOnClickListener {
                Glide.with(requireContext()).load(images[3]).into(binding.bigImage)
                swapImages(binding.bigImage, binding.moreImg)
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

    private fun swapImages(imageView1: ImageView, imageView2: ImageView) {
        val imageUrl1 = listImages[imageView1]
        val imageUrl2 = listImages[imageView2]

        if (imageUrl1 != null && imageUrl2 != null) {
            imageView1.load(imageUrl2)
            imageView2.load(imageUrl1)

            // Swap the entries in the map
            listImages[imageView1] = imageUrl2
            listImages[imageView2] = imageUrl1
        } else {
            // Handle the case where either image URL is null
            showErrorSnackBar("Unable to swap images", true)
        }
    }
    private fun ImageView.load(url: String?) {
        Glide.with(this.context).load(url).into(this)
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