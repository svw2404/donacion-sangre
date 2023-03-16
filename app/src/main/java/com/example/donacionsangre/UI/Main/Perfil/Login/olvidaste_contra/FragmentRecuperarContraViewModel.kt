package com.example.donacionsangre.UI.Main.Perfil.Login.olvidaste_contra

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.donacionsangre.UI.Main.Perfil.Editar_Info.model.Editar
import com.example.donacionsangre.UI.Main.Perfil.Editar_Info.model.EditarResponse
import com.example.donacionsangre.network.Api
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class FragmentRecuperarContraViewModel: ViewModel() {

    val email_info = MutableLiveData<String>()

    fun resetPass(emailResponse: EmailResponse) {
        val response = Api.retrofitService.enviarPass(emailResponse)
        response.enqueue(object: Callback<EmailResponse> {

            override fun onResponse(
                call: Call<EmailResponse>,
                response: Response<EmailResponse>
            ) {
                println(response.body()?.email)
                if(response.body()?.email != null) {
                    email_info.value = response.body()?.email.toString()
                }
            }
            override fun onFailure(call: Call<EmailResponse>, t: Throwable) {
                println(t)
            }
        })
    }
}
