import com.example.donacionsangre.UI.Main.Perfil.Editar_Info.FragmentEditarInfo
import com.example.donacionsangre.UI.Main.Perfil.FragmentPerfilViewModel

spackage com.example.donacionsangre.UI.Main.Perfil

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentTransaction
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import com.example.donacionsangre.R
import com.example.donacionsangre.UI.Main.Certificado.FragmentCertificadoViewModel
import com.example.donacionsangre.UI.Main.Login.FragmentLogin
import com.example.donacionsangre.UI.Main.Perfil.Contrasena.FragmentCambiarContra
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
        binding = FragmentPerfilBinding.inflate(inflater, container, false)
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
        viewModel.getInfo()
        viewModel.info.observe(viewLifecycleOwner, Observer {

            binding.textNombre.text =
                "${viewModel.info.value?.nombre} ${viewModel.info.value?.apellido}"
            binding.textNacimiento.text = viewModel.info.value?.fecha_nacimiento
            binding.textEmail.text = viewModel.info.value?.correo
            binding.textCedula.text = viewModel.info.value?.nro_cedula
            if (viewModel.info.value?.ult_vez_donado !="null"){
                binding.textUltDonacion.text = viewModel.info.value?.ult_vez_donado
            }
            else{

            }

            if (viewModel.info.value?.sexo =="M"){
                binding.textSexo.text = "Masculino"
            }
            else if (viewModel.info.value?.sexo =="F"){
                binding.textSexo.text = "Femenino"
            }



        })

    }
}