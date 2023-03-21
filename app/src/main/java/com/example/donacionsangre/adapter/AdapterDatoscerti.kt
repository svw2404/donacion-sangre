package com.example.donacionsangre.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.donacionsangre.R
import com.example.donacionsangre.UI.Main.Certificado.FragmentCertificado
import com.example.donacionsangre.UI.Main.Certificado.GenerarCertificado.Model.Certificados

class AdapterDatoscerti(
    private val context: FragmentCertificado,
    private val dataset2: ArrayList<Certificados>?,
    ): RecyclerView.Adapter<AdapterDatoscerti.ItemViewHolder>() {
        class ItemViewHolder(private val view: View) : RecyclerView.ViewHolder(view) {
            val textViewestablecimiento: TextView = view.findViewById(R.id.textestablecimiento)
            val textViewapellido: TextView = view.findViewById(R.id.textapellido)
            val textViewnombre: TextView = view.findViewById(R.id.textnombre)
            val textViewsexo: TextView = view.findViewById(R.id.textsexo)
            val textViewnroci: TextView = view.findViewById(R.id.textnroci)
            val textViewfechadon: TextView = view.findViewById(R.id.textfechadon)
        }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ItemViewHolder {
        val adapterLayout = LayoutInflater.from(parent.context)
            .inflate(R.layout.items_certificado, parent, false)
        return ItemViewHolder(adapterLayout)
    }
    override fun getItemCount(): Int {
        return dataset2?.size?:0
    }
    val hasmaplocales: HashMap <Int, String> = hashMapOf(1 to "El Cantaro",
    2 to "FCA - CAMPUS UNP", 3 to "EL CANTARO",
    4 to "Surubi-i, Mariano", 5 to "SODEP",
    6 to "ROSHKA")
    override fun onBindViewHolder(holder: ItemViewHolder, position: Int) {

        val item = dataset2?.get(position)
        if (item!=null){
                hasmaplocales.get(item.local_donacion)?.let { holder.textViewestablecimiento.text =
                    it }
                holder.textViewnombre.text =  ""
                holder.textViewapellido.text =  ""
                holder.textViewsexo.text =  ""
                holder.textViewnroci.text =  ""
                holder.textViewfechadon.text =  item.fecha
        }
//
    }
}

