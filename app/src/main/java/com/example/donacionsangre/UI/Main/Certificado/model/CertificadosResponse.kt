package com.example.donacionsangre.UI.Main.Certificado.GenerarCertificado.Model

import android.widget.DatePicker
import com.example.donacionsangre.UI.Main.Mapa.model.Locales
import com.example.donacionsangre.UI.Main.Registro.model.User
import com.google.gson.annotations.SerializedName
import java.io.Serializable
import java.util.Date

data class CertificadosResponse(@SerializedName("data")val data:ArrayList<Certificados>):
    Serializable
data class Certificados(
    @SerializedName("fecha_donacion") var fecha: String,
    @SerializedName("local_donacion") var local_donacion: String,
    @SerializedName("user") var user: User
): Serializable

data class User(
    @SerializedName("name") var name: String,
    @SerializedName("surname") var surname: String,
    @SerializedName("nro_cedula") var nro_cedula: String,
    @SerializedName("sexo") var sexo: String
): Serializable
/*
"id": 31,
                "name": "Alan",
                "surname": "TORO",
                "fecha_nacimiento": "1999-10-22",
                "email": "alan@gmail.com",
                "email_verified_at": null,
                "nro_cedula": "4556730",
                "created_at": "2022-11-29T10:27:25.000000Z",
                "updated_at": "2023-03-17T19:39:06.000000Z",
                "sexo": "H",
                "ult_vez_donado": "2022-11-22"

 */