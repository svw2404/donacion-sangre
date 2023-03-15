package com.example.donacionsangre.UI.Main.Perfil.Editar_Info

import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.donacionsangre.UI.Main.Perfil.Editar_Info.model.Editar
import com.example.donacionsangre.UI.Main.Perfil.Editar_Info.model.EditarResponse
import com.example.donacionsangre.databinding.FragmentEditarInfoBinding

import com.example.donacionsangre.network.Api
import org.w3c.dom.Text
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response


        
class FragmentEditarInfoViewModel: ViewModel() {
    
    val datos = MutableLiveData<Editar>()

    fun putInfo() {
        val response = Api.retrofitService.putInfo()
        response.enqueue(object: Callback<EditarResponse> {

            override fun onResponse(
                call: Call<EditarResponse>,
                response: Response<EditarResponse>
            ) {
                if(response.body()?.user != null) datos.value = response.body()?.user
            }

            override fun onFailure(call: Call<EditarResponse>, t: Throwable) {
                println(t)
            }

        })
    }




}