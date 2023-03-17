package com.example.donacionsangre.adapter

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.donacionsangre.R
import com.example.donacionsangre.UI.Main.Solicitud.FragmentSolicitud
import com.example.donacionsangre.UI.Main.Solicitud.model.Solicitud

class AdapterSolicitudes(
    private val context: FragmentSolicitud,
    private val dataset: ArrayList<Solicitud>?,
    ): RecyclerView.Adapter<AdapterSolicitudes.ItemViewHolder>() {


    class ItemViewHolder(private val view: View) : RecyclerView.ViewHolder(view) {
        val textView_Nombre:TextView=view.findViewById(R.id.txt_Nombre_Apellido)
        val textView_Telefono:TextView=view.findViewById(R.id.txtNroTelefono)
        val textView_CI:TextView=view.findViewById(R.id.txt_CI)
        val textView_Lugar:TextView=view.findViewById(R.id.txt_LugarDonacion)
        val textView_Volumen:TextView=view.findViewById(R.id.txt_volumen)
        val textView_Fecha:TextView=view.findViewById(R.id.txt_fecha)
        val textView_SolicitudDes:TextView=view.findViewById(R.id.txtSolicitud_Desc)
        val buttonShare: ImageButton = view.findViewById(R.id.butonShare)
        val ImagenSangre : ImageView = view.findViewById(R.id.img_tipoSangre)
//        val ImagenBasurero_Gris : ImageView = view.findViewById(R.id.img_basurero_gris)
//        val ImagenBasurero_Rosado : ImageView = view.findViewById(R.id.img_basurero_rosado)


    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ItemViewHolder {
        val adapterLayout = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_solicitud, parent, false)
        return ItemViewHolder(adapterLayout)
    }
    override fun getItemCount(): Int {
        return dataset?.size ?: 0
    }

    val hashmapSangre : HashMap <Int, Int> = hashMapOf(1 to R.drawable.a_plus,
        2 to R.drawable.a_,
        3 to R.drawable.b_plus,
        4 to R.drawable.b_,
        5 to R.drawable.ab_plus,
        6 to R.drawable.ab_,
        7 to R.drawable.o_plus,
        8 to R.drawable.o_

    )
    override fun onBindViewHolder(holder: ItemViewHolder, position: Int) {
        val item = dataset?.get(position)
        if (item != null) {
            holder.textView_Nombre.text = item.nombre_apellido_donatario
            holder.textView_Telefono.text = item.telefono_contacto
            holder.textView_CI.text = item.cedula_donatario
            holder.textView_Lugar.text = item.establecimiento
            holder.textView_Volumen.text = item.volumenes_necesarios
            holder.textView_Fecha.text = item.fecha_limite
            holder.textView_SolicitudDes.text = item.solicitud
            hashmapSangre.get(item.tipo_sangre)?.let { holder.ImagenSangre.setImageResource(it) }
            holder.buttonShare.setOnClickListener{
                val shareIntent = Intent(Intent.ACTION_SEND)
                shareIntent.setType("text/plain")
                    .putExtra(Intent.EXTRA_TEXT, "Donatario: ${item.nombre_apellido_donatario}\n Cedula: ${item.cedula_donatario}\n Telefono: ${item.telefono_contacto}\n Lugar de donacion: ${item.establecimiento}\n Volumenes necesarios: ${item.volumenes_necesarios}\n ${item.solicitud}\n Fecha Limite: ${item.fecha_limite}")
                shareIntent
                context.startActivity(shareIntent)
        }
        }
    }
}

