package com.websinfotech.nonbrokerageadmin.Fragment

import android.content.SharedPreferences
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.bumptech.glide.Glide
import com.websinfotech.nonbrokerageadmin.Adapter.PropertyListingAdapter
import com.websinfotech.nonbrokerageadmin.Adapter.PropertyOptionsAdapter
import com.websinfotech.nonbrokerageadmin.Base.BaseFragment
import com.websinfotech.nonbrokerageadmin.Base.MySharedPreferences
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.DeleteUserRequest
import com.websinfotech.nonbrokerageadmin.MVVM.ViewModel.MainViewModel
import com.websinfotech.nonbrokerageadmin.R

import com.websinfotech.nonbrokerageadmin.bottomsheet.ProfileDeleteBottomFragment
import com.websinfotech.nonbrokerageadmin.databinding.FragmentUserProfileBinding
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class UserProfileFragment : BaseFragment<FragmentUserProfileBinding>() {


    lateinit var sharedPreferences: SharedPreferences

    @Inject
    lateinit var mainViewModel: MainViewModel


    private val args: UserProfileFragmentArgs by navArgs()



    private val propertyOptionsAdapter by lazy { PropertyOptionsAdapter(
        onClick = {
            val actions = UserProfileFragmentDirections.actionUserProfileFragmentToPropertyDetailsFragment(it.property_id,it.uid)
            findNavController().navigate(actions)
        }
    ) }

    override fun getFragmentBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentUserProfileBinding = FragmentUserProfileBinding.inflate(layoutInflater)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)


        binding.imgBackBtn.setOnClickListener {
            findNavController().navigate(R.id.action_userProfileFragment_to_homeFragment2)
        }

        val mySharedPreferences = MySharedPreferences(requireContext())
        val token = mySharedPreferences.getToken()
        val name = mySharedPreferences.getUserName()
        val image = mySharedPreferences.getUserImage()

        binding.userName.text = name

        mainViewModel.getUserProfile(DeleteUserRequest(args.uid))

        mainViewModel.ViewParticularUserProperty(DeleteUserRequest(args.uid))

        mainViewModel.ViewParticularUserPropertyLiveData.observe(viewLifecycleOwner){
            propertyOptionsAdapter.submitList(it.properties)
            propertyOptionsAdapter.notifyDataSetChanged()
        }


        mainViewModel.getUserProfileLiveData.observe(viewLifecycleOwner) {
            if (it.status == "success") {
                binding.tvProfile.text = it.user.fullname
//                Glide.with(requireContext()).load(image).placeholder(R.drawable.user_image)
//                    .into(binding.userImage);

                Glide.with(binding.root.context).load(it.user.profileimg).placeholder(R.drawable.user_image).into(binding.userImage)
                binding.userSold.text = it.property_count.toString()
                binding.userReview.text = it.review_count.toString()

                binding.tvTotalListing.text = it.property_count.toString()
            }
        }

        setAdapterProperty();
        binding.deleteProfile.setOnClickListener {
            deleteApi();
        }

    }

    private fun setAdapterProperty() {

            binding.rvListing.apply {
                layoutManager =
                    GridLayoutManager(requireContext(),2)
                adapter = propertyOptionsAdapter
            }


    }

    private fun deleteApi() {
        mainViewModel.deleteUser(DeleteUserRequest(args.uid))
       mainViewModel.deleteUserLiveData.observe(viewLifecycleOwner){
           if (it.status.equals("success")){
               showErrorSnackBar("Profile Delete Successfully",false)

               ProfileDeleteBottomFragment(onFinishClick = {
                   findNavController().navigate(R.id.action_userProfileFragment_to_homeFragment)
               }).show(childFragmentManager,"ProfileDeleteBottomFragment")

           }
       }
    }

}