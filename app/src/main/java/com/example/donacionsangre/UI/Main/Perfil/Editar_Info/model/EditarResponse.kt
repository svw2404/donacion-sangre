package com.example.donacionsangre.UI.Main.Perfil.Editar_Info.model

import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class EditarResponse(@SerializedName("user")val user: Editar)

data class Editar(
    @SerializedName("name") var nombre: String,
    @SerializedName("surname") var apellido: String,
    @SerializedName("sexo") var sexo: String,
    @SerializedName("fecha_nacimiento") var fecha_nacimiento: String,
    @SerializedName("email") var correo: String,
    @SerializedName("id") var id: Int,
    @SerializedName("nro_cedula") var nro_cedula: String,
    @SerializedName("created_at") var created_at: String,
    @SerializedName("updated_at") var updated_at: String,
    @SerializedName("ult_vez_donado") var ult_vez_donado: String?,
    @SerializedName("email_verified_at") var email_verified_at: String?,

):Serializable

/*"name": "M",
"surname": "Lugo",
"password": "123",
"email": "asd@gmail.com",
"fecha_nacimiento": "1998-12-09",
"sexo": "M",
"nro_cedula": "127645342"*/