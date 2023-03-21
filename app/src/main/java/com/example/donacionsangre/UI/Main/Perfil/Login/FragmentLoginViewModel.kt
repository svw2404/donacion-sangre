package com.example.donacionsangre.UI.Main.Perfil.Login

import android.annotation.SuppressLint
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.donacionsangre.UI.Main.Perfil.Login.model.Login
import com.example.donacionsangre.UI.Main.Perfil.Login.model.LoginResponse
import com.example.donacionsangre.network.Api
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class FragmentLoginViewModel : ViewModel() {
    val logins = MutableLiveData<LoginResponse>()

    fun enviarDatosLogin(email: String, password: String) {
        //var obj = Login("alan@gmail.com", "123")
        val response = Api.retrofitService.enviarDatosLogin(Login(email, password))
        response.enqueue(object: Callback<LoginResponse> {

            @SuppressLint("SuspiciousIndentation")
            override fun onResponse(
                call: Call<LoginResponse>,
                response: Response<LoginResponse>
            ) {

                val login_objeto = LoginResponse(response.body()?.token.toString(),response.body()?.message.toString(),
                    response.body()?.user)

                if(response.body()?.token != null){
                    //logins.value = response.body()?.email
//                    println("EmailEmail enviado: ${response.body()?.token}, Pass enviada: ${response.body()?.password}")
                    println("token: ${response.body()?.token}")
                    println("mensaje: ${response.body()?.message}")
                    println("User: ${response.body()?.user}")
                    logins.value = login_objeto
                    // guardar token en SharedPreferences
//                    prefRepository.setToken(response.body()?.token)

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