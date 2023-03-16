package com.example.donacionsangre.UI.Main.Solicitud.model

import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class SolicitudesResponse(@SerializedName("data")val data:ArrayList<Solicitud>)

data class Solicitud(
    @SerializedName("id") var id: Int,
    @SerializedName("created_at") var createdAt: String,
    @SerializedName("updated_at") var updated_dat: String,
    @SerializedName("solicitud") var solicitud: String,
    @SerializedName("creado_por") var creado_por: Int,
    @SerializedName("fecha_limite") var fecha_limite: String,
    @SerializedName("id_estado") var id_estado: Int,
    @SerializedName("volumenes_necesarios") var volumenes_necesarios:String,
    @SerializedName("nombre_apellido_donatario") var nombre_apellido_donatario: String,
    @SerializedName("cedula_donatario") var cedula_donatario: String,
    @SerializedName("telefono_contacto") var telefono_contacto: String,
    @SerializedName("tipo_sangre") var tipo_sangre: Int,
    @SerializedName("establecimiento") var establecimiento: String,

):Serializable