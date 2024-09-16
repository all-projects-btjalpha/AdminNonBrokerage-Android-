package com.websinfotech.nonbrokerageadmin.Fragment

import android.net.Uri
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.navigation.fragment.navArgs
import com.websinfotech.nonbrokerageadmin.Adapter.EditPropertyImgAdapter
import com.websinfotech.nonbrokerageadmin.Base.BaseFragment
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.editproperty.EditPropertyApiRequest
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.propertydetail.GetPropertyDetailRequest
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.propertydetail.GetPropertyDetailResponse
import com.websinfotech.nonbrokerageadmin.MVVM.ViewModel.MainViewModel
import com.websinfotech.nonbrokerageadmin.R
import com.websinfotech.nonbrokerageadmin.databinding.FragmentEditPropertyBinding
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class EditPropertyFragment : BaseFragment<FragmentEditPropertyBinding>() {
val args : EditPropertyFragmentArgs by navArgs()
    @Inject
    lateinit var viewModel: MainViewModel

    private val directions = arrayOf("North", "East", "South", "West")
    private var currentIndex = 0
    private var selectedCategory = ""
    private var kitchen = 0
    private var hall = 0
    private var bedrooms = 0
    private var bathrooms = 0
    private var balcony = 0
    private var parkingLot = false
    private var petAllowed = false
    private var garden = false
    private var gym = false
    private var park = false
    private var familiy = false

    var totalRoom = ""

//    private var selectedState: StateList? = null
    var state: String? = null
    var city: String? = null

    var lat = ""
    var long = ""

    private var plantype =""
    private var secure_deposit=""
    var propertyId = ""



    private val editPropertyImgAdapter  by lazy {
        EditPropertyImgAdapter(onCrossClick = {
            updateAdapter(it)
        })
    }



    override fun getFragmentBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentEditPropertyBinding = FragmentEditPropertyBinding.inflate(layoutInflater)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)


        viewModel.adminGetPropertyDetail(GetPropertyDetailRequest(args.propertyId, args.uid))


        viewModel.adminGetPropertyDetailLiveDate.observe(viewLifecycleOwner) { data ->
            try {
                secure_deposit = data.property_details.secure_deposit
                if (secure_deposit.contains("\u20b9")) {
                    // Numeric value (₹), update the EditText and background
                    binding.etSecurityDeposit.setText(secure_deposit)
                    binding.tvCustom.setBackgroundResource(R.drawable.monthlybuttoncolor)  // Reference to your drawable
                    binding.tvCustom.setTextColor(ContextCompat.getColor(requireContext(), R.color.white))  // Set text color
                } else {
                    // Handle if it's in terms of months, e.g., "2 Month"
                    when (secure_deposit) {
                        "15 Days" -> {
                            binding.tv15Days.setBackgroundResource(R.drawable.monthlybuttoncolor)
                            binding.tv15Days.setTextColor(ContextCompat.getColor(requireContext(), R.color.white))
                        }
                        "1 Month" -> {
                            binding.tv1Month.setBackgroundResource(R.drawable.monthlybuttoncolor)
                            binding.tv1Month.setTextColor(ContextCompat.getColor(requireContext(), R.color.white))
                        }
                        "2 Month" -> {
                            binding.tv2Month.setBackgroundResource(R.drawable.monthlybuttoncolor)
                            binding.tv2Month.setTextColor(ContextCompat.getColor(requireContext(), R.color.white))
                        }
                        else -> {
                            // Handle any other cases if necessary
                        }
                    }

//                    securitdeposity()

                    setcategorryMethod(data)

                    propertyId = data.property_details.property_id
                    //set house name
                    binding.etHouseName.setText(data.property_details.pr_name)
                    binding.etPhone.setText(data.property_details.phone_number)
                    binding.tvCountryCode.text = data.property_details.phone_code
                    //set address and address2
                    binding.etAddress.setText(data.property_details.address)
                    binding.etAddress2.setText(data.property_details.address2)
                    //Locations
                    binding.tvState.text = data.property_details.state_name
                    binding.tvCity.text = data.property_details.city_name
                    binding.etPincode.setText(data.property_details.pincode)
                    //Facilities
                    binding.tvNoBedroom.text = data.property_details.bedroom
                    binding.tvNoBathroom.text = data.property_details.bathroom
                    binding.tvNoBalcony.text = data.property_details.balcony
                    binding.tvNoHall.text = data.property_details.hall
                    binding.tvNoKitchen.text = data.property_details.kitchen
                    bedrooms = data.property_details.bedroom.toInt()
                    bathrooms = data.property_details.bathroom.toInt()
                    balcony = data.property_details.balcony.toInt()
                    kitchen = data.property_details.balcony.toInt()
                    hall = data.property_details.hall.toInt()
                    //property images
                    editPropertyImgAdapter.submitList(data.property_images)
                    //property price
                    val price = data.property_details.price
//                price = " ₹ $price"
                    binding.etRentPrice.setText(price)
                    //set property facing
                    binding.tvFacing.setText(data.property_details.facing)
                    // set property description
                    binding.etPropertyDescription.setText(data.property_details.prop_desc)
                    // get city state ids
                    city = data.property_details.city
                    state = data.property_details.state
                    lat = data.property_details.lats
                    long = data.property_details.longs

                    envFacilityshow(data)
                }

            }catch (e:Exception){}
        }


        binding.tvLetSubmit.setOnClickListener {
           submitClick()
        }

    }

    private fun submitClick() {
        val envVariables:MutableList<String> = ArrayList()

        if (parkingLot) {
            envVariables.add("Parking Lot")
        }
        if (petAllowed) {
            envVariables.add("Pet Allowed")
        }
        if (garden) {
            envVariables.add("Garden")
        }
        if (gym) {
            envVariables.add("Gym")
        }
        if (park) {
            envVariables.add("Park")
        }
        if (familiy) {
            envVariables.add("Family Room")
        }

        if(editPropertyImgAdapter.currentList.size < 4) {
            showErrorSnackBar("Add at-least 4 images", true)
            return
        }



        if(binding.tvNoBedroom.text.toString() == "0" || binding.tvNoBathroom.text.toString() == "0"
            || binding.tvNoBalcony.text.toString() == "0" || binding.tvNoKitchen.text.toString() == "0"
            || binding.tvNoHall.text.toString() == "0") {
            showErrorSnackBar("Set Quantity at least 1", true)
            return
        }


        val updatedPropertyImages:MutableList<String> = mutableListOf()
        for(i in editPropertyImgAdapter.currentList) {
            if(!i.contains(propertyId)) {
                updatedPropertyImages.add(getStringImage(getCapturedImage(Uri.parse(i))))
            }
            else {
                updatedPropertyImages.add(i)
            }
        }

        println(updatedPropertyImages)

//
//        val editPropertyRequest = EditPropertyApiRequest(
//            uid = args.uid.toString(),
//            address = binding.etAddress.text.toString(),
//            address2 = binding.etAddress2.text.toString(),
//             available_from = "date",
//            bathroom = binding.tvNoBathroom.text.toString(),
//            bedroom = binding.tvNoBedroom.text.toString(),
//            category = selectedCategory,
//            balcony = binding.tvNoBalcony.text.toString(),
//            city = city!!,
//            env_facility = envVariables,
//            facing = binding.tvFacing.text.toString(),
//            furnished = "SDKck",
//            hall = binding.tvNoHall.text.toString(),
//            kitchen = binding.tvNoKitchen.text.toString(),
//            list_type = "rent",
//            phone_code = binding.tvCountryCode.text.toString(),
//            phone_number = binding.etPhone.text.toString(),
//            pincode = binding.etPincode.text.toString(),
//            plan_type = plantype,
//            pr_img = updatedPropertyImages,
//            pr_name = binding.etHouseName.text.toString(),
//            price = getRawNumberFromEditText(binding.etRentPrice).toString(),
//            prop_desc = binding.etPropertyDescription.text.toString(),
//            property_id = args.propertyId,
//
//
//        )
    }

    private fun setcategorryMethod(it: GetPropertyDetailResponse?) {
        when (it!!.property_details.category) {
            "House" -> {
                binding.tvCategoryHouse.setBackgroundResource(R.drawable.monthlybuttoncolor)
                binding.tvCategoryHouse.setTextColor(
                    ContextCompat.getColor(
                        requireContext(),
                        R.color.white
                    )
                )
                selectedCategory = "House"
            }

            "Apartment" -> {
                binding.tvCategoryApartment.setBackgroundResource(R.drawable.monthlybuttoncolor)
                binding.tvCategoryApartment.setTextColor(
                    ContextCompat.getColor(
                        requireContext(),
                        R.color.white
                    )
                )
                selectedCategory = "Apartment"
            }
        }

        binding.tvCategoryHouse.setOnClickListener {
            binding.tvCategoryHouse.setBackgroundResource(R.drawable.monthlybuttoncolor)
            binding.tvCategoryHouse.setTextColor(
                ContextCompat.getColor(
                    requireContext(),
                    R.color.white
                )
            )
            binding.tvCategoryApartment.setBackgroundResource(R.drawable.yearlybuttoncolor)
            binding.tvCategoryApartment.setTextColor(
                ContextCompat.getColor(
                    requireContext(),
                    R.color.black
                )
            )
            selectedCategory = "House"
        }
        binding.tvCategoryApartment.setOnClickListener {
            binding.tvCategoryApartment.setBackgroundResource(R.drawable.monthlybuttoncolor)
            binding.tvCategoryApartment.setTextColor(
                ContextCompat.getColor(
                    requireContext(),
                    R.color.white
                )
            )
            binding.tvCategoryHouse.setBackgroundResource(R.drawable.yearlybuttoncolor)
            binding.tvCategoryHouse.setTextColor(
                ContextCompat.getColor(
                    requireContext(),
                    R.color.black
                )
            )
            selectedCategory = "Apartment"
        }

    }

    private fun envFacilityshow(it: GetPropertyDetailResponse?) {
        val envFacilities = it!!.env_facilities
        // Set facility flags based on the response
        parkingLot = "Parking Lot" in envFacilities
        petAllowed = "Pet Allowed" in envFacilities
        garden = "Garden" in envFacilities
        gym = "Gym" in envFacilities
        park = "Park" in envFacilities
        familiy = "Family Room" in envFacilities


        updateFacilityUI()
    }

    private fun updateFacilityUI() {
        updateFacilityUI(binding.tvParkingLot, parkingLot)
        updateFacilityUI(binding.tvPetAllowed, petAllowed)
        updateFacilityUI(binding.tvGarden, garden)
        updateFacilityUI(binding.tvGym, gym)
        updateFacilityUI(binding.tvPark, park)
        updateFacilityUI(binding.tvFamiliy, familiy)
    }


    private fun updateFacilityUI(view: TextView, isSelected: Boolean) {
        if (isSelected) {
            view.setBackgroundResource(R.drawable.monthlybuttoncolor)
            view.setTextColor(ContextCompat.getColor(requireContext(), R.color.white))
        } else {
            view.setBackgroundResource(R.drawable.yearlybuttoncolor)
            view.setTextColor(ContextCompat.getColor(requireContext(), R.color.black))
        }
    }
    private fun updateAdapter(item:String) {
        val currentList =  editPropertyImgAdapter.currentList.toMutableList()
        currentList.remove(item)
        editPropertyImgAdapter.submitList(currentList)
    }

}