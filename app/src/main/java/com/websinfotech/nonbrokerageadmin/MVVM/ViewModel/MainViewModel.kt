package com.websinfotech.nonbrokerageadmin.MVVM.ViewModel

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.Login.LoginRequest
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.Login.LoginResponse
import com.websinfotech.nonbrokerageadmin.MVVM.Repository.MainRepo
import javax.inject.Inject

class MainViewModel @Inject constructor(private val repo: MainRepo) : ViewModel() {


    val loginLiveData: LiveData<LoginResponse>
        get() = repo.loginLiveData

    fun loginViewModel(body: LoginRequest) {
        repo.loginFun(body)

    }

}