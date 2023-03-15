package com.example.donacionsangre.UI.Main.Perfil.Editar_Info

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.donacionsangre.UI.Main.Perfil.Editar_Info.model.Editar
import com.example.donacionsangre.UI.Main.Perfil.Editar_Info.model.EditarResponse

import com.example.donacionsangre.network.Api
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response


        
class FragmentEditarInfoViewModel: ViewModel() {
    
    val datos_info = MutableLiveData<Editar>()

    fun putInfos(user: Editar) {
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
    }
}
