package com.websinfotech.nonbrokerageadmin.Base

import android.content.Context
import android.content.SharedPreferences

class MySharedPreferences(context: Context) {
    private var sharedPreferences: SharedPreferences = context.getSharedPreferences("mySharedPreferences", Context.MODE_PRIVATE)
    private val editor = sharedPreferences.edit()

    fun setToken(token: String) {
        editor.putString("token", token)
        editor.apply()
    }
    fun getToken(): String? {
        return sharedPreferences.getString("token", null)
    }


    fun setLoginStatus(isLoggedIn: Boolean) {
        sharedPreferences.edit().putBoolean("LOGIN_STATUS", isLoggedIn).apply()
    }

    fun getLoginStatus(): Boolean {
        return sharedPreferences.getBoolean("LOGIN_STATUS", false)
    }
    fun setUser(name : String? , number : String? , email: String?, userImage : String? ){
        editor.putString("name", name)
        editor.putString("number", number)
        editor.putString("email", email)
        editor.putString("userImage",userImage)
        editor.apply()
    }
    fun getUserName(): String?{
        return sharedPreferences.getString("name", null)
    }
    fun getUserNumber() : String? {
        return sharedPreferences.getString("number", null)
    }
    fun getUserEmail() : String? {
        return sharedPreferences.getString("email", null)
    }
    fun getUserImage() : String? {
        return sharedPreferences.getString("userImage", null)
    }

    fun clearSharedPreferences() {
        editor.clear()
        editor.apply()
    }

}