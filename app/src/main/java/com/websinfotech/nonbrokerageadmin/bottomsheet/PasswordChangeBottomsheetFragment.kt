package com.websinfotech.nonbrokerageadmin.bottomsheet

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import com.websinfotech.nonbrokerageadmin.R


class PasswordChangeBottomsheetFragment(val onFinishClick: () -> Unit) : BottomSheetDialogFragment() {


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_password_change_bottomsheet, container, false)
    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val finishButton = view.findViewById<TextView>(R.id.tv_finish)
        finishButton.setOnClickListener {
            onFinishClick()
            dismiss()
        }
    }

}