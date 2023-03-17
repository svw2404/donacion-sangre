package com.example.donacionsangre.UI.Main.Registro.model

import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class RegistroResponse(
    @SerializedName("token")val token: String,
    @SerializedName("message")val message: String,
    @SerializedName("user")val user: User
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

data class Registro(
    @SerializedName("name") var name: String,
    @SerializedName("surname") var surname: String,
    @SerializedName("password") var password: String,
    @SerializedName("email") var email: String,
    @SerializedName("fecha_nacimiento") var fecha_nacimiento: String,
    @SerializedName("sexo") var sexo: String,
    @SerializedName("nro_cedula") var nro_cedula: String,


    ): Serializable

/*
"name": "Alan",
    "surname": "Benitez",
    "password": "123",
    "email": "alan@gmail.comm",
    "fecha_nacimiento": "1998-12-09",
    "sexo": "M",
    "nro_cedula": "5166543"


 */