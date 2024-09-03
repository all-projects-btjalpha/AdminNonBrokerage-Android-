package com.websinfotech.nonbrokerageadmin.Fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.GridLayoutManager
import com.bumptech.glide.Glide
import com.websinfotech.nonbrokerageadmin.Adapter.PropertyOptionsAdapter
import com.websinfotech.nonbrokerageadmin.Base.BaseFragment
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.DeleteUserRequest
import com.websinfotech.nonbrokerageadmin.MVVM.ViewModel.MainViewModel
import com.websinfotech.nonbrokerageadmin.R
import com.websinfotech.nonbrokerageadmin.databinding.FragmentProfileBinding
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class ProfileFragment : BaseFragment<FragmentProfileBinding>() {
    lateinit var id :String

    @Inject
    lateinit var mainViewModel: MainViewModel

    private val propertyOptionsAdapter by lazy {
        PropertyOptionsAdapter(
            onClick = {
                val actions =
                    UserProfileFragmentDirections.actionUserProfileFragmentToPropertyDetailsFragment(
                        it.property_id,
                        it.uid
                    )
                findNavController().navigate(actions)
            }
        )
    }
    override fun getFragmentBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentProfileBinding = FragmentProfileBinding.inflate(layoutInflater)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        try {
         id= arguments?.getString("id") ?: "null"
        }catch (e:Exception){
        //
        }


//        binding.ivEditProfile.setOnClickListener {
//            findNavController().navigateUp()
//        }
//        mainViewModel.getUserProfile(DeleteUserRequest(id.toString()))
//        mainViewModel.getUserProfileLiveData.observe(viewLifecycleOwner) {
//            if (it.status == "success") {
//                binding.tvUserName.text = it.user.fullname
//                Glide.with(requireContext()).load(it.user.profileimg).placeholder(R.drawable.dealer_img).into(binding.profileImage)
//                binding.tvproperties.text = it.property_count.toString()
//                binding.tvreview.text = it.review_count.toString()
//                binding.tvTotal.text = it.property_count.toString()
//            }
//        }


        setAdapterProperty();
    }

    private fun setAdapterProperty() {
        binding.rvProfileProperties.apply {
            layoutManager =
                GridLayoutManager(requireContext(), 2)
            adapter = propertyOptionsAdapter
        }
    }


}