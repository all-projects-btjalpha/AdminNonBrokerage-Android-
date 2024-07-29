package com.websinfotech.nonbrokerageadmin.MVVM.ViewModel

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.Login.LoginRequest
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.Login.LoginResponse
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.viewproperty.ViewPropertiesResponse
import com.websinfotech.nonbrokerageadmin.MVVM.ApproveOrDisapprove.ApproveOrDisapproveRequest
import com.websinfotech.nonbrokerageadmin.MVVM.ApproveOrDisapprove.ApproveOrDisapproveResponse
import com.websinfotech.nonbrokerageadmin.MVVM.Repository.MainRepo
import javax.inject.Inject

class MainViewModel @Inject constructor(private val repo: MainRepo) : ViewModel() {


    val loginLiveData: LiveData<LoginResponse>
        get() = repo.loginLiveData

    fun loginViewModel(body: LoginRequest) {
        repo.loginFun(body)

    }

    val approveOrDisapproveLiveData : LiveData<ApproveOrDisapproveResponse>
        get() = repo.approveOrDisapproveLiveData

    fun approveAndDisapproveLiveData(body : ApproveOrDisapproveRequest){
        repo.approveAndDisapproveFun(body)
    }

    val viewPropertiesLiveData:LiveData<ViewPropertiesResponse> get() = repo.viewPropertiesLiveData

    fun viewProperties() {
        repo.viewPropertiesFun()
    }


}