package com.example.donacionsangre.UI.Main.Perfil.Login

import androidx.lifecycle.ViewModelProvider
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.content.ContentProviderCompat
import androidx.lifecycle.Observer
import com.example.donacionsangre.R
<<<<<<< HEAD:app/src/main/java/com/example/donacionsangre/UI/Main/Login/FragmentLogin.kt
import com.example.donacionsangre.UI.Main.Login.model.Login
import com.example.donacionsangre.UI.Main.Registro.FragmentRegistro
=======
import com.example.donacionsangre.UI.Main.Perfil.Login.model.Login
import com.example.donacionsangre.UI.Main.Perfil.Login.olvidaste_contra.FragmentRecuperarContra
import com.example.donacionsangre.UI.Main.Perfil.Editar_Info.FragmentEditarInfo
>>>>>>> 78ce006d8654129b90727fc930754b19e7a83f69:app/src/main/java/com/example/donacionsangre/UI/Main/Perfil/Login/FragmentLogin.kt
import com.example.donacionsangre.UI.Main.Solicitud.FragmentSolicitudViewModel
import com.example.donacionsangre.config.PrefRepository
import com.example.donacionsangre.config.TOKEN
import com.example.donacionsangre.databinding.FragmentLoginBinding
import java.util.regex.Pattern

class FragmentLogin : Fragment() {
    //val prefRepository = PrefRepository(requireContext())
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

        var registro = FragmentRegistro()
        binding.registrarse.setOnClickListener{
            Toast.makeText(activity, "boton registrarse apretado", Toast.LENGTH_SHORT).show()
            activity?.supportFragmentManager?.beginTransaction()
                ?.replace(R.id.container, registro)
                ?.addToBackStack(null)
                ?.commit();
        }

        binding.olvidastePass.setOnClickListener{

            activity?.supportFragmentManager?.beginTransaction()
                ?.replace(R.id.container, FragmentRecuperarContra())?.commit()

        }
        var msg: String


        binding.iniciarSesion.setOnClickListener{

            if(validateEmail(binding.email.editText?.text.toString())){
                //var login: Login(binding.email.editText?.text.toString(), binding.contraseA.editText?.text.toString())
                msg = "El email ingresado es: ${binding.email.editText?.text} y la password es: ${binding.contraseA.editText?.text}"
                Toast.makeText(activity, msg, Toast.LENGTH_SHORT).show()
                println(msg)
            }else{
                msg = "El email ingresado no es correcto"
                Toast.makeText(activity, msg, Toast.LENGTH_SHORT).show()
                println(msg)
            }
            //viewModel.enviarDatosLogin(binding.email.editText?.text.toString(), binding.contraseA.editText?.text.toString())
            //var obj = Login(binding.email.editText?.text.toString(), binding.contraseA.editText?.text.toString())
            viewModel.enviarDatosLogin(binding.email.editText?.text.toString(), binding.contraseA.editText?.text.toString())
        }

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
            var x = viewModel.logins.value?.token
            //prefRepository.setToken(x.toString())
            //println(TOKEN)
        })
    }

}