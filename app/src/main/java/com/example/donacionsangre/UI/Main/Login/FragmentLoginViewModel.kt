package com.example.donacionsangre.UI.Main.Login

import android.content.Context
import android.content.SharedPreferences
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
import kotlin.coroutines.coroutineContext

class FragmentLoginViewModel : ViewModel() {
    val logins = MutableLiveData<Login>()

    fun enviarDatosLogin(email: String, password: String) {
        //var obj = Login("alan@gmail.com", "123")
        val response = Api.retrofitService.enviarDatosLogin(Login(email, password))
        response.enqueue(object: Callback<LoginResponse> {

            override fun onResponse(
                call: Call<LoginResponse>,
                response: Response<LoginResponse>
            ) {
                if(response.body()?.token != null){
                    //logins.value = response.body()?.email
//                    println("EmailEmail enviado: ${response.body()?.token}, Pass enviada: ${response.body()?.password}")
                    println("token: ${response.body()?.token}")
                    // guardar token en SharedPreferences
//                    val sharedpreferences: SharedPreferences= getApplication().getSharedPreferences("preference_key", Context.MODE_PRIVATE)

//wherever u want to get token
                    //String token = sharedpreferences.getString("token", "")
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