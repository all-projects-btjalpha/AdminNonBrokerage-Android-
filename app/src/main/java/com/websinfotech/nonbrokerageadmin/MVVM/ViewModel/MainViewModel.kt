package com.websinfotech.nonbrokerageadmin.MVVM.ViewModel

import androidx.lifecycle.ViewModel
import com.websinfotech.nonbrokerageadmin.MVVM.Repository.MainRepo
import javax.inject.Inject

class MainViewModel @Inject constructor(private val repo: MainRepo) : ViewModel() {
}