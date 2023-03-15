package com.example.donacionsangre.UI.Main.Perfil

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.donacionsangre.UI.Main.Perfil.Editar_Info.model.Editar
import com.example.donacionsangre.UI.Main.Perfil.Editar_Info.model.EditarResponse
import com.example.donacionsangre.UI.Main.Perfil.model.Info
import com.example.donacionsangre.UI.Main.Perfil.model.InfoResponse
import com.example.donacionsangre.network.Api
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class FragmentPerfilViewModel: ViewModel() {
    val info = MutableLiveData<Info>()
    fun getInfo() {
        val response = Api.retrofitService.getInfoUsuario()
        response.enqueue(object: Callback<InfoResponse> {

            override fun onResponse(
                call: Call<InfoResponse>,
                response: Response<InfoResponse>
            ) {
                if(response.body()?.user != null) info.value = response.body()?.user

            }

            override fun onFailure(call: Call<InfoResponse>, t: Throwable) {
                println(t)
            }

        })
    }
    
}




