package com.example.donacionsangre.UI.Main.Perfil.Login.olvidaste_contra

import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import com.example.donacionsangre.R
import com.example.donacionsangre.UI.Main.Perfil.Login.FragmentLogin
import com.example.donacionsangre.UI.Main.Perfil.Contrasena.FragmentCambiarContra
import com.example.donacionsangre.UI.Main.Perfil.Contrasena.FragmentCambiarContraViewModel
import com.example.donacionsangre.UI.Main.Perfil.Contrasena.Password
import com.example.donacionsangre.UI.Main.Perfil.Editar_Info.FragmentEditarInfo
import com.example.donacionsangre.UI.Main.Perfil.Editar_Info.model.Editar
import com.example.donacionsangre.UI.Main.Perfil.FragmentPerfilViewModel
import com.example.donacionsangre.databinding.FragmentCambiarContraBinding
import com.example.donacionsangre.databinding.FragmentPerfilBinding
import com.example.donacionsangre.databinding.FragmentRecuperarContrasenaBinding

class FragmentRecuperarContra: Fragment() {
    private lateinit var viewModel: FragmentRecuperarContraViewModel
    lateinit var binding: FragmentRecuperarContrasenaBinding
    lateinit var mensaje: String
    lateinit var destinatario: String
    private lateinit var oldPass: FragmentCambiarContra
    private lateinit var context: Context

    val regex_email = Regex("(.*)@([A-z]*)[.]([A-z]{1,4}|([A-z]{1,4}).([A-z]{1,4}))")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentRecuperarContrasenaBinding.inflate(inflater, container, false)


        binding.buttonEnviarContra.setOnClickListener{ view ->


            if (regex_email.matches(binding.correo.text.toString()) == false) {
                binding.correo.error="Email no valido"
                Toast.makeText(
                    context,
                    "Todo mal",
                    Toast.LENGTH_SHORT
                ).show()

            } else {

                Toast.makeText(
                    context,
                    "Todo bien",
                    Toast.LENGTH_SHORT
                ).show()
                binding.correo.error=null
                val email = EmailResponse(binding.correo.text.toString())
                viewModel.resetPass(email)
            }


        }





        return binding.root
    }



    override fun onActivityCreated(savedInstanceState: Bundle?) {
        super.onActivityCreated(savedInstanceState)
        viewModel = ViewModelProvider(this).get(FragmentRecuperarContraViewModel::class.java)

    }
    override fun onAttach(context: Context) {
        super.onAttach(context)
        this.context = context
    }




}
