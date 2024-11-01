package com.websinfotech.nonbrokerageadmin.MVVM.ViewModel

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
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
import com.websinfotech.nonbrokerageadmin.MVVM.Repository.MainRepo
import com.websinfotech.nonbrokerageadmin.Model.AdminHomePageModel
import dagger.hilt.android.lifecycle.HiltViewModel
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

    val adminForgetEmailLiveData : LiveData<AdminForgetEmailResponse> get() = repo.adminForgetEmailLiveData
    fun adminForgetEmail(body:AdminForgetEmailRequest){
        repo.adminForgetEmail(body)
    }

    val adminForgetPasswordLiveData : LiveData<AdminConfirmPassResponse> get() = repo.adminForgetPasswordLiveData
    fun adminForgetPassword(body : AdminConfirmPassRequest){
        repo.adminForgetPassword(body)
    }

    val adminGetPropertyDetailLiveDate : LiveData<GetPropertyDetailResponse> get() = repo.adminGetPropertyDetailLiveData
    fun adminGetPropertyDetail(body:GetPropertyDetailRequest){
        repo.adminGetPropertyDetail(body)
    }

    val ViewParticularUserPropertyLiveData : LiveData<ViewParticularProperty> get() = repo.ViewParticularUserPropertyLiveData
    fun ViewParticularUserProperty(body: DeleteUserRequest){
        repo.ViewParticularUserProperty(body)
    }

    val adminExplorePropertyLiveData : LiveData<ExplorePropertyResponse> get() = repo.adminExplorePropertyLiveData
    fun adminExploreProperty(){
        repo.adminExploreProperty()
    }

    val adminAddFeatureLiveData : LiveData<AddFeatureResponse> get() = repo.adminAddFeatureLiveData
    fun adminAddFeature(body : AddFeatureRename){
        repo.adminAddFeature(body)
    }
    val deletePropertyLiveData : LiveData<DeletePropertyResponse> get() = repo.deletePropertyLiveData
    fun deleteProperty(body: DeletePropertyRequest){
        repo.deleteProperty(body)
    }

    val featuredPropertyLiveData : LiveData<AllFeatureResponse> get() = repo.featuredPropertyLiveData
    fun featuredPropertyVM(){
        repo.featuredProperty()
    }

    val searchLiveData : LiveData<SearchResponse>
        get() = repo.searchLiveData
    fun searchViewModel(body : SearchRequest){
        repo.searchFun(body)
    }

    val featuredRequestListLiveData : LiveData<FeatureRequestListResponse> get() = repo.featuredRequestListLiveData
    fun featuredRequestList(body:FeatureListRequest){
        repo.featuredRequestList(body)
    }

    val adminHomePageLiveData : LiveData<HomePageAdminResponse> get() = repo.adminHomePageLiveData
    fun adminHomePage(){
        repo.adminHomePage()
    }

    val editPropertyApiLiveData :  LiveData<EditPropertyApiResponse> get() = repo.editPropertyApiLiveData
    fun editPropertyApi(body : EditPropertyApiRequest){
        repo.editPropertyApi(body)
    }

    val paymentHistoryGetLiveData : LiveData<PaymentHistoryShowResponse> get() = repo.paymentHistoryGetLiveData
    fun paymentHistoryGet(){
        repo.paymentHistoryGet()
    }

    val activeInactiveUserLiveData : LiveData<ActiveInactiveResponse> get() = repo.activeInactiveUserLiveData
    fun activeInactiveUser(body : ActiveAndInactiveRequest){
        repo.activeInactiveUser(body)
    }

    val dateWisePaymentApiLiveData : LiveData<DateWisePaymentResponse> get() = repo.dateWisePaymentApiLiveData
    fun dateWisePaymentApi(body : DatewisePaymentRequest){
        repo.dateWisePaymentApi(body)
    }

    val getCityLiveData : LiveData<CityResponse>
        get() = repo.getCityLiveData
    fun getCityViewModel(body : CityRequest){
        repo.getCityFun(body)
    }

    val getStateLiveData : LiveData<StateLocationsResponse>
        get() = repo.getStatesLiveData
    fun getStateViewModel(){
        repo.getStatesFun()
    }

    val searchUserLiveData : LiveData<SearchUserResponse>
        get() = repo.getSearchUserLiveData

    fun getSearchUserViewModel(body : searchUserRequest){
        repo.searchUserFun(body)
    }

    val chatUsersLiveData : LiveData<AllChatUserResponse>
        get() = repo.chatUsersLiveData
    fun chatUserFun(body : AllChatUsersRequest){
        repo.chatUsersFun(body)
    }

    val fetchMessagesLiveData : LiveData<FetchMessagesResponse>
        get() = repo.fetchMessagesLiveData
    fun fetchMessagesFun(body : FetchMessagesRequest){
        repo.fetchMessagesFun(body)
    }

    val sendMessagesLiveData  : LiveData<SendMessagesResponse>
        get() = repo.sendMessagesLiveData
    fun sendMessagesFun(body : SendMessagesRequest){
        repo.sendMessagesFun(body)
    }

    val deleteReviewLiveData : LiveData<DeleteReviewResponse>
        get() = repo.deleteReviewLiveData
    fun deleteReviewFun(body : DeleteReviewRequest){
        repo.deleteReviewFun(body)
    }

    val allReviewLiveData : LiveData<AllReviewResponse>
        get() = repo.allReviewListLiveData
    fun allReviewFun (body : AllReviewRequest){
        repo.allReviewsFun(body)
    }


}