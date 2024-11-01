package com.websinfotech.nonbrokerageadmin.MVVM.Repository

import android.content.Context
import android.util.Log
import android.widget.Toast
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.nonbrokerageadmin.MVVM.APIModel.Locations.City.CityRequest
import com.nonbrokerageadmin.MVVM.APIModel.Locations.City.CityResponse
import com.nonbrokerageadmin.MVVM.APIModel.Locations.State.StateLocationsResponse
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.ActiveAndInactiveUsers.ActiveAndInactiveRequest
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.ActiveAndInactiveUsers.ActiveInactiveResponse
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.AdminChat.ChatUsers.AllChatUserResponse
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.AdminChat.ChatUsers.AllChatUsersRequest
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.AdminChat.FetchMessages.FetchMessagesRequest
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.AdminChat.FetchMessages.FetchMessagesResponse
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.AdminChat.SendMessages.SendMessagesRequest
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.AdminChat.SendMessages.SendMessagesResponse
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.AllReview.AllReviewRequest
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.AllReview.AllReviewResponse
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.DeleteAPIs.DeleteRating.DeleteReviewRequest
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.DeleteAPIs.DeleteRating.DeleteReviewResponse
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.DeleteUserRequest
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.Login.LoginRequest
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.Login.LoginResponse
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.SearchUser.SearchUserResponse
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.SearchUser.searchUserRequest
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
import com.websinfotech.nonbrokerageadmin.MVVM.RequestBuilder
import com.websinfotech.nonbrokerageadmin.MVVM.Service
import com.websinfotech.nonbrokerageadmin.Model.AdminHomePageModel
import dagger.hilt.android.qualifiers.ActivityContext
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import javax.inject.Inject

class MainRepo @Inject constructor(@ActivityContext val context: Context) {
    private val request: Service = RequestBuilder.retrofit.create(Service::class.java)

    private val _login = MutableLiveData<LoginResponse>()
    val loginLiveData: LiveData<LoginResponse>
        get() = _login

    fun loginFun(body: LoginRequest) {
        val result = request.loginServices(body)
        result.enqueue(object : Callback<LoginResponse?> {
            override fun onResponse(
                call: Call<LoginResponse?>,
                response: Response<LoginResponse?>
            ) {
                if (response.code() == 200) {
                    _login.postValue(response.body())
                }
            }

            override fun onFailure(call: Call<LoginResponse?>, t: Throwable) {

            }
        })
    }

    private val _approveOrDisapprove = MutableLiveData<ApproveOrDisapproveResponse>()
    val approveOrDisapproveLiveData: LiveData<ApproveOrDisapproveResponse>
        get() = _approveOrDisapprove

    fun approveAndDisapproveFun(body: ApproveOrDisapproveRequest) {
        val result = request.approveOrDisapprove(body)
        result.enqueue(object : Callback<ApproveOrDisapproveResponse?> {
            override fun onResponse(
                call: Call<ApproveOrDisapproveResponse?>,
                response: Response<ApproveOrDisapproveResponse?>
            ) {
                if (response.code() == 200) {
                    _approveOrDisapprove.postValue(response.body())
                }
            }

            override fun onFailure(call: Call<ApproveOrDisapproveResponse?>, t: Throwable) {

            }
        })
    }

    private val _viewProperties = MutableLiveData<ViewPropertiesResponse>()

    val viewPropertiesLiveData: LiveData<ViewPropertiesResponse> get() = _viewProperties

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

    private val _deleteUser = MutableLiveData<DeleteUserResponse>()
    val deleteUserLiveData: LiveData<DeleteUserResponse>
        get() = _deleteUser

    fun deleteUser(body: DeleteUserRequest) {
        val result = request.deleteUser(body)
        result.enqueue(object : Callback<DeleteUserResponse?> {
            override fun onResponse(
                call: Call<DeleteUserResponse?>,
                response: Response<DeleteUserResponse?>
            ) {
                _deleteUser.postValue(response.body())
            }

            override fun onFailure(call: Call<DeleteUserResponse?>, t: Throwable) {

            }
        })
    }

    private val _getUserProfile = MutableLiveData<UserDetailResponse>()
    val getUserProfileLiveData: LiveData<UserDetailResponse>
        get() = _getUserProfile

    fun getUserProfile(body: DeleteUserRequest) {
        val result = request.getUserProfile(body)
//        result.enqueue(object : Callback<UserDetailResponse?>{})
        result.enqueue(object : Callback<UserDetailResponse> {
            override fun onResponse(
                call: Call<UserDetailResponse>,
                response: Response<UserDetailResponse>
            ) {
                _getUserProfile.postValue(response.body())
            }

            override fun onFailure(call: Call<UserDetailResponse>, t: Throwable) {
//
            }
        })
    }

