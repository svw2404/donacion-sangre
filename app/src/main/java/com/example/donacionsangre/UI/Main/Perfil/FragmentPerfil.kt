package com.example.donacionsangre.UI.Main.Perfil

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentTransaction
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import com.example.donacionsangre.R
import com.example.donacionsangre.UI.Main.Perfil.Editar_Info.FragmentEditarInfo
import com.example.donacionsangre.UI.Main.Perfil.Editar_Info.model.Editar
import com.example.donacionsangre.UI.Main.Perfil.model.Info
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

      //  binding.button.setOnClickListener { view ->
        //    activity?.supportFragmentManager?.beginTransaction()
          //      ?.replace(R.id.container, FragmentEditarInfo())?.commit()
           // binding.button2.setOnClickListener{
                //abrir cambiar contra
             //   activity?.supportFragmentManager?.beginTransaction()
               //     ?.replace(R.id.container, cambiarContra)
                 //   ?.addToBackStack(null)
                   // ?.commit();
            //}

        //}



        return binding.root
    }
    override fun onActivityCreated(savedInstanceState: Bundle?) {
        super.onActivityCreated(savedInstanceState)
        viewModel = ViewModelProvider(this).get(FragmentPerfilViewModel::class.java)
        viewModel.getInfo()
        viewModel.info.observe(viewLifecycleOwner, Observer {

            binding.textView2.text =
                "${viewModel.info.value?.nombre} ${viewModel.info.value?.apellido}"
            binding.textView9.text = viewModel.info.value?.fecha_nacimiento
            binding.textView10.text = viewModel.info.value?.correo
            binding.textView13.text = viewModel.info.value?.nro_cedula
            if (viewModel.info.value?.ult_vez_donado !="null"){
                binding.textView11.text = viewModel.info.value?.ult_vez_donado
            }
            else{

            }

            if (viewModel.info.value?.sexo =="M"){
                binding.textView12.text = "Masculino"
            }
            else if (viewModel.info.value?.sexo =="F"){
                binding.textView12.text = "Femenino"
            }



        })

    }
}
