package com.example.donacionsangre.UI.Main.Perfil.model

import com.google.gson.annotations.SerializedName
import java.io.Serializable


data class Info(
    @SerializedName("name") var nombre: String,
    @SerializedName("surname") var apellido: String,
    @SerializedName("sexo") var sexo: String,
    @SerializedName("fecha_nacimiento") var fecha_nacimiento: String,
    @SerializedName("email") var correo: String,
    @SerializedName("nro_cedula") var nro_cedula: String,
    @SerializedName("ult_vez_donado") var ult_vez_donado: String,
    @SerializedName("id") var id: Int,


): Serializable

