package com.example.donacionsangre.UI.Main.Certificado.GenerarCertificado.Model

import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class GenerarCertiResponse(
    @SerializedName("fecha_donacion") val fecha_donacion: String,
    @SerializedName("local_donacion_id") val local_donacion_id: Int,
): Serializable

data class Message(
    @SerializedName("message") val message: String,
    @SerializedName("status") val status: Boolean,
): Serializable

