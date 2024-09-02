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
import androidx.navigation.ui.navigateUp
import androidx.recyclerview.widget.LinearLayoutManager
import com.bumptech.glide.Glide
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MarkerOptions
import com.websinfotech.nonbrokerageadmin.Adapter.EnvFacilityAdapter
import com.websinfotech.nonbrokerageadmin.Adapter.ReviewLayoutAdapter

import com.websinfotech.nonbrokerageadmin.Base.BaseFragment
import com.websinfotech.nonbrokerageadmin.Base.MySharedPreferences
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
class PropertyDetailsFragment : BaseFragment<FragmentPropertyDetailsBinding>(), OnMapReadyCallback {

    @Inject
    lateinit var viewModel: MainViewModel
    private var phone_number: String? = null
    private val envFacilityAdapter by lazy {
        EnvFacilityAdapter()
    }
    var featured = false

    private lateinit var googleMap: GoogleMap
    private var longitude: Double? = null
    private var latitude: Double? = null
    private var isDataLoaded = false


    private val args: PropertyDetailsFragmentArgs by navArgs()
    lateinit var flagStatus: String

    private val reviewLayoutAdapter by lazy {
        ReviewLayoutAdapter()
    }

    var listImages: MutableMap<ImageView, String> = mutableMapOf()
    override fun getFragmentBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentPropertyDetailsBinding = FragmentPropertyDetailsBinding.inflate(layoutInflater)


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val uid = MySharedPreferences(requireContext()).getToken()

        binding.mapView.onCreate(savedInstanceState)
        binding.mapView.getMapAsync(this)

        binding.toolbarBack.setOnClickListener {
            findNavController().navigateUp()
        }

        viewModel.adminGetPropertyDetail(GetPropertyDetailRequest(args.propertyId, args.uid))

        setenvFacilityAdapter()
        setReviewAdapter()



