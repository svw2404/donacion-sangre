package com.example.donacionsangre.UI.Main.Login.model

import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class LoginResponse(@SerializedName("data")val data: ArrayList<Login>)

data class Login(
    @SerializedName("email") var email: String,
    @SerializedName("password") var password: String
): Serializable