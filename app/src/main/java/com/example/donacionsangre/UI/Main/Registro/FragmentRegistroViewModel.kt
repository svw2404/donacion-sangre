package com.example.donacionsangre.UI.Main.Registro

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.donacionsangre.UI.Main.Perfil.model.Info
import com.example.donacionsangre.UI.Main.Registro.model.Registro
import com.example.donacionsangre.UI.Main.Registro.model.RegistroResponse
import com.example.donacionsangre.network.Api
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class FragmentRegistroViewModel : ViewModel() {
    val status = MutableLiveData<String>()

    fun enviarRegistro(registro: Registro) {
        val response = Api.retrofitService.enviarRegistro(registro)
        response.enqueue(object: Callback<RegistroResponse> {

            override fun onResponse(
                call: Call<RegistroResponse>,
                response: Response<RegistroResponse>
            ) {
                println(response.body())
                if(response.body()?.status != null){
                    status.value = response.body()?.status
                    //logins.value = response.body()?.email
//                    println("token: ${response.body()?.token}")
//                    println("User: ${response.body()?.user}")

                    // guardar token en SharedPreferences
//                    val sharedpreferences: SharedPreferences= getApplication().getSharedPreferences("preference_key", Context.MODE_PRIVATE)

//wherever u want to get token
                    //String token = sharedpreferences.getString("token", "")
                } else{
                    status.value = ""
                    println("Response is null")
                }
            }

            override fun onFailure(call: Call<RegistroResponse>, t: Throwable) {
                println(t)
            }



        })
    }
}