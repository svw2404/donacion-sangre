package com.example.donacionsangre.UI.Main.Certificado

import android.view.Menu
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.donacionsangre.UI.Main.Certificado.GenerarCertificado.Model.Certificados
import com.example.donacionsangre.UI.Main.Certificado.GenerarCertificado.Model.CertificadosResponse
import com.example.donacionsangre.UI.Main.Perfil.Editar_Info.model.Editar
import com.example.donacionsangre.UI.Main.Perfil.Editar_Info.model.EditarResponse
import com.example.donacionsangre.network.Api
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class FragmentCertificadoViewModel : ViewModel(){
    val _Certificados = MutableLiveData<ArrayList<Certificados>>()
    val certificados: LiveData<ArrayList<Certificados>>
        get() = _Certificados

    fun getCertificados() {
        val response = Api.retrofitService.getCertificados("Bearer 218|KHMwMB1d1LGNTqLIUHb4UtBLs0FgNuSLnKU3BqLA")
        response.enqueue(object: Callback<CertificadosResponse> {

            override fun onResponse(
                call: Call<CertificadosResponse>,
                response: Response<CertificadosResponse>
            ) {
                if(response.body()?.data != null) {
                    _Certificados.value = response.body()?.data
                }
            }
            override fun onFailure(call: Call<CertificadosResponse>, t: Throwable) {
                println(t)
            }

        })
    }

    /*fun putInfos(user: Editar) {
        val response = Api.retrofitService.putInfo("Bearer 214|FRRv0VSo0DuJytqzUjfmYsGpa4VtwMtsQZVYpfwK", user)
        response.enqueue(object: Callback<EditarResponse> {

            override fun onResponse(
                call: Call<EditarResponse>,
                response: Response<EditarResponse>
            ) {
                println(response.body()?.user)
                if(response.body()?.user != null) {
                    datos_info.value = response.body()?.user
                }
            }
            override fun onFailure(call: Call<EditarResponse>, t: Throwable) {
                println(t)
            }
        })
    }*/
}