package com.example.donacionsangre.UI.Main.Solicitud

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.donacionsangre.UI.Main.Mapa.model.Locales
import com.example.donacionsangre.UI.Main.Mapa.model.LocalesResponse
import com.example.donacionsangre.UI.Main.Perfil.Editar_Info.model.Editar
import com.example.donacionsangre.UI.Main.Perfil.Editar_Info.model.EditarResponse
import com.example.donacionsangre.UI.Main.Solicitud.model.Solicitud
import com.example.donacionsangre.UI.Main.Solicitud.model.SolicitudesResponse
import com.example.donacionsangre.network.Api
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class FragmentNuevaSolicitudViewModel : ViewModel() {
    val _locales = MutableLiveData<ArrayList<Locales>>()
    val locales: LiveData<ArrayList<Locales>>
        get() = _locales

    fun getLocales() {
        val response = Api.retrofitService.getLocales()
        response.enqueue(object: Callback<LocalesResponse> {

            override fun onResponse(
                call: Call<LocalesResponse>,
                response: Response<LocalesResponse>
            ) {
                if(response.body()?.data != null) _locales.value = response.body()?.data
                Log.d("mapa","Funciona")
            }

            override fun onFailure(call: Call<LocalesResponse>, t: Throwable) {
                println(t)
            }

        })
    }

    val sol_info = MutableLiveData<ArrayList<Solicitud>>()

    fun postSolicitud(data: ArrayList<Solicitud>, token: String) {
        val response = Api.retrofitService.postSolicitud("Bearer " + token, data)
        response.enqueue(object: Callback<SolicitudesResponse> {

            override fun onResponse(
                call: Call<SolicitudesResponse>,
                response: Response<SolicitudesResponse>
            ) {
                println(response.body()?.data)
                if(response.body()?.data != null) {
                    sol_info.value = response.body()?.data
                }
            }
            override fun onFailure(call: Call<SolicitudesResponse>, t: Throwable) {
                println(t)
            }
        })
    }













}