package com.websinfotech.nonbrokerageadmin.Base

import android.app.Dialog
import android.graphics.Bitmap
import android.graphics.Color
import android.graphics.ImageDecoder
import android.graphics.drawable.ColorDrawable
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.provider.MediaStore
import android.util.Base64
import android.util.Patterns
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.viewbinding.ViewBinding
import com.google.android.material.snackbar.Snackbar
import com.websinfotech.nonbrokerageadmin.R
import java.io.ByteArrayOutputStream


abstract class BaseFragment<B : ViewBinding> : Fragment() {

    lateinit var binding: B
    lateinit var loader: Dialog
    val adminId = "e84598dd71eb99b8538f174f02e6196c"


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View? {
        binding = getFragmentBinding(inflater, container)
        dialogShow()
        //dialogShow()

        // Initialize Firebase Auth


        //    dialogShow()
        return binding.root
    }

//    fun dialogShow() {
//        loader = Dialog(requireContext())
//        loader.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
//        loader.setContentView(R.layout.layout_loader)
//        loader.setCancelable(true)
//    }
fun dialogShow() {
    loader = Dialog(requireContext())
    loader.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
    loader.setContentView(R.layout.layout_loader)
    loader.setCancelable(true)
}

    abstract fun getFragmentBinding(inflater: LayoutInflater, container: ViewGroup?): B

    fun isValidPhoneNumber(phoneNumber: String): Boolean {
        val phonePattern = Patterns.PHONE // Android's built-in phone number pattern
        return phonePattern.matcher(phoneNumber).matches()
    }

//    fun dialogShow() {
//        loader = Dialog(requireContext())
//        loader.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
//        loader.setContentView(R.layout.layout_loader)
//        loader.setCancelable(true)
//    }


    fun getStringImage(bmp: Bitmap): String {
        val baos = ByteArrayOutputStream()
        bmp.compress(Bitmap.CompressFormat.JPEG, 100, baos)
        val imageBytes = baos.toByteArray()
        val input: String = Base64.encodeToString(imageBytes, Base64.DEFAULT)
        return input
    }

    fun getCapturedImage(selectedPhotoUri: Uri): Bitmap {
        val bitmap = when {
            Build.VERSION.SDK_INT < 28 -> MediaStore.Images.Media.getBitmap(
                requireActivity().contentResolver,
                selectedPhotoUri
            )

            else -> {
                val source =
                    ImageDecoder.createSource(requireActivity().contentResolver, selectedPhotoUri)
                ImageDecoder.decodeBitmap(source)
            }
        }
        return bitmap
    }

    fun getRawNumberFromEditText(editText: EditText): Long {
        val text = editText.text.toString()
        val unformattedString = text.replace(Regex("[^\\d]"), "")
        return unformattedString.toLongOrNull() ?: 0
    }

    fun showErrorSnackBar(message: String, errorMessage: Boolean) {
        val snackBar =
            Snackbar.make(
                (requireActivity().findViewById(android.R.id.content)),
                message,
                Snackbar.LENGTH_LONG
            )
        val snackBarView = snackBar.view

        if (errorMessage) {
            snackBarView.setBackgroundColor(
                ContextCompat.getColor(
                    requireContext(),
                    R.color.colorSnackBarError
                )
            )
        } else {
            snackBarView.setBackgroundColor(
                ContextCompat.getColor(
                    requireContext(),
                    R.color.colorSnackBarSuccess
                )
            )
        }
        snackBar.show()
    }
    fun uppercaseLowerCase( text : String) : String {
        return   text.replaceFirstChar { it.uppercase() }.lowercase().replaceFirstChar { it.uppercase() }
    }
}
