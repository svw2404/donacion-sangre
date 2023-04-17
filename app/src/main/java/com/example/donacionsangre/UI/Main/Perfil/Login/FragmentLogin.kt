package com.example.donacionsangre.UI.Main.Perfil.Login

import androidx.lifecycle.ViewModelProvider
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.lifecycle.Observer
import com.example.donacionsangre.R
import com.example.donacionsangre.UI.Main.Perfil.Login.model.Login
import com.example.donacionsangre.UI.Main.Perfil.Login.olvidaste_contra.FragmentRecuperarContra
import com.example.donacionsangre.UI.Main.Perfil.Editar_Info.FragmentEditarInfo
import com.example.donacionsangre.UI.Main.Perfil.Login.FragmentLoginViewModel
import com.example.donacionsangre.UI.Main.Registro.FragmentRegistro
import com.example.donacionsangre.UI.Main.Solicitud.FragmentSolicitudViewModel
import com.example.donacionsangre.UI.Main.Perfil.FragmentPerfil
import com.example.donacionsangre.config.PrefRepository
import com.example.donacionsangre.databinding.FragmentLoginBinding
import java.util.regex.Pattern

class FragmentLogin : Fragment() {
    var prefRepository: PrefRepository? = null
    companion object {
        fun newInstance() = FragmentLogin()
    }

    private lateinit var viewModel: FragmentLoginViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        var binding = FragmentLoginBinding.inflate(inflater, container, false)
        //activity.getActionBar().setTitle("Hello world App");  // provide compatibility to all the versions

        prefRepository = context?.let { PrefRepository(it) }


        binding.registrarse.setOnClickListener{
            //Toast.makeText(activity, "boton registrarse apretado", Toast.LENGTH_SHORT).show()
            //println("Boton registrarse apretado")
            activity?.supportFragmentManager?.beginTransaction()
                ?.replace(R.id.container, FragmentRegistro())?.commit()
        }

        binding.olvidastePass.setOnClickListener{

            activity?.supportFragmentManager?.beginTransaction()
                ?.replace(R.id.container, FragmentRecuperarContra())?.commit()

        }
        var msg: String


        binding.iniciarSesion.setOnClickListener{
            viewModel.enviarDatosLogin(binding.email.editText?.text.toString(), binding.contraseA.editText?.text.toString())
            if(validateEmail(binding.email.editText?.text.toString()) && viewModel.logins.value?.status != null){
                //var login: Login(binding.email.editText?.text.toString(), binding.contraseA.editText?.text.toString())
                var msg = "El email ingresado es: ${binding.email.editText?.text} y la password es: ${binding.contraseA.editText?.text}"
                Toast.makeText(activity, msg, Toast.LENGTH_SHORT).show()
                println(msg)
            }


            /*else{
                msg = "El email ingresado no es correcto"
                Toast.makeText(activity, msg, Toast.LENGTH_SHORT).show()
                println(msg)
            }*/


            //viewModel.enviarDatosLogin(binding.email.editText?.text.toString(), binding.contraseA.editText?.text.toString())
            //var obj = Login(binding.email.editText?.text.toString(), binding.contraseA.editText?.text.toString())

        }

//        println("TOKEN:" + prefRepository?.getToken().toString())

        return binding.root
    }

    fun validateEmail(text: String): Boolean{
        val p = Pattern.compile("[\\d\\w]+@[\\w]+\\.((com)|(com\\.[a-z]{2,}))")
        val m = p.matcher(text)
        return m.matches()
    }

    override fun onActivityCreated(savedInstanceState: Bundle?) {
        super.onActivityCreated(savedInstanceState)
        viewModel = ViewModelProvider(this).get(FragmentLoginViewModel::class.java)
        //
        viewModel.logins.observe(viewLifecycleOwner, Observer {

            val token = viewModel.logins.value?.token
//            prefRepository?.getToken()
            if(token != null && token != "null") {
                prefRepository?.setToken(viewModel.logins.value?.token.toString())

                activity?.supportFragmentManager?.beginTransaction()
                    ?.replace(R.id.container, FragmentPerfil())?.commit()
            } else {
                Toast.makeText(
                    context,
                    "Correo o contraseña incorrecta",
                    Toast.LENGTH_SHORT
                ).show()

            }



        })
    }

}