    private val _homePageadmin = MutableLiveData<AdminHomePageModel>()
    val adminHomePageModelLiveData: LiveData<AdminHomePageModel>
        get() = _homePageadmin

    fun homePageadmin() {
        val result = request.homePageadmin()
        result.enqueue(object : Callback<AdminHomePageModel?> {
            override fun onResponse(
                call: Call<AdminHomePageModel?>,
                response: Response<AdminHomePageModel?>
            ) {
                _homePageadmin.postValue(response.body())
            }

            override fun onFailure(call: Call<AdminHomePageModel?>, t: Throwable) {
//
            }
        })
    }


    private val _latestUserApi = MutableLiveData<LatestUserResponse>()
    val latestUserApiLiveData: LiveData<LatestUserResponse>
        get() = _latestUserApi

    fun latestUserApi(body: LatestUserRequest) {
        val result = request.latestUserApi(body)
        result.enqueue(object : Callback<LatestUserResponse?> {
            override fun onResponse(
                call: Call<LatestUserResponse?>,
                response: Response<LatestUserResponse?>
            ) {
                _latestUserApi.postValue(response.body())
            }

            override fun onFailure(call: Call<LatestUserResponse?>, t: Throwable) {

            }
        })
    }

    private val _topUserExplore = MutableLiveData<TopUserExploreResponse>()
    val topUserExploreLiveData: LiveData<TopUserExploreResponse>
        get() = _topUserExplore

    fun topUserExplore(body: LatestUserRequest) {
        val result = request.topUserExplore(body)
        result.enqueue(object : Callback<TopUserExploreResponse> {
            override fun onResponse(
                call: Call<TopUserExploreResponse?>,
                response: Response<TopUserExploreResponse?>
            ) {
                _topUserExplore.postValue(response.body())
            }

            override fun onFailure(call: Call<TopUserExploreResponse?>, t: Throwable) {

            }
        })
    }

    private val _adminForgetEmail = MutableLiveData<AdminForgetEmailResponse>()
    val adminForgetEmailLiveData: LiveData<AdminForgetEmailResponse>
        get() = _adminForgetEmail

    fun adminForgetEmail(body: AdminForgetEmailRequest) {
        val result = request.adminForgetEmail(body)
        result.enqueue(object : Callback<AdminForgetEmailResponse> {
            override fun onResponse(
                call: Call<AdminForgetEmailResponse>,
                response: Response<AdminForgetEmailResponse>
            ) {
                _adminForgetEmail.postValue(response.body())
            }

            override fun onFailure(call: Call<AdminForgetEmailResponse>, t: Throwable) {
//
            }
        })
    }

    private val _adminForgetPassword = MutableLiveData<AdminConfirmPassResponse>()
    val adminForgetPasswordLiveData: LiveData<AdminConfirmPassResponse>
        get() = _adminForgetPassword

    fun adminForgetPassword(body: AdminConfirmPassRequest) {
        val result = request.adminForgetPassword(body)
        result.enqueue(object : Callback<AdminConfirmPassResponse> {
            override fun onResponse(
                call: Call<AdminConfirmPassResponse>,
                response: Response<AdminConfirmPassResponse>
            ) {
                _adminForgetPassword.postValue(response.body())
            }

            override fun onFailure(call: Call<AdminConfirmPassResponse>, t: Throwable) {
//
            }
        })
    }

    private val _adminGetPropertyDetail = MutableLiveData<GetPropertyDetailResponse>()
    val adminGetPropertyDetailLiveData: LiveData<GetPropertyDetailResponse>
        get() = _adminGetPropertyDetail

    fun adminGetPropertyDetail(body: GetPropertyDetailRequest) {
        val result = request.adminGetPropertyDetail(body)
        result.enqueue(object : Callback<GetPropertyDetailResponse> {
            override fun onResponse(
                call: Call<GetPropertyDetailResponse>,
                response: Response<GetPropertyDetailResponse>
            ) {
                _adminGetPropertyDetail.postValue(response.body())
            }

            override fun onFailure(call: Call<GetPropertyDetailResponse>, t: Throwable) {

            }
        })
    }

    private val _ViewParticularUserProperty = MutableLiveData<ViewParticularProperty>()
    val ViewParticularUserPropertyLiveData: LiveData<ViewParticularProperty>
        get() = _ViewParticularUserProperty

