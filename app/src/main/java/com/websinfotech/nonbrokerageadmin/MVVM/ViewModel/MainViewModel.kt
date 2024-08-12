package com.websinfotech.nonbrokerageadmin.MVVM.ViewModel

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.DeleteUserRequest
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.Login.LoginRequest
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.Login.LoginResponse
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.latestuser.LatestUserRequest
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.latestuser.LatestUserResponse
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.latestuser.TopUserExploreResponse
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.userdetail.UserDetailResponse
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.viewproperty.DeleteUserResponse
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.viewproperty.ViewPropertiesResponse
import com.websinfotech.nonbrokerageadmin.MVVM.ApproveOrDisapprove.ApproveOrDisapproveRequest
import com.websinfotech.nonbrokerageadmin.MVVM.ApproveOrDisapprove.ApproveOrDisapproveResponse
import com.websinfotech.nonbrokerageadmin.MVVM.Repository.MainRepo
import com.websinfotech.nonbrokerageadmin.Model.AdminHomePageModel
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

    val deleteUserLiveData:LiveData<DeleteUserResponse> get() = repo.deleteUserLiveData
    fun deleteUser(body :DeleteUserRequest){
        repo.deleteUser(body)
    }

    val adminHomePageModelLiveData: LiveData<AdminHomePageModel> get() = repo.adminHomePageModelLiveData
    fun homePageadmin(){
        repo.homePageadmin()
    }

    val getUserProfileLiveData : LiveData<UserDetailResponse> get() = repo.getUserProfileLiveData
    fun getUserProfile(body: DeleteUserRequest){
        repo.getUserProfile(body)
    }


    val latestUserApiLiveData : LiveData<LatestUserResponse> get() = repo.latestUserApiLiveData
    fun latestUserApi(body:LatestUserRequest){
        repo.latestUserApi(body)
    }


    val topUserExploreLiveData : LiveData<TopUserExploreResponse> get() = repo.topUserExploreLiveData
    fun topUserExplore(body:LatestUserRequest){
        repo.topUserExplore(body)
    }
}