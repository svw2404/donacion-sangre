package com.example.donacionsangre.UI.Main.Certificado.GenerarCertificado

import android.app.DatePickerDialog
import android.content.Context
import android.os.Build
import android.os.Bundle
import android.view.*
import android.widget.*
import androidx.annotation.RequiresApi
import androidx.appcompat.app.ActionBar
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.get
import androidx.fragment.app.Fragment
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import com.example.donacionsangre.R
import com.example.donacionsangre.UI.Main.Certificado.GenerarCertificado.Model.GenerarCertiResponse
import com.example.donacionsangre.databinding.FragmentGenerarCertificadoBinding
import java.util.Calendar as Calendar1

class GenerarCertificado : Fragment() {

    companion object {
        fun newInstance() = GenerarCertificado()
    }
    private lateinit var viewModel: GenerarCertificadoViewModel
    lateinit var binding: FragmentGenerarCertificadoBinding
    private lateinit var txtfecha: EditText
    private lateinit var dpfecha: DatePicker
    private lateinit var context4:Context
    private lateinit var camposlocales: Spinner
    private lateinit var botongenerar: Button
    val listaLocales= arrayListOf("")
    val hashLocales: HashMap<Int, String> = hashMapOf()
    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding= FragmentGenerarCertificadoBinding.inflate(inflater, container, false)
        (activity as AppCompatActivity).supportActionBar?.displayOptions = ActionBar.DISPLAY_SHOW_CUSTOM
        (activity as AppCompatActivity).supportActionBar?.title = "Generar Certificado"
//        (activity as AppCompatActivity).supportActionBar?.setDisplayHomeAsUpEnabled(true)
        txtfecha=binding.editTextDate.findViewById(R.id.editTextDate)
        dpfecha=binding.dpfecha.findViewById(R.id.dpfecha)
        camposlocales=binding.spgenerarcertis.findViewById(R.id.spgenerarcertis)
        val myCalendar = Calendar1.getInstance()
        val year = myCalendar.get(Calendar1.YEAR)
        val month = myCalendar.get(Calendar1.MONTH)
        val day = myCalendar.get(Calendar1.DAY_OF_MONTH)
        txtfecha.setOnClickListener {
            txtfecha.setText("$year-${month + 1}-$day")
            DatePickerDialog(
                context4,R.style.DatePickerTheme,
                DatePickerDialog.OnDateSetListener { view, year, month, day ->
                    txtfecha.setText("$year-${(month + 1)}-$day")
                },
                year,
                month,
                day
            ).show()
        }
        //txtfecha.setText("${year.toString()}-${(month+1).toString().padStart(2,'0')}-${day.toString()}")
        botongenerar= binding.buttonEditar
        botongenerar.setOnClickListener{
            if(txtfecha.text.isEmpty()){
                binding.editTextDate.error="Obligatorio"
            } else if(camposlocales.getSelectedItem().toString().isEmpty()){
                Toast.makeText(context4, "Campos sin completar", Toast.LENGTH_SHORT).show()
            }
            else {
                binding.editTextDate.error=null
                Toast.makeText(context4, "Felicidades", Toast.LENGTH_SHORT).show()

                val objeto_datos = GenerarCertiResponse(txtfecha.text.toString(),
                hashLocales.entries.find { it.value == camposlocales?.getSelectedItem() }?.key!!)
                viewModel.setCertificadoss(objeto_datos
                )
            }
        }
        return binding.root

    }

    override fun onActivityCreated(savedInstanceState: Bundle?) {
        super.onActivityCreated(savedInstanceState)
        viewModel = ViewModelProvider(this).get(GenerarCertificadoViewModel::class.java)
        viewModel.getLocales()
        viewModel.locales.observe(viewLifecycleOwner, Observer { it ->
            // cargamos locales en array
            viewModel.locales.value?.forEachIndexed {index, element ->
                hashLocales.put(element.id, element.local_donacion)
                listaLocales.add(hashLocales.get(element.id).toString())
            }
            var adaptadorLocales: ArrayAdapter<String> =
                ArrayAdapter(context4, android.R.layout.simple_spinner_item, listaLocales)
            binding.spgenerarcertis?.adapter = adaptadorLocales

            //viewModel.setCertificados(txtfecha.text.toString(), binding.spgenerarcertis?.id!!)
        })
    }
    override fun onAttach(context: Context) {
        val onAttach = super.onAttach(context)
        this.context4= context
    }
}

/*viewModel.locales.value?.forEachIndexed {index, element ->
                hashLocales.put(index,element.local_donacion)
                listaLocales.add(hashLocales.get(index).toString())
            }*/