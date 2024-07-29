package com.websinfotech.nonbrokerageadmin.MVVM

import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.Login.LoginRequest
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.Login.LoginResponse
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.viewproperty.ViewPropertiesResponse
import com.websinfotech.nonbrokerageadmin.MVVM.ApproveOrDisapprove.ApproveOrDisapproveRequest
import com.websinfotech.nonbrokerageadmin.MVVM.ApproveOrDisapprove.ApproveOrDisapproveResponse
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Call
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.HTTP
import retrofit2.http.POST

object RequestBuilder {
    private val intercepter = HttpLoggingInterceptor().apply {
        this.level = HttpLoggingInterceptor.Level.BODY
    }
    private val client = OkHttpClient.Builder().apply { this.addInterceptor(intercepter) }.build()
    private const val BASE_URL = "https://carfashionhubs.in/non_brokerage/api/"

    val retrofit: Retrofit =
        Retrofit.Builder().baseUrl(BASE_URL).client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
}


interface Service {

    @HTTP(method = "POST", path = "login_email.php", hasBody = true)
    fun loginServices( @Body loginRequest: LoginRequest): Call<LoginResponse>


    @POST("apr_disapr_property.php")
    fun approveOrDisapprove(@Body approveOrDisapproveRequest: ApproveOrDisapproveRequest) : Call<ApproveOrDisapproveResponse>

    @POST("view_property.php")
    fun viewProperty() : Call<ViewPropertiesResponse>


}