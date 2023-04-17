package com.example.donacionsangre.UI.Main.Solicitud.model

import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class SolicitudesResponse(@SerializedName("data")val data:ArrayList<Solicitud>)

data class Solicitud(
    @SerializedName("nombre_apellido_donatario") var nombre_apellido_donatario: String,
    @SerializedName("telefono_contacto") var telefono_contacto: String,
    @SerializedName("cedula_donatario") var cedula_donatario: String,
    @SerializedName("establecimiento") var establecimiento: String,
    @SerializedName("volumenes_necesarios") var volumenes_necesarios:String,
    @SerializedName("fecha_limite") var fecha_limite: String,
    @SerializedName("solicitud") var solicitud: String,
    @SerializedName("tipo_sangre") var tipo_sangre: Int,
    @SerializedName("creado_por") var creado_por: String,
    @SerializedName("id") var id: Int,


):Serializable