    fun ViewParticularUserProperty(body: DeleteUserRequest) {
        val result = request.ViewParticularUserProperty(body)
        result.enqueue(object : Callback<ViewParticularProperty> {
            override fun onResponse(
                call: Call<ViewParticularProperty>,
                response: Response<ViewParticularProperty>
            ) {
                _ViewParticularUserProperty.postValue(response.body())
            }

            override fun onFailure(call: Call<ViewParticularProperty>, t: Throwable) {
                println("_ViewParticularUserProperty Failed")
                println(t.message)
            }
        })
    }

    private val _adminExploreProperty = MutableLiveData<ExplorePropertyResponse>()
    val adminExplorePropertyLiveData: LiveData<ExplorePropertyResponse>
        get() = _adminExploreProperty

    fun adminExploreProperty() {
        val result = request.adminExploreProperty()
        result.enqueue(object : Callback<ExplorePropertyResponse> {
            override fun onResponse(
                call: Call<ExplorePropertyResponse>,
                response: Response<ExplorePropertyResponse>
            ) {
                _adminExploreProperty.postValue(response.body())
            }

            override fun onFailure(call: Call<ExplorePropertyResponse>, t: Throwable) {
//
            }
        })
    }

    private val _adminAddFeature = MutableLiveData<AddFeatureResponse>()
    val adminAddFeatureLiveData: LiveData<AddFeatureResponse>
        get() = _adminAddFeature

    fun adminAddFeature(body: AddFeatureRename) {
        val result = request.adminAddFeature(body)
        result.enqueue(object : Callback<AddFeatureResponse> {
            override fun onResponse(
                call: Call<AddFeatureResponse>,
                response: Response<AddFeatureResponse>
            ) {
                _adminAddFeature.postValue(response.body())
            }

            override fun onFailure(call: Call<AddFeatureResponse>, t: Throwable) {

            }
        })
    }

    private val _deleteProperty = MutableLiveData<DeletePropertyResponse>()
    val deletePropertyLiveData: LiveData<DeletePropertyResponse>
        get() = _deleteProperty

    fun deleteProperty(body: DeletePropertyRequest) {
        val result = request.deleteProperty(body)
        result.enqueue(object : Callback<DeletePropertyResponse> {
            override fun onResponse(
                call: Call<DeletePropertyResponse>,
                response: Response<DeletePropertyResponse>
            ) {
                _deleteProperty.postValue(response.body())
            }

            override fun onFailure(call: Call<DeletePropertyResponse>, t: Throwable) {

            }
        })
    }

    private val _featuredProperty = MutableLiveData<AllFeatureResponse>()
    val featuredPropertyLiveData: LiveData<AllFeatureResponse> get() = _featuredProperty
    fun featuredProperty() {
        val result = request.featuredProperty()
        result.enqueue(object : Callback<AllFeatureResponse?> {
            override fun onResponse(
                call: Call<AllFeatureResponse?>,
                response: Response<AllFeatureResponse?>
            ) {
                _featuredProperty.postValue(response.body())
            }

            override fun onFailure(call: Call<AllFeatureResponse?>, t: Throwable) {

            }
        })
    }

    private val _featuredRequestList = MutableLiveData<FeatureRequestListResponse>()
    val featuredRequestListLiveData: LiveData<FeatureRequestListResponse> get() = _featuredRequestList
    fun featuredRequestList(body: FeatureListRequest) {
        val result = request.featuredRequestList(body)
        result.enqueue(object : Callback<FeatureRequestListResponse?> {
            override fun onResponse(
                call: Call<FeatureRequestListResponse?>,
                response: Response<FeatureRequestListResponse?>
            ) {
                _featuredRequestList.postValue(response.body())
            }

            override fun onFailure(call: Call<FeatureRequestListResponse?>, t: Throwable) {
//
            }
        })
    }

    private val _adminHomePage = MutableLiveData<HomePageAdminResponse>()
    val adminHomePageLiveData: LiveData<HomePageAdminResponse> get() = _adminHomePage
    fun adminHomePage() {
        val result = request.adminHomePage()
        result.enqueue(object : Callback<HomePageAdminResponse?> {
            override fun onResponse(
                call: Call<HomePageAdminResponse?>,
                response: Response<HomePageAdminResponse?>
            ) {
                _adminHomePage.postValue(response.body())
            }

            override fun onFailure(call: Call<HomePageAdminResponse?>, t: Throwable) {
//
            }
        })
    }

