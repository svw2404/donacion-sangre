package com.example.donacionsangre.UI.Main.Solicitud

import android.app.DatePickerDialog
import android.content.Context
import androidx.lifecycle.ViewModelProvider
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.ActionBar
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer
import androidx.recyclerview.widget.RecyclerView
import com.example.donacionsangre.R
import com.example.donacionsangre.UI.Main.Mapa.model.Locales
import com.example.donacionsangre.UI.Main.Mapa.model.LocalesResponse
import com.example.donacionsangre.UI.Main.Perfil.Editar_Info.FragmentEditarInfo
import com.example.donacionsangre.UI.Main.Perfil.Editar_Info.model.Editar
import com.example.donacionsangre.UI.Main.Solicitud.model.NuevaSolicitud
import com.example.donacionsangre.UI.Main.Solicitud.model.Solicitud
import com.example.donacionsangre.adapter.AdapterLocales
import com.example.donacionsangre.config.PrefRepository
import com.example.donacionsangre.databinding.FragmentNuevaSolicitudBinding
import com.google.gson.annotations.SerializedName
import java.util.*

class FragmentNuevaSolicitud : Fragment() {
    var prefRepository: PrefRepository? = null
    lateinit var binding: FragmentNuevaSolicitudBinding
    lateinit var context3: Context
    val listaLocales = arrayListOf("")
    val hashLocales: HashMap<Int, String> = hashMapOf()
    var editNombre = Regex("([A-z]{1,25})|([A-z]{1,25})([ ](A-z]{1,25}){1,6})")
    var editCedula = Regex("(([1-9])[0-9]*)")
     var editVolumen = Regex("(([1-9])[0-9]*)")
//    lateinit var editFechaLimite: EditText
    var editTelefono = Regex("09([6-9])([0-9]{7})")
//    lateinit var editDescripcion: EditText
    lateinit var date: TextView
    var days = 0
    val hashSangre: HashMap<Int, String> = hashMapOf(0 to "",1 to "A+", 2 to "A-", 3 to "B+", 4 to "B-", 5 to "AB+", 6 to "AB-", 7 to "O+", 8 to "O-")
    val listaSangre = arrayListOf("")



    companion object {
        fun newInstance() = FragmentNuevaSolicitud()
    }

    private lateinit var viewModel: FragmentNuevaSolicitudViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        prefRepository = context?.let { PrefRepository(it) }
        binding = FragmentNuevaSolicitudBinding.inflate(inflater, container, false)
        (activity as AppCompatActivity).supportActionBar?.displayOptions = ActionBar.DISPLAY_SHOW_CUSTOM
        (activity as AppCompatActivity).supportActionBar?.title = "Nueva Solicitud"
        (activity as AppCompatActivity).supportActionBar?.setDisplayHomeAsUpEnabled(true)
        for ((i,v) in hashSangre){
            listaSangre.add(v.toString())
        }

        var nuevaSolicitud = FragmentSolicitud()
        date = binding.editFechaLimite


//
        binding.ingresar.setOnClickListener {
            if(!(binding.editNombre.text.toString().matches(editNombre) ||
                binding.editCedula.text.toString().matches(editCedula) ||
                binding.editEstablecimiento.getSelectedItem().toString().isEmpty() ||
                binding.editSangre.getSelectedItem().toString().isEmpty() ||
                binding.editVolumen.text.toString().matches(editVolumen) ||
                binding.editFechaLimite.text.toString().isEmpty() ||
                binding.editTelefono.text.toString().matches(editTelefono)
            )){ Toast.makeText(context, "Error. Revisa tu info", Toast.LENGTH_LONG).show()
                if (!(binding.editNombre.text.toString().matches(editNombre))){
                    binding.editNombre.error="Obligatorio"
                }
                else if (!(binding.editCedula.text.toString().matches(editCedula))){
                    binding.editCedula.error="Obligatorio"
                }
                else if (!(binding.editEstablecimiento.selectedItem.toString().isEmpty())){
                    //binding.editEstablecimiento.text.error="Obligatorio"
                }
                else if (!(binding.editVolumen.text.toString().matches(editVolumen))){
                    binding.editVolumen.error="Obligatorio"
                }
                else if (!(binding.editFechaLimite.text.toString().isEmpty())){
                    binding.editFechaLimite.error="Obligatorio"
                }
                else if (!(binding.editTelefono.text.toString().matches(editTelefono))){

                }
            }


            else{

                val solicitudes = NuevaSolicitud(binding.editDescripcion.text.toString(), binding.editFechaLimite.text.toString(), binding.editVolumen.text.toString().toInt(),
                    binding.editNombre.text.toString(), binding.editCedula.text.toString(), binding.editTelefono.text.toString(), hashSangre.entries.find { it.value == binding.editSangre.getSelectedItem() }?.key.toString().toInt(),
                    hashLocales.entries.find { it.value == binding.editEstablecimiento.getSelectedItem() }?.key.toString())

                viewModel.postSolicitud(solicitudes, prefRepository?.getToken().toString())









                activity?.supportFragmentManager?.beginTransaction()
                    ?.replace(R.id.container,FragmentSolicitud())
                    ?.addToBackStack(null)
                    ?.commit();

            }

        }


        //val listaEstablecimientos = arrayListOf<Spinner>(AdapterLocales.)

        var adaptador: ArrayAdapter<String> =
            ArrayAdapter(context3, android.R.layout.simple_spinner_item, listaSangre)

        binding.editSangre?.adapter = adaptador
        return binding.root
    }

    override fun onActivityCreated(savedInstanceState: Bundle?) {
        super.onActivityCreated(savedInstanceState)
        viewModel = ViewModelProvider(this).get(FragmentNuevaSolicitudViewModel::class.java)
        viewModel.getLocales()
        viewModel.locales.observe(viewLifecycleOwner, Observer { it ->
            // cargamos locales en array
            viewModel.locales.value?.forEachIndexed {index, element ->
                hashLocales.put(index,element.local_donacion)
                listaLocales.add(hashLocales.get(index).toString())
            }
            var adaptadorLocales: ArrayAdapter<String> =
                ArrayAdapter(context3, android.R.layout.simple_spinner_item, listaLocales)
            binding.editEstablecimiento?.adapter = adaptadorLocales

        })
//            binding.ingresar.setOnClickListener{
//
//                activity?.supportFragmentManager?.beginTransaction()
//                    ?.replace(R.id.container,FragmentSolicitud())
//                    ?.addToBackStack(null)
//                    ?.commit();
//
//            }
        date.setOnClickListener {
            val myCalendar = Calendar.getInstance()
            val year = myCalendar.get(Calendar.YEAR)
            val month = myCalendar.get(Calendar.MONTH)
            val day = myCalendar.get(Calendar.DAY_OF_MONTH)
            DatePickerDialog(
                context3,
                DatePickerDialog.OnDateSetListener { view, year, month, day ->
                    date.setText("$day/${month + 1}/$year")
                    days=1
                },
                year,
                month,
                day
            ).show()

        }


    }



    override fun onAttach(context: Context) {
        super.onAttach(context)
        this.context3 = context

    }
}


