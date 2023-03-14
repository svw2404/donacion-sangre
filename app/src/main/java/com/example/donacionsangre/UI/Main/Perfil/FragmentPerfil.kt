package com.example.donacionsangre.UI.Main.Perfil

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.ViewModelProvider
import com.example.donacionsangre.R
import com.example.donacionsangre.UI.Main.Certificado.FragmentCertificadoViewModel
import com.example.donacionsangre.UI.Main.Login.FragmentLogin
import com.example.donacionsangre.UI.Main.Perfil.Contrasena.FragmentCambiarContra
import com.example.donacionsangre.databinding.FragmentPerfilBinding


class FragmentPerfil : Fragment() {
    private lateinit var viewModel: FragmentPerfilViewModel
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        var binding = FragmentPerfilBinding.inflate(inflater, container, false)
        var cambiarContra = FragmentCambiarContra()
        var login = FragmentLogin()
        // var editarPerfil = FragmentEditarPerfil() (o como sea que le llames)
        binding.btnCambiarContra3.setOnClickListener{
            //abrir cambiar contra
            activity?.supportFragmentManager?.beginTransaction()
                ?.replace(R.id.container, cambiarContra)
                ?.addToBackStack(null)
                ?.commit();
        }

        binding.btnCerrarSesion3.setOnClickListener{
            //abrir login
            activity?.supportFragmentManager?.beginTransaction()
                ?.replace(R.id.container, login)
                ?.addToBackStack(null)
                ?.commit();
        }

        /*
        descomentar este cuando agregues tu parte Sebas
        binding.btnEditar4.setOnClickListener{
            //abrir login
            activity?.supportFragmentManager?.beginTransaction()
                ?.replace(R.id.container, editarPerfil)
                ?.addToBackStack(null)
                ?.commit();
        }*/

        return binding.root
    }

    override fun onActivityCreated(savedInstanceState: Bundle?) {
        super.onActivityCreated(savedInstanceState)
        viewModel = ViewModelProvider(this).get(FragmentPerfilViewModel::class.java)
    }
}