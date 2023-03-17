package com.example.donacionsangre.UI.Main.Solicitud

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.liveData
import com.example.donacionsangre.UI.Main.Mapa.model.Locales
import com.example.donacionsangre.UI.Main.Mapa.model.LocalesResponse
import com.example.donacionsangre.UI.Main.Solicitud.model.Solicitud
import com.example.donacionsangre.UI.Main.Solicitud.model.SolicitudesResponse
import com.example.donacionsangre.network.Api
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class FragmentSolicitudViewModel: ViewModel() {

    val _solicitudes = MutableLiveData<ArrayList<Solicitud>>()
    val solicitudes: LiveData<ArrayList<Solicitud>>
        get() = _solicitudes

    fun getSolicitudes() {
        val response = Api.retrofitService.getSolicitudes()
        response.enqueue(object: Callback<SolicitudesResponse>{

            override fun onResponse(
                call: Call<SolicitudesResponse>,
                response: Response<SolicitudesResponse>
            ) {
                if(response.body()?.data != null) {
                    _solicitudes.value?.clear()
                    _solicitudes.value = response.body()?.data
                }
            }

            override fun onFailure(call: Call<SolicitudesResponse>, t: Throwable) {
                println(t)
            }

        })
    }
    fun getFiltrar(token: String) {
        val response = Api.retrofitService.getFiltrar("Bearer "+ token)
        response.enqueue(object: Callback<SolicitudesResponse>{

            override fun onResponse(
                call: Call<SolicitudesResponse>,
                response: Response<SolicitudesResponse>
            ) {
                if(response.body()?.data != null) {
                    _solicitudes.value?.clear()

                    _solicitudes.value = response.body()?.data
                }
            }
            override fun onFailure(call: Call<SolicitudesResponse>, t: Throwable) {
                println(t)
            }

        })
    }

    fun eliminarSolicitud(token:String, id: Int){
        val response = Api.retrofitService.eliminarSolicitud(id, "Bearer "+ token)
        response.enqueue(object: Callback<SolicitudesResponse>{

            override fun onResponse(
                call: Call<SolicitudesResponse>,
                response: Response<SolicitudesResponse>
            ) {
                if(response.body()?.data != null) {
                    _solicitudes.value?.clear()
                    _solicitudes.value = response.body()?.data
                }
            }
            override fun onFailure(call: Call<SolicitudesResponse>, t: Throwable) {
                println(t)
            }

        })



    }
}