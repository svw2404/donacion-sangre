package com.example.donacionsangre.adapter

import android.content.Intent
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.donacionsangre.Afirmacion
import com.example.donacionsangre.ItemsCertificado
import com.example.donacionsangre.R
import com.example.donacionsangre.UI.Main.Certificado.FragmentCertificado
import com.example.donacionsangre.UI.Main.Mapa.FragmentMapa

class AdapterDatoscerti(
    private val context: FragmentCertificado,
    private val dataset2: List<ItemsCertificado>
    ): RecyclerView.Adapter<AdapterDatoscerti.ItemViewHolder>() {
        class ItemViewHolder(private val view: View) : RecyclerView.ViewHolder(view) {
            val textView1: TextView = view.findViewById(R.id.textestablecimiento)
            val textView2: TextView = view.findViewById(R.id.textapellido)
            val textView3: TextView = view.findViewById(R.id.textnombre)
            val textView4: TextView = view.findViewById(R.id.textsexo)
            val textView5: TextView = view.findViewById(R.id.textnroci)
            val textView6: TextView = view.findViewById(R.id.textfechadon)
        }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ItemViewHolder {
        val adapterLayout = LayoutInflater.from(parent.context)
            .inflate(R.layout.items_certificado, parent, false)
        return ItemViewHolder(adapterLayout)
    }
    override fun getItemCount(): Int {
        return dataset2.size
    }
    override fun onBindViewHolder(holder: ItemViewHolder, position: Int) {
        val item = dataset2[position]
        holder.textView1.text =  (item.establecimiento)
        holder.textView2.text =  (item.apellido)
        holder.textView3.text =  (item.nombre)
        holder.textView4.text =  (item.sexo)
        holder.textView5.text =  (item.nroci.toString())
        holder.textView6.text =  (item.fechadon)
        /*holder.buttonIr.setOnClickListener { view ->
            val Titulo = holder.textView3.text
            val IntentUbi = Uri.parse("geo:0,0?q=$Titulo")

            val mapIntent = Intent(Intent.ACTION_VIEW, IntentUbi)
            mapIntent.setPackage("com.google.android.apps.maps")
            context.startActivity(mapIntent)
        }*/
    }
}

