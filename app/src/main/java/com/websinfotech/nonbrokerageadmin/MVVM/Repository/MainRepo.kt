package com.websinfotech.nonbrokerageadmin.MVVM.Repository

import android.content.Context
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.Login.LoginRequest
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.Login.LoginResponse
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.viewproperty.ViewPropertiesResponse
import com.websinfotech.nonbrokerageadmin.MVVM.ApproveOrDisapprove.ApproveOrDisapproveRequest
import com.websinfotech.nonbrokerageadmin.MVVM.ApproveOrDisapprove.ApproveOrDisapproveResponse
import com.websinfotech.nonbrokerageadmin.MVVM.RequestBuilder
import com.websinfotech.nonbrokerageadmin.MVVM.Service
import dagger.hilt.android.qualifiers.ActivityContext
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import javax.inject.Inject

class MainRepo @Inject constructor(@ActivityContext val context: Context) {
    private val request: Service = RequestBuilder.retrofit.create(Service::class.java)


    private val _login   = MutableLiveData<LoginResponse>()
    val loginLiveData : LiveData<LoginResponse>
        get() = _login

    fun loginFun(body: LoginRequest) {
        val result = request.loginServices(body)
        result.enqueue(object : Callback<LoginResponse?> {
            override fun onResponse(
                call: Call<LoginResponse?>,
                response: Response<LoginResponse?>
            ) {
                if(response.code()==200){
                    _login.postValue(response.body())
                }
            }

            override fun onFailure(call: Call<LoginResponse?>, t: Throwable) {

            }
        })
    }

    private val  _approveOrDisapprove = MutableLiveData<ApproveOrDisapproveResponse>()
    val approveOrDisapproveLiveData : LiveData<ApproveOrDisapproveResponse>
        get() = _approveOrDisapprove

    fun approveAndDisapproveFun(body : ApproveOrDisapproveRequest){
        val result = request.approveOrDisapprove(body)
        result.enqueue(object : Callback<ApproveOrDisapproveResponse?> {
            override fun onResponse(
                call: Call<ApproveOrDisapproveResponse?>,
                response: Response<ApproveOrDisapproveResponse?>
            ) {
                if(response.code()==200){
                    _approveOrDisapprove.postValue(response.body())
                }
            }

            override fun onFailure(call: Call<ApproveOrDisapproveResponse?>, t: Throwable) {

            }
        })
    }

    private val _viewProperties = MutableLiveData<ViewPropertiesResponse>()

    val viewPropertiesLiveData:LiveData<ViewPropertiesResponse> get() = _viewProperties

    fun viewPropertiesFun() {
        val result = request.viewProperty()
        result.enqueue(object : Callback<ViewPropertiesResponse?> {
            override fun onResponse(
                call: Call<ViewPropertiesResponse?>,
                response: Response<ViewPropertiesResponse?>
            ) {
                _viewProperties.postValue(response.body())
            }

            override fun onFailure(call: Call<ViewPropertiesResponse?>, t: Throwable) {

            }
        })
    }

}