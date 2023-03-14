package com.example.donacionsangre.UI.Main.Mapa.model

import com.google.gson.annotations.SerializedName

data class LocalesResponse(@SerializedName("data")val data:ArrayList<Locales>)

data class Locales(
    @SerializedName("id") var id: Int,
    @SerializedName("local_donacion") var local_donacion: String,
    @SerializedName("longitud") var longitud: Float,
    @SerializedName("latitud") var latitud: Float,
    @SerializedName("creado_por") var creado_por: String?,
    @SerializedName("direccion") var direccion: String,
    @SerializedName("hora_apertura") var hora_apertura: Int,
    @SerializedName("hora_cierre") var hora_cierre: Int,
)