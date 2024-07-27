package com.websinfotech.nonbrokerageadmin.MVVM.Repository

import android.content.Context
import com.websinfotech.nonbrokerageadmin.MVVM.RequestBuilder
import com.websinfotech.nonbrokerageadmin.MVVM.Service
import dagger.hilt.android.qualifiers.ActivityContext
import javax.inject.Inject

class MainRepo @Inject constructor(@ActivityContext val context: Context) {
    private val request: Service = RequestBuilder.retrofit.create(Service::class.java)





}