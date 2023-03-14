package com.example.donacionsangre.UI.Main.Perfil

import android.content.Context
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.Toast
import com.example.donacionsangre.R
import com.example.donacionsangre.databinding.FragmentCambiarContraBinding
import com.example.donacionsangre.network.Api
import com.google.android.material.textfield.TextInputLayout
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class FragmentCambiarContra : Fragment() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        val binding = FragmentCambiarContraBinding.inflate(inflater, container, false)

//        Api.retrofitService.getSolicitudes().enqueue(object: Callback<String> { // para que lo haga en otro hilo
//            override fun onResponse(call: Call<String>, response: Response<String>) {
//                binding.TextViewMensaje.text = response.body()
//            }
//
//            override fun onFailure(call: Call<String>, t: Throwable) {
//                binding.TextViewMensaje.text = "Failure: " + t.message
//            }
//        })

        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_cambiar_contra, container, false)
    }
}