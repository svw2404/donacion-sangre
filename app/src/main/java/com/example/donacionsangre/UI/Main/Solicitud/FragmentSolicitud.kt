package com.example.donacionsangre.UI.Main.Solicitud

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.RecyclerView
import com.example.donacionsangre.R
import com.example.donacionsangre.adapter.AdapterSolicitudes
import com.example.donacionsangre.databinding.FragmentSolicitudBinding


class FragmentSolicitud : Fragment() {
    private lateinit var viewModel: FragmentSolicitudViewModel
    private lateinit var binding : FragmentSolicitudBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentSolicitudBinding.inflate(inflater,container,false)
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
}