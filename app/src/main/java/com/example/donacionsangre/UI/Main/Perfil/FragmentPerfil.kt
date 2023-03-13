package com.example.donacionsangre.UI.Main.Perfil

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentTransaction
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import com.example.donacionsangre.R
import com.example.donacionsangre.UI.Main.Perfil.Editar_Info.FragmentEditarInfo
import com.example.donacionsangre.databinding.FragmentPerfilBinding


class FragmentPerfil : Fragment() {
    private lateinit var viewModel: FragmentPerfilViewModel
    lateinit var binding: FragmentPerfilBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding =  FragmentPerfilBinding.inflate(inflater, container, false)

        binding.button.setOnClickListener { view ->
            activity?.supportFragmentManager?.beginTransaction()
                ?.replace(R.id.container, FragmentEditarInfo())?.commit()
        }

        return binding.root
    }
    override fun onActivityCreated(savedInstanceState: Bundle?) {
        super.onActivityCreated(savedInstanceState)
        viewModel = ViewModelProvider(this).get(FragmentPerfilViewModel::class.java)
        viewModel.info.observe(viewLifecycleOwner, Observer {  it ->
            val x = viewModel.info.value


        })
        viewModel.getInfo()

    }
}