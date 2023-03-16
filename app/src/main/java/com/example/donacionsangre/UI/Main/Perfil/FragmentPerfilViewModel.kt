package com.example.donacionsangre.UI.Main.Perfil

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.donacionsangre.UI.Main.Perfil.Editar_Info.model.Editar
import com.example.donacionsangre.UI.Main.Perfil.Editar_Info.model.EditarResponse
import com.example.donacionsangre.UI.Main.Perfil.model.Info

import com.example.donacionsangre.databinding.FragmentPerfilBinding
import com.example.donacionsangre.network.Api
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class FragmentPerfilViewModel: ViewModel() {

    val info = MutableLiveData<Info>()


    fun getInfo() {
        val response = Api.retrofitService.getInfoUsuario("Bearer 214|FRRv0VSo0DuJytqzUjfmYsGpa4VtwMtsQZVYpfwK")

        response.enqueue(object: Callback<Info> {

            override fun onResponse(
                call: Call<Info>,
                response: Response<Info>
            ) {
                println("nombre ${response.body()?.nombre}")
                println("apellido ${response.body()?.apellido}")
                println("correo ${response.body()?.correo}")
                println("sexo ${response.body()?.sexo}")
                val info_objeto = Info(response.body()?.nombre.toString(),response.body()?.apellido.toString(),
                    response.body()?.sexo.toString(), response.body()?.fecha_nacimiento.toString(), response.body()?.correo.toString(),
                    response.body()?.nro_cedula.toString(), response.body()?.ult_vez_donado.toString())

                if(response.body()?.nombre != null) {
                    info.value = info_objeto
                }
            }
            override fun onFailure(call: Call<Info>, t: Throwable) {
                println(t)
            }

        })
    }
    
}




