package com.example.donacionsangre.UI.Mai

import com.example.donacionsangre.UI.Main.Perfil.FragmentPerfilViewModel



import com.example.donacionsangre.UI.Main.Perfil.Editar_Info.FragmentEditarInfo
import android.os.Bundle
import android.view.*
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import com.example.donacionsangre.R
import com.example.donacionsangre.UI.Main.Perfil.Login.FragmentLogin
import com.example.donacionsangre.UI.Main.Certificado.FragmentCertificadoViewModel
import com.example.donacionsangre.UI.Main.Certificado.GenerarCertificado.GenerarCertificado
import com.example.donacionsangre.UI.Main.Perfil.Contrasena.FragmentCambiarContra
import com.example.donacionsangre.UI.Main.Solicitud.FragmentNuevaSolicitud
import com.example.donacionsangre.config.PrefRepository
import com.example.donacionsangre.databinding.FragmentPerfilBinding


class FragmentPerfil : Fragment() {
    private lateinit var viewModel: FragmentPerfilViewModel
    lateinit var binding: FragmentPerfilBinding
    var prefRepository: PrefRepository? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        prefRepository = context?.let { PrefRepository(it) }
        binding = FragmentPerfilBinding.inflate(inflater, container, false)
        setHasOptionsMenu(true)
        var cambiarContra = FragmentCambiarContra()
        var login = FragmentLogin()
        // var editarPerfil = FragmentEditarPerfil() (o como sea que le llames)
        binding.buttonCambiarContra.setOnClickListener{
            //abrir cambiar contra
            activity?.supportFragmentManager?.beginTransaction()
                ?.replace(R.id.container, cambiarContra)
                ?.addToBackStack(null)
                ?.commit();
        }

        binding.buttonCerrarSesion.setOnClickListener{
            //abrir login
            activity?.supportFragmentManager?.beginTransaction()
                ?.replace(R.id.container, login)
                ?.addToBackStack(null)
                ?.commit();
                prefRepository?.setToken("")
                prefRepository?.setID("")
        }

        binding.buttonEditar.setOnClickListener { view ->
            activity?.supportFragmentManager?.beginTransaction()
                ?.replace(R.id.container, FragmentEditarInfo())?.commit()

        }
        /*
        descomentar este cuando agregues tu parte Sebas
        binding.btnEditar4.setOnClickListener{
            //abrir login
            activity?.supportFragmentManager?.beginTransaction()
                ?.replace(R.id.container, editarPerfil)
                ?.addToBackStack(null)
                ?.commit();
        }*/

        return binding.root
    }



    override fun onActivityCreated(savedInstanceState: Bundle?) {
        super.onActivityCreated(savedInstanceState)
        viewModel = ViewModelProvider(this).get(FragmentPerfilViewModel::class.java)
        if (!(prefRepository?.getToken()?.equals("") == true || prefRepository?.getToken()?.equals("null") == true)){
            viewModel.getInfo(prefRepository?.getToken().toString())
        }
        viewModel.info.observe(viewLifecycleOwner, Observer {

            binding.textNombre.text =
                "${viewModel.info.value?.nombre} ${viewModel.info.value?.apellido}"
            binding.textNacimiento.text = viewModel.info.value?.fecha_nacimiento
            binding.textEmail.text = viewModel.info.value?.correo
            binding.textCedula.text = viewModel.info.value?.nro_cedula
            val IDcreador: Int? = viewModel.info.value?.id
            if (viewModel.info.value?.ult_vez_donado !="null"){
                binding.textUltDonacion.text = viewModel.info.value?.ult_vez_donado
            }
            else{

            }

            if (viewModel.info.value?.sexo =="M" || viewModel.info.value?.sexo =="H"){
                binding.textSexo.text = "Masculino"
            }

            else if (viewModel.info.value?.sexo =="F"){
                binding.textSexo.text = "Femenino"
            }

            if(viewModel.info.value?.id != null) {
                prefRepository?.setID(viewModel.info.value?.id.toString())

            }

        })

    }

    override fun onCreateOptionsMenu(menu: Menu, inflater: MenuInflater) {
        inflater.inflate(R.menu.menuperfil, menu)
    }
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        var fr = getFragmentManager()?.beginTransaction()
        fr?.replace(R.id.container, FragmentEditarInfo())
        fr?.addToBackStack(null)
        fr?.commit()
        return true
    }
}