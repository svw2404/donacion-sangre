package com.example.donacionsangre.UI.Main.Perfil.Contrasena

import android.content.Context
import android.os.Bundle
import android.os.Message
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.Toast
import androidx.lifecycle.ViewModelProvider
import com.example.donacionsangre.R
import com.example.donacionsangre.config.PrefRepository
import com.example.donacionsangre.databinding.FragmentCambiarContraBinding
import com.example.donacionsangre.network.Api
import com.google.android.material.textfield.TextInputLayout
import com.google.gson.annotations.SerializedName
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class FragmentCambiarContra : Fragment() {
    var prefRepository: PrefRepository? = null
    private lateinit var viewModel: FragmentCambiarContraViewModel
    private lateinit var binding: FragmentCambiarContraBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        prefRepository = context?.let { PrefRepository(it) }
        binding = FragmentCambiarContraBinding.inflate(inflater, container, false)



        binding.buttonCambiar.setOnClickListener {

            if (binding.txtInputCambiarContra.text.toString() != binding.txtInputNuevaContra.text.toString()){

                if (binding.txtInputConfirContra.text.toString() == binding.txtInputNuevaContra.text.toString()) {
                    //Toast.makeText(context, "Guardado correctamente", Toast.LENGTH_LONG).show()
                    viewModel.cambiarP(Password(binding.txtInputCambiarContra.text.toString(),binding.txtInputNuevaContra.text.toString()),prefRepository?.getToken().toString())

                }
                else {
                    println("no son iguales")
                    Toast.makeText(context, "Datos incorrectos", Toast.LENGTH_LONG).show()

                }
            }
            else{
                Toast.makeText(context, "Nueva contraseña igual a la actual", Toast.LENGTH_LONG).show()
            }
        }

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