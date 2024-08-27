package com.websinfotech.nonbrokerageadmin.Fragment

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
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


             viewModel.adminGetPropertyDetail(GetPropertyDetailRequest(args.propertyId,args.uid))


        setLatestUserAdapter()
        setReviewAdapter()

        viewModel.adminGetPropertyDetailLiveDate.observe(viewLifecycleOwner) { data ->
            if (data.property_details == null) {
                return@observe
            }

//            val facilities = data.property_details.env_facilities ?: emptyList()
//            envFacilityAdapter.submitList(facilities)

//            val reviews = data.property_details.reviews ?: emptyList()

            binding.viewAllReview.visibility = View.VISIBLE

            isDataLoaded = true
            if (this::googleMap.isInitialized) {
                updateMap()
            }
//            reviewLayoutAdapter.submitList(reviews)
//            val images = data.property_details.property_images ?: emptyList()

            phone_number = data.property_details.phone_number

            try {
                if (data.property_images .size>4){
                    val n = data.property_images.size
                    binding.remainingImageTv.text = (n-3).toString()

                    val images = data.property_images

//                    if (images.size > 4) {

//                    }
                }
                listImages[binding.bigImage] = images[0]
                listImages[binding.smallImage1] = images[1]
                listImages[binding.smallImage2] = images[2]
                listImages[binding.moreImg] = images[3]
                Log.d("dssdddsdvds", listImages.toString())
                Glide.with(requireContext()).load(data.property_details.property_images[0])
                    .into(binding.bigImage)
                Glide.with(requireContext()).load(data.property_details.property_images[1])
                    .into(binding.smallImage1)
                Glide.with(requireContext()).load(data.property_details.property_images[2])
                    .into(binding.smallImage2)
                Glide.with(requireContext()).load(data.property_details.property_images[3])
                    .into(binding.moreImg)
                Glide.with(requireContext()).load(data.user_details.profileimg)
                    .placeholder(R.drawable.profile_account).into(binding.profileUserImage)
            } catch (e: Exception) {
                Log.e("DetailFullFragment", "Error loading images", e)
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
                swapImages(binding.bigImage,binding.moreImg)
                if (images.size>4){
                    ImageViewPagerDialogFragment(images,args.propertyId).show(parentFragmentManager, "ImageViewPagerDialogFragment")
                }
            }
            binding.editReview.setOnClickListener {
                val action =
                    DetailFullFragmentDirections.actionDetailFullFragmentToALLReviewFragment(args.propertyId)
                findNavController().navigate(action)
            }

            val propertyDetails = data.property_details

            try {
                binding.propertyCategory.text = propertyDetails.category
                binding.buildingName.text = propertyDetails.pr_name
                binding.propertyAddress.text = uppercaseLowerCase(propertyDetails.city_name) + ", " + uppercaseLowerCase(propertyDetails.state_name)
                binding.propertyPrice.text =  "₹"+" "+propertyDetails.price
                binding.tvMonthOrYear.text =  uppercaseLowerCase(propertyDetails.plan_type)
                binding.tvAddress1.text = uppercaseLowerCase(propertyDetails.address)
                binding.tvAddressLine2.text = uppercaseLowerCase(propertyDetails.address2)
                binding.tvBedroom.text = propertyDetails.bedroom + " " + "BedRoom"
                binding.tvBathroom.text = propertyDetails.bathroom + " " + "Bathroom"
                binding.tvTotalRoom.text = propertyDetails.total_rooms + " " + "Rooms"
                binding.tvBalcony.text = propertyDetails.balcony.toString() + " " +"Balcony"
                binding.nortSouth.text = propertyDetails.facing.toString()
            }catch (e : Exception){

            }

            // Handle user details
            binding.tvOwnerName.text = data.user_details.fullname ?: "User Name"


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

//            binding.cvEditProperty.setOnClickListener {
//                val action =
//                    DetailFullFragmentDirections.actionDetailFullFragmentToEditPropertyFragment(
//                        MySharedPreferences(requireContext()).getToken().toString(),
//                        args.propertyId
//                    )
//                findNavController().navigate(action)
//            }
        }

//        binding.viewAllReview.setOnClickListener {
//            val action =
//                DetailFullFragmentDirections.actionDetailFullFragmentToReviewFragment(args.propertyId)
//            findNavController().navigate(action)
//        }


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

    override fun onMapReady(p0: GoogleMap) {

    }

}