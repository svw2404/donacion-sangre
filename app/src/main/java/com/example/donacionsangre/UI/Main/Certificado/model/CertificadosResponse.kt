package com.example.donacionsangre.UI.Main.Certificado.GenerarCertificado.Model

import android.widget.DatePicker
import com.example.donacionsangre.UI.Main.Mapa.model.Locales
import com.google.gson.annotations.SerializedName
import java.util.Date

data class CertificadosResponse(@SerializedName("data")val data:ArrayList<Certificados>)

data class Certificados(
    @SerializedName("fecha_donacion") var fecha: String,
//    @SerializedName("name") var name: String,
    @SerializedName("local_donacion") var local_donacion: Int,
    @SerializedName("user_id") var userId: Int

)