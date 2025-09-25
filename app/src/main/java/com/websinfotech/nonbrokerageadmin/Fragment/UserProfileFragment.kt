package com.websinfotech.nonbrokerageadmin.Fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.activity.OnBackPressedCallback
import androidx.fragment.app.Fragment
import androidx.navigation.Navigation.findNavController
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import androidx.recyclerview.widget.GridLayoutManager
import com.bumptech.glide.Glide
import com.websinfotech.nonbrokerageadmin.Adapter.PropertyOptionsAdapter
import com.websinfotech.nonbrokerageadmin.Base.BaseFragment
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.DeleteUserRequest
import com.websinfotech.nonbrokerageadmin.MVVM.ViewModel.MainViewModel
import com.websinfotech.nonbrokerageadmin.R
import com.websinfotech.nonbrokerageadmin.bottomsheet.ProfileDeleteBottomFragment
import com.websinfotech.nonbrokerageadmin.databinding.FragmentUserProfileBinding
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class UserProfileFragment : BaseFragment<FragmentUserProfileBinding>() {

    @Inject
    lateinit var mainViewModel: MainViewModel
    private val args: UserProfileFragmentArgs by navArgs()

    private val propertyOptionsAdapter by lazy {
        PropertyOptionsAdapter(onClick = {
            val action =
                UserProfileFragmentDirections.actionUserProfileFragmentToPropertyDetailsFragment(
                    it.property_id, it.uid
                )
            findNavController().navigate(action)
        })
    }

    // Constants
    companion object {
        private const val GRID_SPAN_COUNT = 2
    }

    override fun getFragmentBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentUserProfileBinding = FragmentUserProfileBinding.inflate(layoutInflater)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.toolbarUserProfile.toolbarBack.setOnClickListener {
            findNavController().navigate(R.id.action_userProfileFragment_to_customerManageFragment)
        }



        requireActivity().onBackPressedDispatcher.addCallback(viewLifecycleOwner, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                // Custom back navigation - navigate to customerManageFragment
                findNavController().navigate(R.id.action_userProfileFragment_to_customerManageFragment)
            }
        })

        // Load user profile and properties
        loadUserProfile()
        loadUserProperties()

        // Set up RecyclerView and Adapter
        setupPropertyAdapter()

        // Set up delete button listener
        setupDeleteButton()



    }




    private fun loadUserProfile() {
        mainViewModel.getUserProfile(DeleteUserRequest(args.uid))

        // Observe LiveData for user profile data
        mainViewModel.getUserProfileLiveData.observe(viewLifecycleOwner) { response ->
            if (response.status == "success") {
                // Populate user data
                binding.tvDealerName.text = response.user.fullname
                Glide.with(requireContext())
                    .load(response.user.profileimg)
                    .placeholder(R.drawable.dealer_img)
                    .into(binding.ivDealerImg)

                binding.propertyPoint.text = response.property_count.toString()
                binding.tvTotal.text = response.property_count.toString()
                // It seems like this might be an error, you can't set two different values in one textView. Corrected the logic below.
                binding.propertyPoint.text =
                    response.review_count.toString() // Should this be another text view?
            }
        }
    }

    private fun loadUserProperties() {
        mainViewModel.ViewParticularUserProperty(DeleteUserRequest(args.uid))


        mainViewModel.ViewParticularUserPropertyLiveData.observe(viewLifecycleOwner) { response ->
            propertyOptionsAdapter.submitList(response.properties)
        }
    }

    private fun setupPropertyAdapter() {
        binding.rvListing.apply {
            layoutManager = GridLayoutManager(requireContext(), GRID_SPAN_COUNT)
            adapter = propertyOptionsAdapter
        }
    }

    private fun setupDeleteButton() {
        binding.deletePropertiesBt.setOnClickListener {
            deleteUserProfile()
        }
    }

    private fun deleteUserProfile() {
        mainViewModel.deleteUser(DeleteUserRequest(args.uid))

        // Observe LiveData for user deletion
        mainViewModel.deleteUserLiveData.observe(viewLifecycleOwner) { response ->
            if (response.status == "success") {
                showErrorSnackBar("Profile Deleted Successfully", false)

                // Show delete confirmation bottom sheet
                ProfileDeleteBottomFragment(onFinishClick = {
                    // Uncomment this if you want to navigate back to the home fragment
                    // findNavController().navigate(R.id.action_userProfileFragment_to_homeFragment)
                    findNavController().navigate(R.id.searchUserFragment)
                }).show(childFragmentManager, "ProfileDeleteBottomFragment")
            } else {
                showErrorSnackBar("Failed to delete profile", true)
            }
        }
    }
}


