package com.example.donacionsangre.UI.Main.Perfil.Contrasena

import android.content.Context
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.Toast
import androidx.lifecycle.ViewModelProvider
import com.example.donacionsangre.R
import com.example.donacionsangre.databinding.FragmentCambiarContraBinding
import com.example.donacionsangre.network.Api
import com.google.android.material.textfield.TextInputLayout
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class FragmentCambiarContra : Fragment() {

    private lateinit var viewModel: FragmentCambiarContraViewModel
    private lateinit var binding: FragmentCambiarContraBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        binding = FragmentCambiarContraBinding.inflate(inflater, container, false)



        binding.buttonCambiar.setOnClickListener {

            if (binding.txtInputConfirContra.text.toString() == binding.txtInputNuevaContra.text.toString()) {
                println("todo bien")
                viewModel.cambiarP(Password(binding.txtInputCambiarContra.text.toString(),binding.txtInputNuevaContra.text.toString()))

            }
            else {
                println("no son iguales")
            }
        }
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
        return binding.root
    }

    fun getOldPassword(): String{

        return binding.txtInputCambiarContra.text.toString()
    }

    override fun onActivityCreated(savedInstanceState: Bundle?) {
        super.onActivityCreated(savedInstanceState)
        viewModel = ViewModelProvider(this).get(FragmentCambiarContraViewModel::class.java)
    }
}