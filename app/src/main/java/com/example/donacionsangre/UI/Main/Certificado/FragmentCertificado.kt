package com.example.donacionsangre.UI.Main.Certificado

import android.os.Bundle
import android.view.*
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.RecyclerView
import com.example.donacionsangre.R
import com.example.donacionsangre.UI.Main.Certificado.GenerarCertificado.GenerarCertificado
import com.example.donacionsangre.adapter.AdapterDatoscerti
import com.example.donacionsangre.data.DataCertificado
import com.example.donacionsangre.databinding.FragmentCertificadoBinding


class FragmentCertificado : Fragment() {
    private lateinit var viewModel: FragmentCertificadoViewModel
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val binding = FragmentCertificadoBinding.inflate(inflater,container,false)
        val recyclerView =binding.recyclerviewCertificados.findViewById<RecyclerView>(R.id.recyclerviewCertificados)
        val myDataset2 = DataCertificado().loadItemsCertificado()
        recyclerView.adapter = AdapterDatoscerti(this, myDataset2)
        recyclerView.setHasFixedSize(true)
        setHasOptionsMenu(true)
        return binding.root
    }

    override fun onActivityCreated(savedInstanceState: Bundle?) {
        super.onActivityCreated(savedInstanceState)
        viewModel = ViewModelProvider(this).get(FragmentCertificadoViewModel::class.java)
    }
    override fun onCreateOptionsMenu(menu: Menu, inflater: MenuInflater) {
        inflater.inflate(R.menu.menu_aggcertificado, menu)
    }
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        var fr = getFragmentManager()?.beginTransaction()
        fr?.replace(R.id.container, GenerarCertificado())
        fr?.commit()
        return true
    }
}