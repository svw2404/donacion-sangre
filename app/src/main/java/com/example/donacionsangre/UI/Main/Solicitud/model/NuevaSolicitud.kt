package com.example.donacionsangre.UI.Main.Solicitud.model

import com.google.gson.annotations.SerializedName
import java.io.Serializable


data class NuevaSolicitudResponse(@SerializedName("data")val data:NuevaSolicitud)

data class NuevaSolicitud(
    @SerializedName("solicitud") var solicitud: String,
    @SerializedName("fecha_limite") var fecha_limite: String,
    @SerializedName("volumenes_necesarios") var volumenes_necesarios: Int,
    @SerializedName("nombre_apellido_donatario") var nombre_apellido_donatario: String,
    @SerializedName("cedula_donatario") var cedula_donatario: String,
    @SerializedName("telefono_contacto") var telefono_contacto: String,
    @SerializedName("tipo_sangre") var tipo_sangre: Int,
    @SerializedName("establecimiento") var establecimiento: String,


    ): Serializable

