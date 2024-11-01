package com.websinfotech.nonbrokerageadmin.Fragment

import android.app.Activity
import android.app.DatePickerDialog
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.navArgs
import androidx.recyclerview.widget.GridLayoutManager
import com.nonbrokerageadmin.MVVM.APIModel.Locations.State.StateList
import com.websinfotech.nonbrokerageadmin.Adapter.EditPropertyImgAdapter
import com.websinfotech.nonbrokerageadmin.Base.BaseFragment
import com.websinfotech.nonbrokerageadmin.DialogBox.SelectCityDialogFragment
import com.websinfotech.nonbrokerageadmin.DialogBox.StateSelectDialogFragment
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.propertydetail.GetPropertyDetailRequest
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.propertydetail.GetPropertyDetailResponse
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.propertydetail.GetPropertyDetailResponse.PropertyDetails
import com.websinfotech.nonbrokerageadmin.MVVM.ViewModel.MainViewModel
import com.websinfotech.nonbrokerageadmin.R
import com.websinfotech.nonbrokerageadmin.databinding.FragmentEditPropertyBinding
import dagger.hilt.android.AndroidEntryPoint
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import javax.inject.Inject
import kotlin.reflect.KMutableProperty0

@AndroidEntryPoint
class EditPropertyFragment : BaseFragment<FragmentEditPropertyBinding>() {

    val args: EditPropertyFragmentArgs by navArgs()


    private val editPropertyImgAdapter by lazy {
        EditPropertyImgAdapter(onCrossClick = {
            updateAdapter(it)
        })
    }

    @Inject
    lateinit var viewModel: MainViewModel
    private var currentIndex = 0
    private var selectedState: StateList? = null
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
    private var family = false

    var state: String? = null
    var city: String? = null

    private var planType = ""
    private var secureDeposit = ""
    private var propertyId = ""
    private var selectedCategory = ""
    private var totalRoom = ""
    private val directions = arrayOf("North", "East", "South", "West")
    private var securityCustom = false
    override fun getFragmentBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentEditPropertyBinding = FragmentEditPropertyBinding.inflate(layoutInflater)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setOnClickListenerButton()
        setupIncrementDecrementListeners()
        setupFacilityToggleListeners()
        setAllAdapter()
        securityClickListenerButton()



        // Fetch property details based on the passed arguments
        viewModel.adminGetPropertyDetail(GetPropertyDetailRequest(args.propertyId, args.uid))

