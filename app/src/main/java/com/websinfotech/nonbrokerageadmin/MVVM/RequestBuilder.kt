package com.websinfotech.nonbrokerageadmin.MVVM

import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.DeleteUserRequest
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.Login.LoginRequest
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.Login.LoginResponse
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.addfeature.AddFeatureRename
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.addfeature.AddFeatureResponse
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.approvedispproveprop.ActiveInactiveUserResponse
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.datewisepayment.DateWisePaymentResponse
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.datewisepayment.DatewisePaymentRequest
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.deleteprop.DeletePropertyRequest
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.deleteprop.DeletePropertyResponse
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.editproperty.EditPropertyApiRequest
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.editproperty.EditPropertyApiResponse
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.exploreproperty.ExplorePropertyResponse
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.featured.AllFeatureResponse
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.featurerequest.FeatureListRequest
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.featurerequest.FeatureRequestListResponse
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.forget.AdminConfirmPassRequest
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.forget.AdminConfirmPassResponse
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.forget.AdminForgetEmailRequest
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.forget.AdminForgetEmailResponse
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.homepageadmin.HomePageAdminResponse
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.latestuser.LatestUserRequest
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.latestuser.LatestUserResponse
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.latestuser.TopUserExploreResponse
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.paymenthstory.PaymentHistoryShowResponse
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.propertydetail.GetPropertyDetailRequest
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.propertydetail.GetPropertyDetailResponse
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.propertydetail.ViewParticularProperty
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.search.SearchRequest
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.search.SearchResponse
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.userdetail.UserDetailResponse
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.viewproperty.DeleteUserResponse
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.viewproperty.ViewPropertiesResponse
import com.websinfotech.nonbrokerageadmin.MVVM.ApproveOrDisapprove.ApproveOrDisapproveRequest
import com.websinfotech.nonbrokerageadmin.MVVM.ApproveOrDisapprove.ApproveOrDisapproveResponse
import com.websinfotech.nonbrokerageadmin.Model.AdminHomePageModel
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
    private const val BASE_URL = "https://nonbrokerage.in/api/"

    val retrofit: Retrofit =
        Retrofit.Builder().baseUrl(BASE_URL).client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
}

interface Service {
    @HTTP(method = "POST", path = "admin_login.php", hasBody = true)
    fun loginServices( @Body loginRequest: LoginRequest): Call<LoginResponse>

    @POST("apr_disapr_property.php")
    fun approveOrDisapprove(@Body approveOrDisapproveRequest: ApproveOrDisapproveRequest) : Call<ApproveOrDisapproveResponse>

    @POST("view_property.php")
    fun viewProperty() : Call<ViewPropertiesResponse>

    @POST("delete_user.php")
    fun deleteUser(@Body deleteUserRequest : DeleteUserRequest) :  Call<DeleteUserResponse>

     @GET("admin_home.php")
     fun homePageadmin() : Call<AdminHomePageModel>

     @POST("get_user_profile.php")
     fun getUserProfile(@Body deleteUserRequest: DeleteUserRequest) : Call<UserDetailResponse>

     @POST("latest_users.php")
     fun latestUserApi(@Body latestUserRequest: LatestUserRequest) :Call<LatestUserResponse>

     @POST("top_user_page.php")
     fun topUserExplore(@Body latestUserRequest: LatestUserRequest) :Call<TopUserExploreResponse>

     @POST("admin_forgetpass.php")
     fun adminForgetEmail(@Body adminForgetEmailRequest: AdminForgetEmailRequest) : Call<AdminForgetEmailResponse>

     @POST("confirm_password.php")
     fun adminForgetPassword(@Body adminConfirmPassRequest: AdminConfirmPassRequest) :Call<AdminConfirmPassResponse>


     @POST("admin_get_property.php")
     fun adminGetPropertyDetail(@Body getPropertyDetailRequest: GetPropertyDetailRequest) : Call<GetPropertyDetailResponse>

     @POST("view_property.php")
     fun ViewParticularUserProperty(@Body deleteUserRequest: DeleteUserRequest)  : Call<ViewParticularProperty>

     @GET("admin_view_property.php")
     fun adminExploreProperty() : Call<ExplorePropertyResponse>

     @POST("featured_property.php")
     fun adminAddFeature(@Body addFeatureRename: AddFeatureRename) : Call<AddFeatureResponse>

     @POST("delete_property.php")
     fun deleteProperty(@Body deletePropertyRequest: DeletePropertyRequest) : Call<DeletePropertyResponse>

     @POST("featured_property_pages.php")
     fun featuredProperty() : Call<AllFeatureResponse>

    @POST("admin_search_property.php")
    fun searchService(@Body searchRequest : SearchRequest): Call<SearchResponse>

    @POST("featured_request_list.php")
    fun featuredRequestList(@Body featureListRequest: FeatureListRequest ) : Call<FeatureRequestListResponse>


    @POST("admin_home.php")
    fun adminHomePage() : Call<HomePageAdminResponse>


    @POST("admin_edit_property.php")
    fun editPropertyApi(@Body editPropertyApiRequest: EditPropertyApiRequest) : Call<EditPropertyApiResponse>

    @POST("admin_payment_history.php")
    fun paymentHistoryGet() : Call<PaymentHistoryShowResponse>


    @POST("active_inactive_user.php")
    fun activeInactiveUser(@Body featureListRequest: FeatureListRequest) : Call<ActiveInactiveUserResponse>

    @POST("payment_date_wise.php")
    fun dateWisePaymentApi(@Body datewisePaymentRequest: DatewisePaymentRequest) : Call<DateWisePaymentResponse>



}