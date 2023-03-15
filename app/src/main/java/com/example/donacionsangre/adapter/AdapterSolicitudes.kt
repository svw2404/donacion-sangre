package com.example.donacionsangre.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.donacionsangre.R
import com.example.donacionsangre.UI.Main.Solicitud.FragmentSolicitud
import com.example.donacionsangre.UI.Main.Solicitud.model.Solicitud

class AdapterSolicitudes(
    private val context: FragmentSolicitud,
    private val dataset: ArrayList<Solicitud>?,
    ): RecyclerView.Adapter<AdapterSolicitudes.ItemViewHolder>() {
    class ItemViewHolder(private val view: View) :
        RecyclerView.ViewHolder(view) {

    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ItemViewHolder {
        val adapterLayout = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_solicitud, parent, false)
        return ItemViewHolder(adapterLayout)
    }
    override fun getItemCount(): Int {
        return dataset?.size ?: 0
    }
    override fun onBindViewHolder(holder: ItemViewHolder, position: Int) {
        val item = dataset?.get(position)

    }
}

