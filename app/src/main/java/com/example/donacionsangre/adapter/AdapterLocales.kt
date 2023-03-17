package com.example.donacionsangre.adapter

import android.content.Intent
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.recyclerview.widget.RecyclerView
import com.example.donacionsangre.R
import com.example.donacionsangre.UI.Main.Mapa.FragmentMapa
import com.example.donacionsangre.UI.Main.Mapa.model.Locales
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.model.LatLng
import com.google.android.material.bottomsheet.BottomSheetBehavior



class AdapterLocales(
    private val context: FragmentMapa,
    private val dataset: ArrayList<Locales>?,
    private val map: GoogleMap?=null,
    ): RecyclerView.Adapter<AdapterLocales.ItemViewHolder>() {
        class ItemViewHolder(private val view: View, maps: GoogleMap?=null) : RecyclerView.ViewHolder(view) {
            val textView1: TextView = view.findViewById(R.id.idHora)
            val textView2: TextView = view.findViewById(R.id.idUbicacion)
            val textView3: TextView = view.findViewById(R.id.Lugar)
            val buttonIr: Button = view.findViewById(R.id.BtnIr)
            val buttonVerMas: Button = view.findViewById(R.id.BtnVerMas)
//            val maps: GoogleMap = view.findViewById(R.id.)
        }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ItemViewHolder {
        val adapterLayout = LayoutInflater.from(parent.context)
            .inflate(R.layout.items_mapa, parent, false)
        return ItemViewHolder(adapterLayout)
    }
    override fun getItemCount(): Int {
        return dataset?.size ?: 0
    }
    override fun onBindViewHolder(holder: ItemViewHolder, position: Int) {
        val item = dataset?.get(position)
        if (item != null) {
            holder.textView1.text =  item.hora_apertura.toString()+":00 - "+ item.hora_cierre + ":00"
            if ((item.hora_apertura == 0) && (item.hora_cierre == 0))
                holder.textView1.text = "N/D - N/D"


            if (item.direccion == null) {
                holder.textView2.text = "N/D"
            }
            else
            {
                holder.textView2.text =  item.direccion}


            holder.textView3.text =  item.local_donacion
        }

        holder.buttonIr.setOnClickListener { view ->
            val coordenadas = item?.latitud.toString()+","+item?.longitud.toString()
            val IntentUbi = Uri.parse("geo:0,0?q=$coordenadas")

            val mapIntent = Intent(Intent.ACTION_VIEW, IntentUbi)
            mapIntent.setPackage("com.google.android.apps.maps")
            context.startActivity(mapIntent)
        }
        holder.buttonVerMas.setOnClickListener { view ->
            val LatLong = item?.latitud?.let {
                item?.longitud?.let { it1 ->
                    LatLng(
                        it.toDouble(),
                        it1.toDouble()
                    )
                }
            }
            if (LatLong != null) {
                map?.animateCamera(
                    CameraUpdateFactory.newLatLngZoom(LatLong, 17f),
                    2000,
                    null
                )
            }
        }
    }
}