        viewModel.adminGetPropertyDetailLiveDate.observe(viewLifecycleOwner) { data ->
            updateUIWithPropertyDetails(data)
        }


    }


    private fun securityClickListenerButton(){
        binding.tv15Days.setOnClickListener {
            updateSelection(binding.tv15Days, binding.tv1Month, binding.tv2Month, binding.tvCustom)
            secureDeposit = "15 Days"  // Update security value
        }

        binding.tv1Month.setOnClickListener {
            updateSelection(binding.tv1Month, binding.tv15Days, binding.tv2Month, binding.tvCustom)
            secureDeposit = "1 Month"  // Update security value
        }

        binding.tv2Month.setOnClickListener {
            updateSelection(binding.tv2Month, binding.tv15Days, binding.tv1Month, binding.tvCustom)
            secureDeposit = "2 Month"  // Update security value
        }
    }

    private fun setOnClickListenerButton() {
        //Date
        binding.tvAvailableFromDate.setOnClickListener {
            showDatePickerDialog(binding.tvAvailableFromDate)
        }
        //state
        binding.llState.setOnClickListener {
            StateSelectDialogFragment(onItemSelected = {
                if (it != null) {
                    selectedState = it
                    binding.tvState.text = it.name
                    state = it.id
                }
            }).show(parentFragmentManager, "StateDialogBox")
        }
        //City
        binding.llCity.setOnClickListener {
            if (selectedState != null) {
                SelectCityDialogFragment(selectedState!!, onCitySelected = {
                    binding.tvCity.text = it.city
                    city = it.id

                }).show(parentFragmentManager, "CityDialogBox")
            } else {
                showErrorSnackBar("Please Select State", false)
            }
        }
        // Image
        binding.cvAddImg.setOnClickListener {
            openGallery()
        }

        // change facing direction
        binding.ForwardCard.setOnClickListener {
            currentIndex = (currentIndex + 1) % directions.size
            updateDirection()
        }
        binding.backCard.setOnClickListener {
            currentIndex = (currentIndex - 1 + directions.size) % directions.size
            updateDirection()
        }
    }

    private fun updateDirection() {
        binding.tvFacing.text = directions[currentIndex]
    }

    private fun openGallery() {
        val galleryIntent = Intent(Intent.ACTION_PICK)
        galleryIntent.type = "image/*"
        galleryIntent.putExtra(
            Intent.EXTRA_ALLOW_MULTIPLE,
            true
        ) // Allow multiple selection
        galleryActivityResultLauncher.launch(galleryIntent)
    }

    private fun updateUIWithPropertyDetails(data: GetPropertyDetailResponse) {
        try {
            secureDeposit = data.property_details.secure_deposit

            // Handle security deposit field
            handleSecurityDepositUI()

            // Handle environmental facilities
            handleFacilities(data.env_facilities)

            // Set property details to fields
            propertyId = data.property_details.property_id
            binding.etHouseName.setText(data.property_details.pr_name)
            binding.etPhone.setText(data.property_details.phone_number)
            binding.tvCountryCode.text = data.property_details.phone_code
            binding.etAddress.setText(data.property_details.address)
            binding.etAddress2.setText(data.property_details.address2)
            binding.tvState.text = data.property_details.state_name
            binding.tvCity.text = data.property_details.city_name
            binding.etPincode.setText(data.property_details.pincode)

            // Set rooms and facilities details
            setRoomsAndFacilities(data.property_details)

            // Set category and price
            handleCategorySelection(data.property_details.category)
            binding.etRentPrice.setText(data.property_details.price)
            binding.tvFacing.setText(data.property_details.facing)
            binding.etPropertyDescription.setText(data.property_details.prop_desc)

            city = data.property_details.city
            state = data.property_details.state

            totalRoom = data.property_details.total_rooms.toString()

            //images
            editPropertyImgAdapter.submitList(data.property_images)

        } catch (e: Exception) {
            showToast("Error loading property details")
        }
    }

    // Set up increment and decrement listeners for bedrooms, bathrooms, etc.
    private fun setupIncrementDecrementListeners() {
        setupIncrementDecrement(binding.ivPlusBedroom, binding.ivMinusBedroom, ::bedrooms, 10)
        setupIncrementDecrement(binding.ivPlusBathroom, binding.ivMinusBathroom, ::bathrooms, 10)
        setupIncrementDecrement(binding.ivPlusBalcony, binding.ivMinusBalcony, ::balcony, 10)
        setupIncrementDecrement(binding.ivPlusKitchen, binding.ivMinusKitchen, ::kitchen, 10)
        setupIncrementDecrement(binding.ivPlusHall, binding.ivMinusHall, ::hall, 10)
    }

    private fun setupIncrementDecrement(
        plusView: View,
        minusView: View,
        property: KMutableProperty0<Int>,
        maxValue: Int,
        minValue: Int = 0
    ) {
        plusView.setOnClickListener {
            if (property.get() < maxValue) {
                property.set(property.get() + 1)
                updateCountTextView(property)
            } else {
                showToast("Maximum limit reached")
            }
        }
        minusView.setOnClickListener {
            if (property.get() > minValue) {
                property.set(property.get() - 1)
                updateCountTextView(property)
            }
        }
    }

    // Update text views with the current room count
    private fun updateCountTextView(property: KMutableProperty0<Int>) {
        when (property) {
            ::bedrooms -> binding.tvNoBedroom.text = bedrooms.toString()
            ::bathrooms -> binding.tvNoBathroom.text = bathrooms.toString()
            ::balcony -> binding.tvNoBalcony.text = balcony.toString()
            ::kitchen -> binding.tvNoKitchen.text = kitchen.toString()
            ::hall -> binding.tvNoHall.text = hall.toString()
        }
    }

    // Set up facility toggle listeners
    private fun setupFacilityToggleListeners() {
        setupFacilityToggle(binding.tvParkingLot, ::parkingLot)
        setupFacilityToggle(binding.tvPetAllowed, ::petAllowed)
        setupFacilityToggle(binding.tvGarden, ::garden)
        setupFacilityToggle(binding.tvGym, ::gym)
        setupFacilityToggle(binding.tvPark, ::park)
        setupFacilityToggle(binding.tvFamiliy, ::family)
    }

    private fun setupFacilityToggle(view: TextView, facility: KMutableProperty0<Boolean>) {
        view.setOnClickListener {
            facility.set(!facility.get())
            updateFacilityUI(view, facility.get())
        }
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

    // Handle category selection (House or Apartment)
    private fun handleCategorySelection(category: String) {
        selectedCategory = category
        if (category == "House") {
            selectCategory(binding.tvCategoryHouse, binding.tvCategoryApartment)
        } else {
            selectCategory(binding.tvCategoryApartment, binding.tvCategoryHouse)
        }

        binding.tvCategoryHouse.setOnClickListener {
            selectCategory(binding.tvCategoryHouse, binding.tvCategoryApartment)
            selectedCategory = "House"
        }

        binding.tvCategoryApartment.setOnClickListener {
            selectCategory(binding.tvCategoryApartment, binding.tvCategoryHouse)
            selectedCategory = "Apartment"
        }
    }

    private fun selectCategory(selected: TextView, deselected: TextView) {
        selected.setBackgroundResource(R.drawable.monthlybuttoncolor)
        selected.setTextColor(ContextCompat.getColor(requireContext(), R.color.white))
        deselected.setBackgroundResource(R.drawable.yearlybuttoncolor)
        deselected.setTextColor(ContextCompat.getColor(requireContext(), R.color.black))
    }

    // Handle security deposit UI updates
    private fun handleSecurityDepositUI() {
        when {
            secureDeposit.contains("\u20b9") -> {
                // Numeric value (₹)
                binding.etSecurityDeposit.setText(secureDeposit)
                selectCustomSecurityDeposit()
            }

            else -> {
                // Time period like "2 Month"
                handleSecurityDepositPeriod()
            }
        }
    }

    private fun selectCustomSecurityDeposit() {
        binding.tvCustom.setBackgroundResource(R.drawable.monthlybuttoncolor)
        binding.tvCustom.setTextColor(ContextCompat.getColor(requireContext(), R.color.white))
    }

    private fun handleSecurityDepositPeriod() {
        when (secureDeposit) {
            "15 Days" -> updateSelectedSecurityOption(binding.tv15Days)
            "1 Month" -> updateSelectedSecurityOption(binding.tv1Month)
            "2 Month" -> updateSelectedSecurityOption(binding.tv2Month)
        }
    }

    private fun updateSelectedSecurityOption(view: TextView) {
        view.setBackgroundResource(R.drawable.monthlybuttoncolor)
        view.setTextColor(ContextCompat.getColor(requireContext(), R.color.white))
    }

    // Handle the setting of room and facility details
    private fun setRoomsAndFacilities(details: PropertyDetails) {
        binding.tvNoBedroom.text = details.bedroom
        binding.tvNoBathroom.text = details.bathroom
        binding.tvNoBalcony.text = details.balcony
        binding.tvNoHall.text = details.hall
        binding.tvNoKitchen.text = details.kitchen

        bedrooms = details.bedroom.toInt()
        bathrooms = details.bathroom.toInt()
        balcony = details.balcony.toInt()
        kitchen = details.kitchen.toInt()
        hall = details.hall.toInt()
    }

    private fun handleFacilities(envFacilities: List<String>) {
        parkingLot = "Parking Lot" in envFacilities
        petAllowed = "Pet Allowed" in envFacilities
        garden = "Garden" in envFacilities
        gym = "Gym" in envFacilities
        park = "Park" in envFacilities
        family = "Family Room" in envFacilities

        updateFacilityUI(binding.tvParkingLot, parkingLot)
        updateFacilityUI(binding.tvPetAllowed, petAllowed)
        updateFacilityUI(binding.tvGarden, garden)
        updateFacilityUI(binding.tvGym, gym)
        updateFacilityUI(binding.tvPark, park)
        updateFacilityUI(binding.tvFamiliy, family)
    }

    private fun showToast(message: String) {
        Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show()
    }

    private fun showDatePickerDialog(dateTextView: TextView) {
        activity?.let { context ->
            val calendar = Calendar.getInstance()
            val year = calendar.get(Calendar.YEAR)
            val month = calendar.get(Calendar.MONTH)
            val day = calendar.get(Calendar.DAY_OF_MONTH)

            val datePickerDialog = DatePickerDialog(
                context,
                { _, selectedYear, selectedMonth, selectedDay ->
                    // Create a Calendar instance with the selected date
                    val selectedDateCalendar = Calendar.getInstance().apply {
                        set(Calendar.YEAR, selectedYear)
                        set(Calendar.MONTH, selectedMonth)
                        set(Calendar.DAY_OF_MONTH, selectedDay)
                    }

                    // Format the date as "12 Nov 2002"
                    val dateFormat = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())
                    val formattedDate = dateFormat.format(selectedDateCalendar.time)

                    // Display the selected date in the TextView
                    dateTextView.text = formattedDate
                },
                year, month, day
            )

            datePickerDialog.datePicker.minDate = calendar.timeInMillis

            datePickerDialog.show()
        }
    }

    private fun updateAdapter(item: String) {
        val currentList = editPropertyImgAdapter.currentList.toMutableList()
        currentList.remove(item)
        editPropertyImgAdapter.submitList(currentList)
    }

    private var galleryActivityResultLauncher: ActivityResultLauncher<Intent> =
        registerForActivityResult(
            ActivityResultContracts.StartActivityForResult()
        ) { result ->
            if (result.resultCode == Activity.RESULT_OK) {
                val data = result.data
                val clipData = data?.clipData
                val imageUriList = mutableListOf<Uri>()

                if (clipData != null) {
                    // Multiple images selected
                    for (i in 0 until clipData.itemCount) {
                        val imageUri = clipData.getItemAt(i).uri
                        imageUriList.add(imageUri)
                    }
                } else {
                    // Single image selected
                    val imageUri = data?.data
                    if (imageUri != null) {
                        imageUriList.add(imageUri)
                    }
                }

                // Process selected images
                processSelectedImages(imageUriList)
            }
        }

    private fun processSelectedImages(imageUris: List<Uri>) {
        loader.show()
        val propertyImages: MutableList<String?> = ArrayList<String?>()
        propertyImages.addAll(editPropertyImgAdapter.currentList)
        for (imageUri in imageUris) {
            propertyImages.add(imageUri.toString())
            editPropertyImgAdapter.submitList(propertyImages)
        }
        loader.dismiss()
    }

    private fun setAllAdapter() {
        binding.rvPropertyImages.apply {
            adapter = editPropertyImgAdapter
            layoutManager = GridLayoutManager(requireContext(), 2)
        }
    }
    private fun updateSelection(
        selected: TextView,
        vararg others: TextView,
        showCustom: Boolean = false
    ) {
        // Set the selected item appearance
        selected.setBackgroundResource(R.drawable.monthlybuttoncolor)
        selected.setTextColor(ContextCompat.getColor(requireContext(), R.color.white))

        // Reset appearance for non-selected items
        others.forEach {
            it.setBackgroundResource(R.drawable.yearlybuttoncolor)
            it.setTextColor(ContextCompat.getColor(requireContext(), R.color.boldTextColor))
        }

        // Handle visibility of custom input field
        binding.llSecurityDeposit.visibility = if (showCustom) View.VISIBLE else View.GONE
        securityCustom = showCustom
    }

}