    private val _editPropertyApi = MutableLiveData<EditPropertyApiResponse>()
    val editPropertyApiLiveData: LiveData<EditPropertyApiResponse> get() = _editPropertyApi
    fun editPropertyApi(body: EditPropertyApiRequest) {
        val result = request.editPropertyApi(body)
        result.enqueue(object : Callback<EditPropertyApiResponse> {
            override fun onResponse(
                call: Call<EditPropertyApiResponse>,
                response: Response<EditPropertyApiResponse>
            ) {
                _editPropertyApi.postValue(response.body())
            }

            override fun onFailure(call: Call<EditPropertyApiResponse>, t: Throwable) {
//
            }
        })
    }


    private val _searchResponse = MutableLiveData<SearchResponse>()
    val searchLiveData: LiveData<SearchResponse>
        get() = _searchResponse

    fun searchFun(searchRequest: SearchRequest) {
        val result = request.searchService(searchRequest)
        result.enqueue(object : Callback<SearchResponse?> {
            override fun onResponse(
                call: Call<SearchResponse?>,
                response: Response<SearchResponse?>
            ) {
                _searchResponse.postValue(response.body())
//                if (response.code() == 20}
            }

            override fun onFailure(call: Call<SearchResponse?>, t: Throwable) {
                Toast.makeText(context, t.message, Toast.LENGTH_SHORT).show()

            }
        })
    }

    private val _paymentHistoryGet = MutableLiveData<PaymentHistoryShowResponse>()
    val paymentHistoryGetLiveData: LiveData<PaymentHistoryShowResponse> get() = _paymentHistoryGet
    fun paymentHistoryGet() {
        val result = request.paymentHistoryGet()
        result.enqueue(object : Callback<PaymentHistoryShowResponse> {
            override fun onResponse(
                call: Call<PaymentHistoryShowResponse>,
                response: Response<PaymentHistoryShowResponse>
            ) {
                _paymentHistoryGet.postValue(response.body())
            }

            override fun onFailure(call: Call<PaymentHistoryShowResponse>, t: Throwable) {
//
            }
        })
    }

    private val _activeInactiveUser = MutableLiveData<ActiveInactiveResponse>()

    val activeInactiveUserLiveData: LiveData<ActiveInactiveResponse>
        get() = _activeInactiveUser

    fun activeInactiveUser(body: ActiveAndInactiveRequest) {
        val result = request.activeInactiveUser(body)
        result.enqueue(object : Callback<ActiveInactiveResponse?> {
            override fun onResponse(
                call: Call<ActiveInactiveResponse?>,
                response: Response<ActiveInactiveResponse?>
            ) {
                if (response.code() == 200) {
                    _activeInactiveUser.postValue(response.body())
                }
            }

            override fun onFailure(call: Call<ActiveInactiveResponse?>, t: Throwable) {

            }
        })

    }

    private val _dateWisePaymentApi = MutableLiveData<DateWisePaymentResponse>()
    val dateWisePaymentApiLiveData: LiveData<DateWisePaymentResponse> get() = _dateWisePaymentApi
    fun dateWisePaymentApi(body: DatewisePaymentRequest) {
        val result = request.dateWisePaymentApi(body)
        result.enqueue(object : Callback<DateWisePaymentResponse> {
            override fun onResponse(
                call: Call<DateWisePaymentResponse>,
                response: Response<DateWisePaymentResponse>
            ) {
                _dateWisePaymentApi.postValue(response.body())
            }

            override fun onFailure(call: Call<DateWisePaymentResponse>, t: Throwable) {
//
            }
        })
    }

    private val _getCityResponse = MutableLiveData<CityResponse>()
    val getCityLiveData: LiveData<CityResponse>
        get() = _getCityResponse

    fun getCityFun(body: CityRequest) {
        val result = request.getCity(body)
        result.enqueue(object : Callback<CityResponse?> {
            override fun onResponse(call: Call<CityResponse?>, response: Response<CityResponse?>) {
                if (response.code() == 200) {
                    _getCityResponse.postValue(response.body())
                }
            }

            override fun onFailure(call: Call<CityResponse?>, t: Throwable) {
            }
        })
    }

    private val _getStatesResponse = MutableLiveData<StateLocationsResponse>()
    val getStatesLiveData: LiveData<StateLocationsResponse>
        get() = _getStatesResponse

