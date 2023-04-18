package com.example.donacionsangre.UI.Main.Registro

import android.app.DatePickerDialog
import android.content.Context
import androidx.lifecycle.ViewModelProvider
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.lifecycle.Observer
import com.example.donacionsangre.R
import com.example.donacionsangre.UI.Mai.FragmentPerfil
import com.example.donacionsangre.UI.Main.Perfil.Editar_Info.model.Editar
import com.example.donacionsangre.UI.Main.Registro.model.Registro
import com.example.donacionsangre.config.PrefRepository
import com.example.donacionsangre.databinding.FragmentRegistroBinding
import java.util.*
import java.util.regex.Pattern

class FragmentRegistro : Fragment() {
    var prefRepository: PrefRepository? = null
    companion object {
        fun newInstance() = FragmentRegistro()
    }
    private lateinit var context: Context
    private lateinit var viewModel: FragmentRegistroViewModel
    private lateinit var binding: FragmentRegistroBinding
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        binding = FragmentRegistroBinding.inflate(inflater, container, false)
        prefRepository = context?.let { PrefRepository(it) }
        binding.fechaDeNacimiento.setOnClickListener {
            val myCalendar = Calendar.getInstance()
            val year = myCalendar.get(Calendar.YEAR)
            val month = myCalendar.get(Calendar.MONTH)
            val day = myCalendar.get(Calendar.DAY_OF_MONTH)
            DatePickerDialog(
                context, R.style.DatePickerTheme,
                DatePickerDialog.OnDateSetListener { view, year, month, day ->
                    binding.fechaDeNacimiento.setText("$year-${month + 1}-$day")

                },
                year,
                month,
                day
            ).show()
        }
        var msg: String
        inicializarSexo()
        binding.registrarseBtn.setOnClickListener {
            var success = false
            if (binding.nombres.text.toString().isEmpty() ||
                binding.apellidos.text.toString().isEmpty() ||
                binding.cedula.toString().isEmpty() ||
                binding.sexo.toString().isEmpty() ||
                binding.fechaDeNacimiento.text.toString().isEmpty() ||
                binding.email2.text.toString().isEmpty() ||
                binding.password2.text.toString().isEmpty() ||
                binding.confirmPassword2.text.toString().isEmpty()) {
                msg = "Favor completar campos requeridos"
                Toast.makeText(activity, msg, Toast.LENGTH_SHORT).show()
            }
            else{
                success = true
            }

            var sexo = if (binding.sexo.selectedItem.toString() == "Masculino") {
                "M"
            } else if (binding.sexo.selectedItem.toString() == "Femenino") {
                "F"
            } else {""}

            println(sexo)

            var registro = Registro(
                binding.nombres.text.toString(),
                binding.apellidos.text.toString(),
                binding.password2.text.toString(),
                binding.email2.text.toString(),
                binding.fechaDeNacimiento.text.toString(),
                sexo,
                binding.cedula.text.toString()
            )

            if (validateEmail(binding.email2.text.toString()) && validateNameAndLastName(binding.nombres.text.toString()) && validateNameAndLastName(binding.apellidos.text.toString()) && validateCedula(binding.cedula.text.toString()) && (binding.password2.text.toString() == binding.confirmPassword2.text.toString())) {
                msg = "El email ingresado es: ${binding.email2?.text} y la password es: ${binding.contraseA.editText?.text}"
                viewModel.enviarRegistro(registro)
                println(msg)
            }

            else {
                if(!validateEmail(binding.email2.text.toString())){
                    msg = "Email Invalido. Intente nuevamente"
                    Toast.makeText(activity, msg, Toast.LENGTH_SHORT).show()
                    println(msg)
                }
                if(!validateNameAndLastName(binding.nombres.text.toString())){
                    msg = "Nombre Invalido. Intente nuevamente"
                    Toast.makeText(activity, msg, Toast.LENGTH_SHORT).show()
                    println(msg)
                }
                if(!validateNameAndLastName(binding.apellidos.text.toString())){
                    msg = "Apellido Invalido. Intente nuevamente"
                    Toast.makeText(activity, msg, Toast.LENGTH_SHORT).show()
                    println(msg)
                }
                if(!validateCedula(binding.cedula.text.toString())){
                    msg = "Cedula Invalida. Intente nuevamente"
                    Toast.makeText(activity, msg, Toast.LENGTH_SHORT).show()
                    println(msg)
                }
                if(binding.password2.text.toString() != binding.confirmPassword2.text.toString()){
                    msg = "Las contrasenhas no coinciden. Intente nuevamente"
                    Toast.makeText(activity, msg, Toast.LENGTH_SHORT).show()
                    println(msg)
                }
            }
        }

        return binding.root
    }

    fun validateEmail(text: String): Boolean{
        //val p = Pattern.compile("[\\d\\w]+@[\\w]+\\.((com)|(com\\.[a-z]{2,}))")
        val p = Pattern.compile("[a-zA-Z0-9\\+\\.\\_\\%\\-\\+]{1,256}" +
                "\\@" +
                "[a-zA-Z0-9][a-zA-Z0-9\\-]{0,64}" +
                "(" +
                "\\." +
                "[a-zA-Z0-9][a-zA-Z0-9\\-]{0,25}" +
                ")+")
        val m = p.matcher(text)
        return m.matches()
    }

    fun validateNameAndLastName(text: String): Boolean{
        val p = Pattern.compile("^[a-zA-Z]+\$")
        val m = p.matcher(text)
        return m.matches()
    }

    fun validateCedula(text: String): Boolean{
        val p = Pattern.compile("^[0-9\\.]+\$")
        val m = p.matcher(text)
        return m.matches()
    }

    fun inicializarSexo(): String{
        var sexo: String = "0"//= binding.sexo.selectedItem.toString()
        val sexoArr = resources.getStringArray(R.array.sexoArr)
        if (binding.sexo != null) {
            val adapter = ArrayAdapter(context,
                android.R.layout.simple_spinner_item, sexoArr)
                binding.sexo.adapter = adapter
                binding.sexo.onItemSelectedListener = object :
                AdapterView.OnItemSelectedListener {
                override fun onItemSelected(parent: AdapterView<*>,
                                            view: View, position: Int, id: Long) {
                    Toast.makeText(context, sexoArr[position], Toast.LENGTH_SHORT).show()

                }

                override fun onNothingSelected(parent: AdapterView<*>) {
                    //Toast.makeText(this@MainActivity, "You must select something")
                }
            }
        }
        return sexo
    }

    override fun onActivityCreated(savedInstanceState: Bundle?) {
        super.onActivityCreated(savedInstanceState)
        viewModel = ViewModelProvider(this).get(FragmentRegistroViewModel::class.java)
        viewModel.registroResponse.observe(viewLifecycleOwner, Observer {
            if(it.status.equals("true")){
                viewModel.registroResponse.value?.token?.let { it1 -> prefRepository?.setToken(it1) }
                println("TOKENNNN:"+ viewModel.registroResponse.value?.token)
                activity?.supportFragmentManager?.beginTransaction()
                    ?.replace(R.id.container, FragmentPerfil())?.commitNow()
            } else {
                println("Cedula o email existente")
                Toast.makeText(activity, "Cedula o email existente", Toast.LENGTH_SHORT).show()
            }
        })
    }

    override fun onAttach(context: Context) {
        super.onAttach(context)
        this.context = context
    }

}