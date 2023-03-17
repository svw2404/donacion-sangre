package com.example.donacionsangre.UI.Main.Solicitud

import android.content.Intent
import android.os.Bundle
import android.view.*
import androidx.fragment.app.Fragment
import android.widget.ImageButton
import androidx.core.view.isVisible
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.RecyclerView
import com.example.donacionsangre.R
import com.example.donacionsangre.adapter.AdapterSolicitudes
import com.example.donacionsangre.config.PrefRepository
import com.example.donacionsangre.databinding.FragmentSolicitudBinding


class FragmentSolicitud : Fragment() {
    private lateinit var viewModel: FragmentSolicitudViewModel
    private lateinit var binding : FragmentSolicitudBinding

    var prefRepository: PrefRepository? = null
    private var contador = 1
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        prefRepository = context?.let { PrefRepository(it) }
        binding = FragmentSolicitudBinding.inflate(inflater,container,false)
//        var botonBasureroGris = binding.rvSolicitudes.findViewById<View>(R.id.img_basurero_gris)
//        var botonBasureroRosado = binding.rvSolicitudes.findViewById<View>(R.id.img_basurero_rosado)
        setHasOptionsMenu(true)
        binding.imgNoCheck.setOnClickListener() {
            if (contador % 2 != 0) {
                contador++
                binding.imgNoCheck.visibility = View.GONE
                binding.imgCheck.visibility = View.VISIBLE
                viewModel.getFiltrar(prefRepository?.getToken().toString())
//                botonBasureroGris.visibility=View.GONE
//                botonBasureroRosado.visibility=View.VISIBLE
            }
        }
        binding.imgCheck.setOnClickListener() {
            if (contador % 2 == 0) {
                contador++
                binding.imgNoCheck.visibility = View.VISIBLE
                binding.imgCheck.visibility = View.GONE
                viewModel.getSolicitudes()
//                botonBasureroRosado.visibility=View.GONE
//                botonBasureroGris.visibility=View.VISIBLE
            }
        }

        return binding.root
    }

    override fun onActivityCreated(savedInstanceState: Bundle?) {
        super.onActivityCreated(savedInstanceState)
        viewModel = ViewModelProvider(this).get(FragmentSolicitudViewModel::class.java)
        viewModel.solicitudes.observe(viewLifecycleOwner, Observer { it ->
            val recyclerView =binding.rvSolicitudes.findViewById<RecyclerView>(R.id.rvSolicitudes)
            val myDataset = viewModel.solicitudes.value
            recyclerView.adapter = AdapterSolicitudes(this, myDataset)
            recyclerView.setHasFixedSize(true)
        })
        viewModel.getSolicitudes()
    }
    override fun onCreateOptionsMenu(menu: Menu, inflater: MenuInflater) {
        inflater.inflate(R.menu.menu_mas, menu)
    }
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        var fr = getFragmentManager()?.beginTransaction()
        fr?.replace(R.id.container, FragmentNuevaSolicitud())
        fr?.commit()
        return true
    }
}