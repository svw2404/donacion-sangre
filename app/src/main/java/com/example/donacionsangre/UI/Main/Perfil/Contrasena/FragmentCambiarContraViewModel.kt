package com.example.donacionsangre.UI.Main.Perfil.Contrasena

import android.app.Application
import android.content.Context
import android.widget.Toast
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.donacionsangre.network.Api
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
class FragmentCambiarContraViewModel(application: Application) : AndroidViewModel(application) {

//lateinit var context: Context


    fun cambiarP(password: Password) {
        val context = getApplication<Application>().applicationContext
        val response = Api.retrofitService.postCambiarPass("Bearer 211|WpT2M0XflXC2F4GDJQUwLBvzkAxR6bGlbWHovGhU", password)

        response.enqueue(object: Callback<Status> {

            override fun onResponse(
                call: Call<Status>,
                response: Response<Status>
            ) {
                println(response.body()?.mensaje)
                if(response.body()?.mensaje != null) {
                    println("Mensaje: ${response.body()?.mensaje}")
                    Toast.makeText(context, "Contraseña guardada correctamente", Toast.LENGTH_LONG).show()

                }else{
                    println("Contrasenha invalida")
                    Toast.makeText(context, "Contraseña incorrecta", Toast.LENGTH_LONG).show()
                }
            }
            override fun onFailure(call: Call<Status>, t: Throwable) {
                println(t.printStackTrace())
            }
        })
    }


}
