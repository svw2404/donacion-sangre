package com.example.donacionsangre.UI.Main.Perfil.Contrasena

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.donacionsangre.UI.Main.Login.model.LoginResponse
import com.example.donacionsangre.network.Api
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
lateinit var x: String
class FragmentCambiarContraViewModel: ViewModel() {

    val datos_pass = MutableLiveData<Password>()

    fun cambiarP(password: Password) {

        val response = Api.retrofitService.postCambiarPass("Bearer 211|WpT2M0XflXC2F4GDJQUwLBvzkAxR6bGlbWHovGhU", password)

        response.enqueue(object: Callback<Status> {

            override fun onResponse(
                call: Call<Status>,
                response: Response<Status>
            ) {


                println(response.body()?.mensaje)
                if(response.body()?.mensaje != null) {
                    //println("old password: ${response.body()?.password?.oldPass}, new passoword: ${response.body()?.password?.newPassword}")
                        //datos_pass.value = response.body()?.password
                    println("Mensaje: ${response.body()?.mensaje}")

                }else{
                    println("new password is null")
                }
            }
            override fun onFailure(call: Call<Status>, t: Throwable) {
                println(t.printStackTrace())
            }
        })
    }
}
