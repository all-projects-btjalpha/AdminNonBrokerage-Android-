package com.websinfotech.nonbrokerageadmin.Fragment

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.core.content.ContextCompat
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import androidx.recyclerview.widget.LinearLayoutManager
import com.bumptech.glide.Glide
import com.websinfotech.nonbrokerageadmin.Adapter.EnvFacilityAdapter
import com.websinfotech.nonbrokerageadmin.Adapter.ReviewLayoutAdapter
import com.websinfotech.nonbrokerageadmin.Base.BaseFragment
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.addfeature.AddFeatureRename
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.deleteprop.DeletePropertyRequest
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.propertydetail.GetPropertyDetailRequest
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.propertydetail.GetPropertyDetailResponse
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


    private val envFacilityAdapter by lazy { EnvFacilityAdapter() }

    private var phone_number: String? = null
    private var featured: String? = "No"
    private val args: PropertyDetailsFragmentArgs by navArgs()
    private val listImages: MutableMap<ImageView, String> = mutableMapOf()

    private var flagStatus = "0"

    private val imageMap = mutableMapOf<ImageView, String>()

    override fun getFragmentBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentPropertyDetailsBinding =
        FragmentPropertyDetailsBinding.inflate(inflater, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setListeners()
        setupAdapters()
        fetchData()
        observeLiveData()
        setupImageClickListeners()
        approveOrDisapproveClickListeners()
        setFacilityAdapter()

    }

    private fun setListeners() {
        binding.toolbarBack.setOnClickListener {
            findNavController().navigateUp()
        }

        binding.cvEditProperty.setOnClickListener {
            val action =
                PropertyDetailsFragmentDirections.actionPropertyDetailsFragmentToEditPropertyFragment(
                    args.uid, args.propertyId
                )
            findNavController().navigate(action)
        }




        binding.tvCheckReviews.setOnClickListener {
            val action =
                PropertyDetailsFragmentDirections.actionPropertyDetailsFragmentToReviewFragment(
                    args.propertyId,
                    adminId
                )
            findNavController().navigate(action)
        }



        onClickListener()
    }

    private fun onClickListener() {
        binding.openWhatsapp.setOnClickListener {
            openWhatsApp()
        }
        binding.tvDeleteFeature.setOnClickListener {
            deleteProperty()
        }
        binding.tvMarkFeature.setOnClickListener {
            toggleFeatured()
        }
    }

    private fun setupAdapters() {
        binding.rvEnvFacilities.apply {
            adapter = envFacilityAdapter
            layoutManager =
                LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        }

    }

    private fun fetchData() {
        viewModel.adminGetPropertyDetail(GetPropertyDetailRequest(args.propertyId, args.uid))
    }

    private fun observeLiveData() {
        viewModel.adminGetPropertyDetailLiveDate.observe(viewLifecycleOwner) { data ->
            data?.let {
                if(it.status == "success") {
                    updateUI(it)
                    loadImages(it.property_images, it.user_details.profileimg)
                }
                else{
                    showErrorSnackBar("Api Failed,Data not found",false)
                }
            }
        }

        viewModel.approveOrDisapproveLiveData.observe(viewLifecycleOwner) {
            it?.let {
                if (it.status == "success") {
                    flagStatus = if (flagStatus == "1") "0" else "1"

                    showErrorSnackBar("Status changed successfully", false)
                } else {
                    showErrorSnackBar("Failed to change status", true)
                }
            }
        }

        viewModel.deletePropertyLiveData.observe(viewLifecycleOwner) { response ->
            if (response.status == "success") {
                showErrorSnackBar("Deleted Successfully", false)
                findNavController().navigateUp()
            }
        }
    }

    private fun updateUI(data: GetPropertyDetailResponse) {
        // Update property details
        binding.apply {

            //approveOrDisapprove
            if (data.property_details.status == "1") {
                tvApprove.visibility = View.GONE
                tvDisapprove.visibility = View.VISIBLE
            }
            else {
                tvApprove.visibility = View.VISIBLE
                tvDisapprove.visibility = View.GONE
            }


            //Owner Details
            Glide.with(requireContext()).load(data.user_details.profileimg)
                .placeholder(R.drawable.profile_account).error(R.drawable.profile_account)
                .into(binding.profileUserImage)
            tvOwnerName.text = data.user_details.fullname
            tvOwnerPhone.text = data.user_details.mobile

            // property Address
            tvAddress1.text = data.property_details.address
            tvAddressLine2.text = data.property_details.address2

            //Availability
            propertyAvailability.text = data.property_details.avail_from



            //  Property Description
            binding.tvPropertyDescription.text = data.property_details.prop_desc

            // Public Facilities
            envFacilityAdapter.submitList(data.env_facilities ?: emptyList())
            // Property Details


            propertyCategory.text = data.property_details.category
            buildingName.text = data.property_details.pr_name
            propertyAddress.text =
                "${data.property_details.city_name}, ${data.property_details.state_name}"
            propertyPrice.text = "₹ ${data.property_details.price}"
            tvMonthOrYear.text = data.property_details.plan_type
            tvAddressLine2.text = data.property_details.address2
            tvBedroom.text = "${data.property_details.bedroom} Bedroom"
            tvBathroom.text = "${data.property_details.bathroom} Bathroom"
            tvTotalRoom.text = "${data.property_details.total_rooms} Rooms"
            tvBalcony.text = "${data.property_details.balcony} Balcony"
            nortSouth.text = data.property_details.facing
            tvSecurityDeposit.text = data.property_details.secure_deposit
            propertyAvailability.text = data.property_details.avail_from

//            pricePermonth.text = "₹ ${data.property_details.price}"
//            locationTv.text = "${data.property_details.city_name}, ${data.property_details.state_name}, ${data.property_details.pincode}"

//
            tvPropertyType.text = data.property_details.furnished


        }

        phone_number = data.property_details.phone_number
        featured = data.property_details.featured
        flagStatus = data.property_details.status
    }

    private fun loadImages(images: List<String>, userProfileImg: String) {
        try {
            // Map each ImageView with its respective image URL
            listImages[binding.bigImage] = images[0]
            listImages[binding.smallImage1] = images[1]
            listImages[binding.smallImage2] = images[2]
            listImages[binding.moreImg] = images[3]

            // Load images into the views using Glide
            Glide.with(requireContext()).load(images[0]).into(binding.bigImage)
            Glide.with(requireContext()).load(images[1]).into(binding.smallImage1)
            Glide.with(requireContext()).load(images[2]).into(binding.smallImage2)
            Glide.with(requireContext()).load(images[3]).into(binding.moreImg)

            setupImageClickListeners() // Set up click listeners for swapping images
        } catch (e: Exception) {
            Log.e("PropertyDetailsFragment", "Error loading images", e)
        }
    }


    private fun toggleFeatured() {
        val newFeatureStatus = if (featured == "Yes") "No" else "Yes"
        viewModel.adminAddFeature(AddFeatureRename(newFeatureStatus, args.propertyId))
        featured = newFeatureStatus
        binding.tvMarkFeature.text = if (newFeatureStatus == "Yes") "Unfeatured" else "Mark Featured"
    }

    private fun changePropertyStatus(newStatus: String) {
        viewModel.approveAndDisapproveLiveData(
            ApproveOrDisapproveRequest(
                newStatus,
                args.propertyId,
                args.uid
            )
        )
        flagStatus = newStatus
    }

    private fun deleteProperty() {
        viewModel.deleteProperty(DeletePropertyRequest(args.propertyId))
    }

    private fun openWhatsApp() {
        val url = "https://api.whatsapp.com/send?phone=$phone_number"
        startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
    }


    private fun swapImages(imageView1: ImageView, imageView2: ImageView) {
        val image1Url = listImages[imageView1]
        val image2Url = listImages[imageView2]

        if (image1Url != null && image2Url != null) {
            // Swap the images visually
            Glide.with(requireContext()).load(image2Url).into(imageView1)
            Glide.with(requireContext()).load(image1Url).into(imageView2)

            // Update the map to reflect the new positions of the images
            listImages[imageView1] = image2Url
            listImages[imageView2] = image1Url
        } else {
            Log.w("PropertyDetailsFragment", "Image swapping failed: image URLs are null.")
        }
    }

    private fun setupImageClickListeners() {
        binding.smallImage1.setOnClickListener { swapImages(binding.bigImage, binding.smallImage1) }
        binding.smallImage2.setOnClickListener { swapImages(binding.bigImage, binding.smallImage2) }
        binding.moreImg.setOnClickListener { swapImages(binding.bigImage, binding.moreImg) }
    }

    private fun approveOrDisapproveClickListeners() {
        binding.tvApprove.setOnClickListener {
            changePropertyStatus("1")
            binding.tvDisapprove.visibility = View.VISIBLE
            binding.tvApprove.visibility = View.GONE
        }

        binding.tvDisapprove.setOnClickListener {
            changePropertyStatus("0")
            binding.tvApprove.visibility = View.VISIBLE
            binding.tvDisapprove.visibility = View.GONE
        }


    }

    private fun setFacilityAdapter() {
        binding.rvEnvFacilities.apply {
            adapter = envFacilityAdapter
            layoutManager =
                LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        }
    }

}