        viewModel.adminGetPropertyDetailLiveDate.observe(viewLifecycleOwner) { data ->

            val facilities = data.env_facilities ?: emptyList()
            envFacilityAdapter.submitList(facilities)

            val reviews = data.reviews ?: emptyList()


            if(data.property_details.featured=="Yes"){
                featured==true
                binding.tvMarkFeature.background = ContextCompat.getDrawable(requireContext(), R.drawable.unfeatured_background)
                binding.tvMarkFeature.text = "UnMark Feature"

            }else{
                featured==false
                binding.tvMarkFeature.background = ContextCompat.getDrawable(requireContext(), R.drawable.featured_background)
                binding.tvMarkFeature.text = "Mark Feature"
            }

            if (reviews != null) {
                binding.viewAllReview.visibility = View.VISIBLE
                reviewLayoutAdapter.submitList(reviews)
            }

            isDataLoaded = true
            if (this::googleMap.isInitialized) {
                updateMap()
            }

            phone_number = data.property_details.phone_number

            try {
                if (data.property_images.size > 4) {
                    val n = data.property_images.size
                    binding.remainingImageTv.text = (n - 3).toString()
                    val images = data.property_images

//                    if (images.size > 4) {

//                    }
                }
                listImages[binding.bigImage] = data.property_images[0]
                listImages[binding.smallImage1] = data.property_images[1]
                listImages[binding.smallImage2] = data.property_images[2]
                listImages[binding.moreImg] = data.property_images[2]
                Log.d("dssdddsdvds", listImages.toString())
                Glide.with(requireContext()).load(data.property_images[0])
                    .into(binding.bigImage)
                Glide.with(requireContext()).load(data.property_images[1])
                    .into(binding.smallImage1)
                Glide.with(requireContext()).load(data.property_images[2])
                    .into(binding.smallImage2)
                Glide.with(requireContext()).load(data.property_images[3])
                    .into(binding.moreImg)
                Glide.with(requireContext()).load(data.user_details.profileimg)
                    .placeholder(R.drawable.profile_account).into(binding.profileUserImage)
            } catch (e: Exception) {
                Log.e("DetailFullFragment", "Error loading images", e)
            }
            binding.smallImage1.setOnClickListener {
                Glide.with(requireContext()).load(data.property_images[1]).into(binding.bigImage)
                Glide.with(requireContext()).load(data.property_images[0]).into(binding.smallImage1)
                swapImages(binding.bigImage, binding.smallImage1)
            }
            binding.smallImage2.setOnClickListener {
                Glide.with(requireContext()).load(data.property_images[2]).into(binding.bigImage)
                binding.smallImage2.load(data.property_images[1])
                swapImages(binding.bigImage, binding.smallImage2)
            }
            binding.moreImg.setOnClickListener {
                Glide.with(requireContext()).load(data.property_images[3]).into(binding.bigImage)
                swapImages(binding.bigImage, binding.moreImg)
                if (data.property_images.size > 4) {
//                    ImageViewPagerDialogFragment(images,args.propertyId).show(parentFragmentManager, "ImageViewPagerDialogFragment")
                }
            }

            binding.editReview.setOnClickListener {
//                val action =
//                    DetailFullFragmentDirections.actionDetailFullFragmentToALLReviewFragment(args.propertyId)
//                findNavController().navigate(action)
            }

            val propertyDetails = data.property_details
            try {
                binding.propertyCategory.text = propertyDetails.category
                binding.buildingName.text = propertyDetails.pr_name
                binding.propertyAddress.text =
                    uppercaseLowerCase(propertyDetails.city_name) + ", " + uppercaseLowerCase(
                        propertyDetails.state_name
                    )
                binding.propertyPrice.text = "₹" + " " + propertyDetails.price
                binding.tvMonthOrYear.text = uppercaseLowerCase(propertyDetails.plan_type)
                binding.tvAddress1.text = uppercaseLowerCase(propertyDetails.address)
                binding.tvAddressLine2.text = uppercaseLowerCase(propertyDetails.address2)
                binding.tvBedroom.text = propertyDetails.bedroom + " " + "BedRoom"
                binding.tvBathroom.text = propertyDetails.bathroom + " " + "Bathroom"
                binding.tvTotalRoom.text = propertyDetails.total_rooms.toString() + " " + "Rooms"
                binding.tvBalcony.text = propertyDetails.balcony.toString() + " " + "Balcony"
                binding.nortSouth.text = propertyDetails.facing.toString()
                binding.pricePermonth.text = "₹" + " " + propertyDetails.price.toString()
                binding.locationTv.text =
                    propertyDetails.city_name + " " + propertyDetails.state_name.toString() + " " + propertyDetails.pincode.toString()
                binding.monthlyTv.text = " " + propertyDetails.plan_type.toString()
                latitude = propertyDetails.lats.toDouble()
                longitude = propertyDetails.longs.toDouble()


                binding.openWhatsapp.setOnClickListener {
                    val url = "https://api.whatsapp.com/send?phone=$phone_number"
                    val intent = Intent(Intent.ACTION_VIEW)
                    intent.data = Uri.parse(url)
                    startActivity(intent)
                }
                if (data.property_details.featured == "Yes") {
                    binding.tvMarkFeature.visibility = View.GONE
                    binding.tvDeleteFeature.visibility = View.VISIBLE
                    binding.tvDeleteFeature.text = "Delete Property"
                    binding.tvDeleteFeature.background =
                        ContextCompat.getDrawable(requireContext(), R.drawable.featured_background)
                } else {
                    binding.tvMarkFeature.visibility = View.VISIBLE
                    binding.tvDeleteFeature.visibility = View.GONE
                    binding.tvMarkFeature.text = "Mark Feature"
                    binding.tvMarkFeature.background = ContextCompat.getDrawable(
                        requireContext(),
                        R.drawable.unfeatured_background
                    )
                }


                binding.viewAllReview.setOnClickListener {
                    val action =
                        PropertyDetailsFragmentDirections.actionPropertyDetailsFragmentToReviewFragment(
                            args.propertyId,
                            data.property_details.uid
                        )
                    findNavController().navigate(action)
                }

            } catch (e: Exception) {

            }
            // Handle user details
            binding.tvOwnerName.text = data.user_details.fullname ?: "User Name"


            if (data.property_details.status == "0") {
                binding.tvDisapprove.visibility = View.GONE
                binding.tvApprove.visibility = View.VISIBLE
            }
            if (data.property_details.status == "1") {

                binding.tvDisapprove.visibility = View.VISIBLE
                binding.tvApprove.visibility = View.GONE
            }


            // Open WhatsApp
            binding.openWhatsapp.setOnClickListener {
                val url = "https://api.whatsapp.com/send?phone=$phone_number"
                val intent = Intent(Intent.ACTION_VIEW)
                intent.data = Uri.parse(url)
                startActivity(intent)
            }

            if (MySharedPreferences(requireContext()).getToken()
                    .toString() == data.property_details.uid
            ) {
                binding.cvEditProperty.visibility = View.VISIBLE
            }

            binding.tvApprove.setOnClickListener {
                loader.show()
                flagStatus = "1"
                viewModel.approveAndDisapproveLiveData(
                    ApproveOrDisapproveRequest(
                        flagStatus,
                        args.propertyId
                    )
                )
            }
            flagStatus = data.property_details.status
            showButtons(flagStatus)

            binding.tvDisapprove.setOnClickListener {
                loader.show()
                flagStatus = "0"
                viewModel.approveAndDisapproveLiveData(
                    ApproveOrDisapproveRequest(
                        flagStatus,
                        args.propertyId
                    )
                )
            }

            binding.tvDeleteFeature.setOnClickListener {
                viewModel.deleteProperty(DeletePropertyRequest(args.propertyId))
                viewModel.deletePropertyLiveData.observe(viewLifecycleOwner) { response ->
                    if (response.status == "success") {
                        showErrorSnackBar("Deleted Successfully", false)
                        findNavController().navigateUp()
                    }
                }
            }

            binding.tvMarkFeature.setOnClickListener {
                if(featured){
                    makeFeature("Yes")
                }else{

                    makeFeature("NO")
                }
            }
        }