    fun getStatesFun() {
        val result = request.getState()
        result.enqueue(object : Callback<StateLocationsResponse?> {
            override fun onResponse(
                call: Call<StateLocationsResponse?>,
                response: Response<StateLocationsResponse?>
            ) {
                if (response.code() == 200) {
                    _getStatesResponse.postValue(response.body())
                }
            }

            override fun onFailure(call: Call<StateLocationsResponse?>, t: Throwable) {

            }
        })
    }


    private val _searchUserResponse = MutableLiveData<SearchUserResponse>()
    val getSearchUserLiveData: LiveData<SearchUserResponse>
        get() = _searchUserResponse

    fun searchUserFun(body: searchUserRequest) {
        val result = request.searchUserService(body)
        result.enqueue(object : Callback<SearchUserResponse?> {
            override fun onResponse(
                call: Call<SearchUserResponse?>,
                response: Response<SearchUserResponse?>
            ) {
                if (response.code() == 200) {
                    _searchUserResponse.postValue(response.body())
                }
            }

            override fun onFailure(call: Call<SearchUserResponse?>, t: Throwable) {

            }
        })

    }

    private val _chatUsersResponse = MutableLiveData<AllChatUserResponse>()
    val chatUsersLiveData: LiveData<AllChatUserResponse>
        get() = _chatUsersResponse

    fun chatUsersFun(body: AllChatUsersRequest) {
        val result = request.chatUsersServices()
        result.enqueue(object : Callback<AllChatUserResponse?> {
            override fun onResponse(
                call: Call<AllChatUserResponse?>,
                response: Response<AllChatUserResponse?>
            ) {
                if (response.code() == 200) {
                    _chatUsersResponse.postValue(response.body())
                }
            }

            override fun onFailure(call: Call<AllChatUserResponse?>, t: Throwable) {

            }
        })
    }

    private val _sendMessagesResponse = MutableLiveData<SendMessagesResponse>()
    val sendMessagesLiveData: LiveData<SendMessagesResponse>
        get() = _sendMessagesResponse

    fun sendMessagesFun(body: SendMessagesRequest) {
        val result = request.sendMessagesServices(body)
        result.enqueue(object : Callback<SendMessagesResponse?> {
            override fun onResponse(
                call: Call<SendMessagesResponse?>,
                response: Response<SendMessagesResponse?>
            ) {
                if (response.code() == 200) {
                    _sendMessagesResponse.postValue(response.body())
                }
            }

            override fun onFailure(call: Call<SendMessagesResponse?>, t: Throwable) {

            }
        })
    }

    private val _fetchMessagesResponse = MutableLiveData<FetchMessagesResponse>()
    val fetchMessagesLiveData: LiveData<FetchMessagesResponse>
        get() = _fetchMessagesResponse

    fun fetchMessagesFun(body: FetchMessagesRequest) {
        val result = request.fetchMessagesServices(body)
        result.enqueue(object : Callback<FetchMessagesResponse?> {
            override fun onResponse(
                call: Call<FetchMessagesResponse?>,
                response: Response<FetchMessagesResponse?>
            ) {
                if (response.code() == 200) {
                    _fetchMessagesResponse.postValue(response.body())
                }
            }

            override fun onFailure(call: Call<FetchMessagesResponse?>, t: Throwable) {

            }
        })
    }


    private val _deleteReviewResponse = MutableLiveData<DeleteReviewResponse>()
    val deleteReviewLiveData: LiveData<DeleteReviewResponse>
        get() = _deleteReviewResponse

    fun deleteReviewFun(body: DeleteReviewRequest) {
        val result = request.deleteReview(body)
        result.enqueue(object : Callback<DeleteReviewResponse?> {
            override fun onResponse(
                call: Call<DeleteReviewResponse?>,
                response: Response<DeleteReviewResponse?>
            ) {
                if (response.code() == 200) {
                    _deleteReviewResponse.postValue(response.body())
                }
            }

            override fun onFailure(call: Call<DeleteReviewResponse?>, t: Throwable) {

            }
        })
    }

    private val _allReviewListResponse = MutableLiveData<AllReviewResponse>()
    val allReviewListLiveData: LiveData<AllReviewResponse>
        get() = _allReviewListResponse

    fun allReviewsFun(body : AllReviewRequest){
        val result = request.allReviewServices(body)
        result.enqueue(object : Callback<AllReviewResponse?> {
            override fun onResponse(
                call: Call<AllReviewResponse?>,
                response: Response<AllReviewResponse?>
            ) {
                if(response.code()==200){
                    _allReviewListResponse.postValue(response.body())
                }
            }

            override fun onFailure(call: Call<AllReviewResponse?>, t: Throwable) {

            }
        })
    }

}