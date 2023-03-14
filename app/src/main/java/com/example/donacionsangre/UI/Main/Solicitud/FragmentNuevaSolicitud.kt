package com.example.donacionsangre.UI.Main.Solicitud

import android.content.Context
import androidx.lifecycle.ViewModelProvider
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Spinner
import com.example.donacionsangre.R
import com.example.donacionsangre.databinding.FragmentNuevaSolicitudBinding

class FragmentNuevaSolicitud : Fragment() {
    lateinit var binding: FragmentNuevaSolicitudBinding
    lateinit var context2: Context

    companion object {
        fun newInstance() = FragmentNuevaSolicitud()
    }

    private lateinit var viewModel: FragmentNuevaSolicitudViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentNuevaSolicitudBinding.inflate(inflater, container, false)
        val listaSangre = arrayOf("A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-")

        var adaptador: ArrayAdapter<String> =
            ArrayAdapter(context2, android.R.layout.simple_spinner_item, listaSangre)
        binding.editSangre?.adapter = adaptador
        return binding.root

       // binding = ItemSolicitudBinding.inflate(inflater, container, false)
        //val listaEstablecimiento = arrayOf("El Cantaro", "FCA-Campus UNP", "Surubi-i,Mariano", "SODEP", "ROSHKA")

//        var adaptador2: ArrayAdapter<String> =
  //          ArrayAdapter(context2, android.R.layout.simple_spinner_item, listaEstablecimiento)
    //    binding.editEstablecimiento?.adapter = adaptador
      //  return binding.root
    } //  var listaSangre : Spinner? = null

    override fun onActivityCreated(savedInstanceState: Bundle?) {
        super.onActivityCreated(savedInstanceState)
        viewModel = ViewModelProvider(this).get(FragmentNuevaSolicitudViewModel::class.java)
        // TODO: Use the ViewModel
    }
    // var listaEstablecimiento : Spinner? = null
    // var contenidoListaEstablecimiento = arrayOf("El Cantaro", "FCA-Campus UNP", "Surubi-i,Mariano", "SODEP", "ROSHKA")
    override fun onAttach(context: Context) {
        super.onAttach(context)
        this.context2 = context
    }
}