        viewModel.approveOrDisapproveLiveData.observe(viewLifecycleOwner) {
            if (it.status == "success") {
                // Update the flagStatus based on the response or pass the new status if available
                flagStatus = if (flagStatus == "1") "0" else "1"
                showButtons(flagStatus)
                loader.dismiss()
                showErrorSnackBar("Status changed successfully", false)
            } else {
                // Handle error case
                loader.dismiss()
                showErrorSnackBar("Failed to change status", true)
            }
        }
        makeFeatureApiResponse()

    }

    private fun setenvFacilityAdapter() {
        binding.rvEnvFacilities.apply {
            adapter = envFacilityAdapter
            layoutManager =
                LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        }
    }


    private fun showButtons(flagStatus: String) {
        //

        when (flagStatus) {
            "1" -> {
                binding.tvDisapprove.visibility = View.GONE
                binding.tvApprove.visibility = View.VISIBLE
            }

            "0" -> {
                binding.tvDisapprove.visibility = View.VISIBLE
                binding.tvApprove.visibility = View.GONE
            }
        }

    }

    fun swapImages(imageView1: ImageView, imageView2: ImageView) {
        val image1 = listImages[imageView1]
        val image2 = listImages[imageView2]

        if (image1 != null && image2 != null) {
            imageView1.load(image2)
            imageView2.load(image1)
            listImages[imageView1] = image2
            listImages[imageView2] = image1
        } else {
            // Handle the case when images are null, maybe log a warning
            Log.w(
                "DetailFullFragment",
                "Cannot swap images, one or both of the image references are null."
            )
        }
    }

    private fun updateMap() {
        if (latitude != null && longitude != null) {
            println(latitude)
            println(longitude)
            val location = LatLng(latitude!!, longitude!!)
            val zoomLevel = 15f

            googleMap.addMarker(MarkerOptions().position(location).title("Property Location"))

            googleMap.moveCamera(CameraUpdateFactory.newLatLngZoom(location, zoomLevel))
        } else {
            Log.e("DetailFullFragment", "Error updating map: Latitude or Longitude is null")
        }
    }

    private fun setReviewAdapter() {
        binding.rvReview.apply {
            adapter = reviewLayoutAdapter
            layoutManager = LinearLayoutManager(requireContext())
        }
    }

    override fun onMapReady(map: GoogleMap) {
        googleMap = map
        updateMap()
    }

    override fun onResume() {
        super.onResume()
        binding.mapView.onResume()
    }

    override fun onPause() {
        super.onPause()
        binding.mapView.onPause()
    }

    override fun onDestroy() {
        super.onDestroy()
        binding.mapView.onDestroy()
    }

    override fun onLowMemory() {
        super.onLowMemory()
        binding.mapView.onLowMemory()
    }

    private fun makeFeature(yesOrNo: String) {
        viewModel.adminAddFeature(AddFeatureRename(yesOrNo, args.propertyId))
        if (yesOrNo == "Yes") {
            binding.tvMarkFeature.setBackgroundResource(R.drawable.unfeatured_background)
        }else{
            binding.tvMarkFeature.setBackgroundResource(R.drawable.featured_background)
        }
    }

    private fun makeFeatureApiResponse() {

//        viewModel.adminAddFeatureLiveData.observe(viewLifecycleOwner) { response ->
//            if (response.status == "success") {
//                Log.d("TAG", "makeFeatureApiResponse: ${response.msg}")
//                if (response.msg == "Property fetured successfully") {
//
//                    featured=false
//                } else {
//
//                    featured=true
//                }
//
//            }
//        }
    }
}