package com.example.donacionsangre.UI.Main.Certificado

import android.os.Bundle
import android.view.*
import android.widget.ImageButton
import androidx.fragment.app.Fragment
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.RecyclerView
import com.example.donacionsangre.R
import com.example.donacionsangre.UI.Main.Certificado.GenerarCertificado.GenerarCertificado
import com.example.donacionsangre.UI.Main.Perfil.Editar_Info.FragmentEditarInfo
import com.example.donacionsangre.UI.Main.Perfil.Editar_Info.FragmentEditarInfoViewModel
import com.example.donacionsangre.UI.Main.Perfil.Editar_Info.model.Editar
import com.example.donacionsangre.adapter.AdapterDatoscerti
import com.example.donacionsangre.databinding.FragmentCertificadoBinding


class FragmentCertificado : Fragment(){
    private lateinit var viewModel: FragmentCertificadoViewModel
//    private lateinit var viewModel2: FragmentEditarInfoViewModel
//    private lateinit var editarinfo:  Editar
    //var getUser = FragmentEditarInfo()
    private lateinit var flechita: ImageButton
    private lateinit var binding: FragmentCertificadoBinding
    var cont=2
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //editarinfo =  Editar("", "", "", "","")

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentCertificadoBinding.inflate(inflater,container,false)
        setHasOptionsMenu(true)
        flechita=binding.flechita.findViewById(R.id.flechita)
        flechita.setOnClickListener{
            if(cont%2==0){
                flechita.setImageResource(R.drawable.arrow2)
            } else{
                flechita.setImageResource(R.drawable.arrow)
            }
            cont++
        }
        return binding.root
    }

    override fun onActivityCreated(savedInstanceState: Bundle?) {
        super.onActivityCreated(savedInstanceState)
        viewModel = ViewModelProvider(this).get(FragmentCertificadoViewModel::class.java)
        //viewModel2 = ViewModelProvider(this).get(FragmentEditarInfoViewModel::class.java)

        viewModel.certificados.observe(viewLifecycleOwner, Observer { it ->
            val recyclerView =binding.recyclerviewCertificados.findViewById<RecyclerView>(R.id.recyclerviewCertificados)
            val myDataset2 = viewModel.certificados.value
            //println(getUser.getUser())
            //viewModel2.putInfos(getUser.getUser())
//            recibirUser(editarinfo)
//            println(recibirUser(editarinfo))
            recyclerView.adapter = AdapterDatoscerti(this, myDataset2)
            recyclerView.setHasFixedSize(true)
        })
        viewModel.getCertificados()
    }

//    fun recibirUser(editar: Editar): Editar {
//        this.editarinfo = editar
//        println("adentro del editar: $editarinfo")
//        return editarinfo
//    }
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