package com.example.donacionsangre.UI.Main.Login.model

import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class LoginResponse(
    @SerializedName("token")val token: String,
    @SerializedName("message")val message: String,
//    @SerializedName("user")val user: User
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
/*
"id": 39,
        "name": "Tony",
        "surname": "Stark",
        "fecha_nacimiento": "2022-11-29",
        "email": "tony@gmail.com",
        "email_verified_at": null,
        "nro_cedula": "122344",
        "created_at": "2022-11-29T12:08:35.000000Z",
        "updated_at": "2022-12-28T18:50:25.000000Z",
        "sexo": "H",
        "ult_vez_donado": "2022-11-22"
 */
data class Login(
    @SerializedName("email") var email: String,
    @SerializedName("password") var password: String
): Serializable