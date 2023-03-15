package com.example.donacionsangre.UI.Main.Registro

import androidx.lifecycle.ViewModelProvider
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import com.example.donacionsangre.R
import com.example.donacionsangre.UI.Main.Registro.model.Registro
import com.example.donacionsangre.databinding.FragmentRegistroBinding
import java.util.regex.Pattern

class FragmentRegistro : Fragment() {

    companion object {
        fun newInstance() = FragmentRegistro()
    }

    private lateinit var viewModel: FragmentRegistroViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        var binding = FragmentRegistroBinding.inflate(inflater, container, false)


        var msg: String
        binding.registrarseBtn.setOnClickListener{

            if(validateEmail(binding.email2.text.toString())){
                //var login: Login(binding.email.editText?.text.toString(), binding.contraseA.editText?.text.toString())
                msg = "El email ingresado es: ${binding.email2?.text} y la password es: ${binding.contraseA.editText?.text}"
                Toast.makeText(activity, msg, Toast.LENGTH_SHORT).show()
                println(msg)
            }else{
                msg = "El email ingresado no es correcto"
                Toast.makeText(activity, msg, Toast.LENGTH_SHORT).show()
                println(msg)
            }
            //viewModel.enviarDatosLogin(binding.email.editText?.text.toString(), binding.contraseA.editText?.text.toString())
            //var obj = Login(binding.email.editText?.text.toString(), binding.contraseA.editText?.text.toString())
            //viewModel.enviarDatosLogin(binding.email.editText?.text.toString(), binding.contraseA.editText?.text.toString())
            var registro = Registro(
                binding.nombres.text.toString(),
                binding.apellidos.text.toString(),
                binding.password2.text.toString(),
                binding.email2.text.toString(),
                binding.fechaDeNacimiento.text.toString(),
                binding.sexo.text.toString(),
                binding.cedula.text.toString()
            )
            viewModel.enviarRegistro(registro)
        }

        /*
"name": "Alan",
    "surname": "Benitez",
    "password": "123",
    "email": "alan@gmail.comm",
    "fecha_nacimiento": "1998-12-09",
    "sexo": "M",
    "nro_cedula": "5166543"


 */

        return binding.root
    }

    fun validateEmail(text: String): Boolean{
        val p = Pattern.compile("[\\d\\w]+@[\\w]+\\.((com)|(com\\.[a-z]{2,}))")
        val m = p.matcher(text)
        return m.matches()
    }

    override fun onActivityCreated(savedInstanceState: Bundle?) {
        super.onActivityCreated(savedInstanceState)
        viewModel = ViewModelProvider(this).get(FragmentRegistroViewModel::class.java)
    }

}