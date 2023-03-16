package com.example.donacionsangre.UI.Main.Certificado.GenerarCertificado

import android.app.DatePickerDialog
import android.content.Context
import android.os.Build
import android.os.Bundle
import android.view.*
import android.widget.DatePicker
import android.widget.EditText
import androidx.annotation.RequiresApi
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.example.donacionsangre.R
import com.example.donacionsangre.databinding.FragmentGenerarCertificadoBinding
import java.util.Calendar as Calendar1

class GenerarCertificado : Fragment() {

    companion object {
        fun newInstance() = GenerarCertificado()
    }
    private lateinit var viewModel: GenerarCertificadoViewModel
    private lateinit var txtfecha: EditText
    private lateinit var dpfecha: DatePicker
    private lateinit var context4:Context
    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val binding= FragmentGenerarCertificadoBinding.inflate(inflater, container, false)
        txtfecha=binding.editTextDate.findViewById(R.id.editTextDate)
        dpfecha=binding.dpfecha.findViewById(R.id.dpfecha)
        txtfecha.setOnClickListener {
            val myCalendar = Calendar1.getInstance()
            val year = myCalendar.get(Calendar1.YEAR)
            val month = myCalendar.get(Calendar1.MONTH)
            val day = myCalendar.get(Calendar1.DAY_OF_MONTH)
            DatePickerDialog(
                context4,R.style.DatePickerTheme,
                DatePickerDialog.OnDateSetListener { view, year, month, day ->
                    txtfecha.setText("$day/${month + 1}/$year")
                },
                year,
                month,
                day
            ).show()
        }
        return binding.root
    }

    override fun onActivityCreated(savedInstanceState: Bundle?) {
        super.onActivityCreated(savedInstanceState)
        viewModel = ViewModelProvider(this).get(GenerarCertificadoViewModel::class.java)
    }

    override fun onAttach(context: Context) {
        super.onAttach(context)
        this.context4= context
    }
}