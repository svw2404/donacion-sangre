package com.example.donacionsangre.UI.Main.Certificado.GenerarCertificado

import androidx.lifecycle.ViewModelProvider
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.donacionsangre.R
import com.example.donacionsangre.databinding.FragmentGenerarCertificadoBinding
import java.util.zip.Inflater

class GenerarCertificado : Fragment() {

    companion object {
        fun newInstance() = GenerarCertificado()
    }

    private lateinit var viewModel: GenerarCertificadoViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val binding= FragmentGenerarCertificadoBinding.inflate(inflater, container, false)

        return binding.root
    }

    override fun onActivityCreated(savedInstanceState: Bundle?) {
        super.onActivityCreated(savedInstanceState)
        viewModel = ViewModelProvider(this).get(GenerarCertificadoViewModel::class.java)
    }

}