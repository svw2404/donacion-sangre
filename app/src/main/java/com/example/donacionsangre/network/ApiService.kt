package com.example.donacionsangre.network
import com.example.donacionsangre.UI.Main.Certificado.GenerarCertificado.Model.Certificados
import com.example.donacionsangre.UI.Main.Certificado.GenerarCertificado.Model.CertificadosResponse
import com.example.donacionsangre.UI.Main.Certificado.GenerarCertificado.Model.GenerarCertiResponse
import com.example.donacionsangre.UI.Main.Certificado.GenerarCertificado.Model.Message
import com.example.donacionsangre.UI.Main.Mapa.model.LocalesResponse
import com.example.donacionsangre.UI.Main.Perfil.Contrasena.Password
import com.example.donacionsangre.UI.Main.Perfil.Contrasena.Status
import com.example.donacionsangre.UI.Main.Perfil.Login.model.Login
import com.example.donacionsangre.UI.Main.Perfil.Login.model.LoginResponse
import com.example.donacionsangre.UI.Main.Perfil.Login.olvidaste_contra.EmailResponse

import com.example.donacionsangre.UI.Main.Registro.model.Registro
import com.example.donacionsangre.UI.Main.Registro.model.RegistroResponse
import com.example.donacionsangre.UI.Main.Perfil.Editar_Info.model.Editar
import com.example.donacionsangre.UI.Main.Perfil.Editar_Info.model.EditarResponse
import com.example.donacionsangre.UI.Main.Perfil.model.Info
import com.example.donacionsangre.UI.Main.Solicitud.model.NuevaSolicitud
import com.example.donacionsangre.UI.Main.Solicitud.model.NuevaSolicitudResponse
import com.example.donacionsangre.UI.Main.Solicitud.model.SolicitudesResponse
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST
import retrofit2.http.DELETE
import retrofit2.http.Path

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

    @POST("solicitudes/")
    fun postSolicitud(@Header("Authorization") authorization: String, @Body data: NuevaSolicitud): Call<NuevaSolicitudResponse>


    @GET("user/")
    fun getInfoUsuario(@Header("Authorization") authorization: String): Call<Info>

    @GET("solicitudes-protegido")
    fun getFiltrar(@Header("Authorization") authorization: String): Call<SolicitudesResponse>
    @GET("locales")
    fun getLocales(): Call<LocalesResponse>
    @POST("certificados")
    fun setCertificados(@Header("Authorization") authorization: String,@Body certificado: GenerarCertiResponse):Call<Message>
    @GET("certificados?desc=1")
    fun getCertificados(@Header("Authorization")authorization: String): Call<CertificadosResponse>
    @POST("login")
    fun enviarDatosLogin(@Body login: Login): Call<LoginResponse>
    @POST("cambiar-password/")
    fun postCambiarPass(@Header("Authorization") authorization: String, @Body password: Password): Call<Status>
    //fun enviarDatosLogin(email: String, password: String): Call<LoginResponse> ?

    @POST("registro")
    fun enviarRegistro(@Body registro: Registro): Call<RegistroResponse>

    @POST("reset-password/")
    fun enviarPass(@Body emailResponse: EmailResponse): Call<EmailResponse>

    @DELETE("solicitudes/{id}")
    fun eliminarSolicitud(@Path("id") id: Int, @Header("Authorization") authorization: String): Call<SolicitudesResponse>

}

object Api {
    val retrofitService: ApiService by lazy {
        retrofit.create(ApiService::class.java)
    }
}