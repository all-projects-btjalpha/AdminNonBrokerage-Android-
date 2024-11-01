package com.websinfotech.nonbrokerageadmin.DialogBox

import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.DialogFragment
import com.websinfotech.nonbrokerageadmin.Adapter.ImagePagerAdapter
import com.websinfotech.nonbrokerageadmin.R
import com.websinfotech.nonbrokerageadmin.databinding.FragmentImageViewPagerDialogBinding
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject


@AndroidEntryPoint
class ImageViewPagerDialogFragment(private val images: List<String>) : DialogFragment() {


    private val imageAdapter by lazy {
        ImagePagerAdapter { imageUrl ->
            Log.d("ImageClick", imageUrl)
        }
    }

    private lateinit var binding: FragmentImageViewPagerDialogBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentImageViewPagerDialogBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.viewPager.adapter = imageAdapter


        Log.d("ImageViewPager", images.toString())
        if (images.isNotEmpty()) {
            imageAdapter.submitList(images)
        } else {
            Log.e("ImageViewPager", "Image list is empty or null")
        }

        imageAdapter.submitList(images)


    }

    override fun onResume() {
        super.onResume()
        dialog?.window?.setLayout(600, 800)
        dialog?.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
    }
}