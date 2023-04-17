package com.example.donacionsangre.UI.Main.Perfil.Login.model

import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class LoginResponse(
    @SerializedName("status") val status: Boolean?,
    @SerializedName("message") val message: String,
    @SerializedName("token") val token: String?,
    @SerializedName("user") val user: User?
): Serializable
data class User(
    @SerializedName("name")val name: String,
    @SerializedName("surname")val surname: String,
    @SerializedName("fecha_nacimiento")val fechaNacimiento: String,
    @SerializedName("email")val email: String,
    @SerializedName("nro_cedula")val nroCedula: String,
    @SerializedName("sexo")val sexo: String,
    @SerializedName("ult_vez_donado")val ultVezDonado: String
): Serializable

data class Login(
    @SerializedName("email") var email: String,
    @SerializedName("password") var password: String
): Serializable