package com.example.donacionsangre.network
import com.example.donacionsangre.UI.Main.Certificado.GenerarCertificado.Model.Certificados
import com.example.donacionsangre.UI.Main.Certificado.GenerarCertificado.Model.CertificadosResponse
import com.example.donacionsangre.UI.Main.Mapa.model.LocalesResponse
import com.example.donacionsangre.UI.Main.Perfil.Editar_Info.model.Editar
import com.example.donacionsangre.UI.Main.Perfil.Editar_Info.model.EditarResponse
import com.example.donacionsangre.UI.Main.Perfil.model.Info
import com.example.donacionsangre.UI.Main.Solicitud.model.SolicitudesResponse
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST

private const val BASE_URL = "http://192.168.16.90:8000/api/"
private val retrofit = Retrofit.Builder()
    .addConverterFactory(GsonConverterFactory.create())
    .baseUrl(BASE_URL)
    .build()

interface ApiService {
    @GET("solicitudes")
    fun getSolicitudes(): Call<SolicitudesResponse>

    @POST("editar-perfil/")
    fun putInfo(@Header("Authorization") authorization: String, @Body user: Editar): Call<EditarResponse>


    @GET("user/")
    fun getInfoUsuario(@Header("Authorization") authorization: String): Call<Info>
    @GET("locales")
    fun getLocales(): Call<LocalesResponse>
    @POST("certificados")
    fun setCertificados(@Body certificado: Certificados):Callback<CertificadosResponse>
    @GET("certificados?desc=1")
    fun getCertificados(@Header("Authorization")authorization: String): Call<CertificadosResponse>
}


object Api {
    val retrofitService: ApiService by lazy {
        retrofit.create(ApiService::class.java)
    }
}