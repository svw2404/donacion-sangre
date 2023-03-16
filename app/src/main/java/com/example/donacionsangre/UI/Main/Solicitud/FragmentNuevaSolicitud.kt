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
import androidx.lifecycle.Observer
import androidx.recyclerview.widget.RecyclerView
import com.example.donacionsangre.R
import com.example.donacionsangre.UI.Main.Mapa.model.Locales
import com.example.donacionsangre.UI.Main.Mapa.model.LocalesResponse
import com.example.donacionsangre.UI.Main.Perfil.Editar_Info.FragmentEditarInfo
import com.example.donacionsangre.UI.Main.Solicitud.model.Solicitud
import com.example.donacionsangre.adapter.AdapterLocales
import com.example.donacionsangre.databinding.FragmentNuevaSolicitudBinding
import java.util.HashMap

class FragmentNuevaSolicitud : Fragment() {
    lateinit var binding: FragmentNuevaSolicitudBinding
    lateinit var context3: Context
    val listaLocales = arrayListOf("")
    val hashLocales: HashMap<Int, String> = hashMapOf()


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
        binding.ingresar.setOnClickListener { view ->
            activity?.supportFragmentManager?.beginTransaction()
                ?.replace(R.id.container, FragmentSolicitud())?.commit()
            binding.ingresar.setOnClickListener{
                //abrir Solicitud
                activity?.supportFragmentManager?.beginTransaction()
                    ?.replace(R.id.container, FragmentSolicitud)
                    ?.addToBackStack(null)
                    ?.commit();
            }

        }
    }


    override fun onAttach(context: Context) {
        super.onAttach(context)
        this.context3 = context

    }
}


