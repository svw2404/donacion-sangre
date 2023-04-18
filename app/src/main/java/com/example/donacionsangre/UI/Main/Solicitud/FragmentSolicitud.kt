package com.example.donacionsangre.UI.Main.Solicitud

import android.os.Bundle
import android.text.Layout
import android.view.*
import android.widget.ImageView
import androidx.fragment.app.Fragment
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout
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
    lateinit var imgNoCheck: ImageView


    var prefRepository: PrefRepository? = null
    private var contador = 1
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        setHasOptionsMenu(true)
        prefRepository = context?.let { PrefRepository(it) }
        binding = FragmentSolicitudBinding.inflate(inflater,container,false)
        imgNoCheck = binding.imgNoCheck
        (activity as AppCompatActivity).supportActionBar?.setCustomView(R.layout.nombreactionbarsolicitudes)
        var botonBasureroGris = binding.rvSolicitudes.findViewById<View>(R.id.img_basurero_gris)
        var botonBasureroRosado = binding.rvSolicitudes.findViewById<View>(R.id.img_basurero_rosado)
        binding.imgNoCheck.setOnClickListener() {
            if (!(prefRepository?.getToken().toString().isEmpty())) {
                if (contador % 2 != 0) {
                    contador++
                    binding.imgNoCheck.visibility = View.GONE
                    binding.imgCheck.visibility = View.VISIBLE
                    viewModel.getFiltrar(prefRepository?.getToken().toString())
                }
            } else {
            Toast.makeText(
                context,
                "No has iniciado sesion",
                Toast.LENGTH_SHORT
            ).show()
            }
        }
        binding.imgCheck.setOnClickListener() {
            if (contador % 2 == 0) {
                contador++
                binding.imgNoCheck.visibility = View.VISIBLE
                binding.imgCheck.visibility = View.GONE
                viewModel.getSolicitudes()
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
            recyclerView.adapter = AdapterSolicitudes(this, myDataset, viewModel)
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
        fr?.addToBackStack(null)
        fr?.commit()
        (activity as AppCompatActivity).supportActionBar?.setCustomView(R.layout.nombreactionbarnuevasoli)
        return true
    }

}