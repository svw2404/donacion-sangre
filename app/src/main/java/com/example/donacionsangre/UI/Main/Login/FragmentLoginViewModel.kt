package com.example.donacionsangre.UI.Main.Login

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.donacionsangre.UI.Main.Login.model.Login
import com.example.donacionsangre.UI.Main.Login.model.LoginResponse
import com.example.donacionsangre.UI.Main.Solicitud.model.Solicitud
import com.example.donacionsangre.UI.Main.Solicitud.model.SolicitudesResponse
import com.example.donacionsangre.network.Api
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class FragmentLoginViewModel : ViewModel() {
    val logins = MutableLiveData<ArrayList<Login>>()

    fun enviarDatosLogin() {
        var obj = Login("alan@gmail.com", "123")
        val response = Api.retrofitService.enviarDatosLogin(obj)
        response.enqueue(object: Callback<LoginResponse> {

            override fun onResponse(
                call: Call<LoginResponse>,
                response: Response<LoginResponse>
            ) {
                if(response.body()?.data != null){
                    logins.value = response.body()?.data
                    println("Email enviado: ${logins.value?.get(0)}, Pass enviada: ${logins.value?.get(0)}")
                }else{
                    println("Response is null")
                }
            }

            override fun onFailure(call: Call<LoginResponse>, t: Throwable) {
                println(t)
            }



        })
    }
}