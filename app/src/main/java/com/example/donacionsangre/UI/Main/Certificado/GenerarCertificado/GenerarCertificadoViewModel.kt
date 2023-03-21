package com.example.donacionsangre.UI.Main.Certificado.GenerarCertificado

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.donacionsangre.UI.Main.Certificado.GenerarCertificado.Model.GenerarCertiResponse
import com.example.donacionsangre.UI.Main.Certificado.GenerarCertificado.Model.Message
import com.example.donacionsangre.UI.Main.Mapa.model.Locales
import com.example.donacionsangre.UI.Main.Mapa.model.LocalesResponse
import com.example.donacionsangre.network.Api
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class GenerarCertificadoViewModel : ViewModel() {
    val _locales = MutableLiveData<ArrayList<Locales>>()
    val locales: MutableLiveData<ArrayList<Locales>>
        get() = _locales
    val certificados = MutableLiveData<GenerarCertiResponse>()

    fun getLocales() {
        val response = Api.retrofitService.getLocales()
        response.enqueue(object: Callback<LocalesResponse> {

            override fun onResponse(
                call: Call<LocalesResponse>,
                response: Response<LocalesResponse>
            ) {
//                val locales_objeto = Locales(locales)
                if(response.body()?.data != null) _locales.value = response.body()?.data
                Log.d("mapa","Funciona")
            }

            override fun onFailure(call: Call<LocalesResponse>, t: Throwable) {
                println(t)
            }

        })
    }

    fun setCertificadoss(fecha: String, local_donacion_id: Int){
        val response = Api.retrofitService.setCertificados(GenerarCertiResponse(fecha, local_donacion_id
        ))
        response.enqueue(object: Callback<Message>{
            override fun onResponse(
                call: Call<Message>,
                response: Response<Message>
            ) {
                print(response.body()?.status)
                print(response.body()?.message)
                if(response.body()?.status != null) {

                }
            }

            override fun onFailure(call: Call<Message>, t: Throwable) {
                print(t)
            }

        })
    }
}

