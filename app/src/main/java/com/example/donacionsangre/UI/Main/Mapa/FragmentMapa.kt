package com.example.donacionsangre.UI.Main.Mapa


import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.*
import androidx.fragment.app.Fragment
import android.widget.RelativeLayout
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.RecyclerView
import com.example.donacionsangre.R
import com.example.donacionsangre.UI.Main.Mapa.Recomendaciones.Recomendaciones3
import com.example.donacionsangre.UI.Main.Mapa.model.Locales
import com.example.donacionsangre.adapter.AdapterLocales
import com.example.donacionsangre.databinding.FragmentMapaBinding
import com.example.donacionsangre.databinding.FragmentRecomendaciones3Binding
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.MapView
import com.google.android.gms.maps.MapsInitializer
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.model.BitmapDescriptorFactory
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.Marker
import com.google.android.gms.maps.model.MarkerOptions

class FragmentMapa : Fragment(), OnMapReadyCallback {
    private lateinit var viewModel: FragmentMapaViewModel
    private lateinit var binding : FragmentMapaBinding
    private lateinit var map: GoogleMap
    private var MapView : MapView? = null
    private var zoomMap:Float ?=null
    private var markerList = ArrayList<Marker>()
    companion object {
        fun newInstance() = FragmentMapa()
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        super.onCreate(savedInstanceState)

        binding = FragmentMapaBinding.inflate(inflater,container,false)
        (activity as AppCompatActivity).supportActionBar?.setCustomView(R.layout.nombreactionbarmapa)
//        val buttonVerMas: Button =
        configureMaps(savedInstanceState)
        return binding.root
    }
    override fun onActivityCreated(savedInstanceState: Bundle?) {
        super.onActivityCreated(savedInstanceState)
        viewModel = ViewModelProvider(this).get(FragmentMapaViewModel::class.java)
        viewModel.locales.observe(viewLifecycleOwner, Observer { it ->
            createMarker()
            val recyclerView =binding.coordinatorLayout.findViewById<RecyclerView>(R.id.rvLista)
            val myDataset = viewModel.locales.value
            recyclerView.adapter = AdapterLocales(this, myDataset, map)
            recyclerView.setHasFixedSize(true)
        })
        viewModel.getLocales()
    }
    override fun onMapReady(googleMap: GoogleMap) {
        googleMap.let {
            map = it
        }
        val py = LatLng(-25.250, -57.536)
        googleMap.animateCamera(CameraUpdateFactory.newLatLngZoom(py, zoomMap ?:10f))
        googleMap.uiSettings.isMapToolbarEnabled = true
        //get Zoom Map
        googleMap.setOnCameraIdleListener {
            zoomMap = googleMap.cameraPosition.zoom
        }
    }
    private fun configureMaps(saved: Bundle?) {
        try {
            MapView = binding.mapViewFragment
            MapView?.onCreate(saved)
            MapView?.onResume()

            MapsInitializer.initialize(requireActivity().applicationContext)

            MapView?.getMapAsync(this)
            val locationButton =
                (binding.mapViewFragment.findViewById<View>(Integer.parseInt("1"))?.parent as View).findViewById<View>(
                    Integer.parseInt("2")
                )
            setHasOptionsMenu(true)
            val rlp = locationButton.layoutParams as RelativeLayout.LayoutParams
            rlp.addRule(RelativeLayout.ALIGN_PARENT_TOP, RelativeLayout.TRUE)
            rlp.addRule(RelativeLayout.ALIGN_PARENT_BOTTOM, 0)
            rlp.setMargins(0, 160, 30, 0)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
    override fun onCreateOptionsMenu(menu: Menu, inflater: MenuInflater) {
        inflater.inflate(R.menu.mapa, menu)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        var fr = getFragmentManager()?.beginTransaction()
        fr?.replace(R.id.container, Recomendaciones3())
        fr?.addToBackStack(FragmentMapa().toString())
        (activity as AppCompatActivity).supportActionBar?.setCustomView(R.layout.nombreactionbarrecomendaciones)
        fr?.commit()
        return true
    }
    private fun createMarker() {


        viewModel.locales.value?.forEach {local ->
            val latLng = LatLng(local.latitud.toDouble(), local.longitud.toDouble())
            val marker = map.addMarker(MarkerOptions().position(latLng).icon(BitmapDescriptorFactory.fromResource(R.drawable.hospital)))
            if (marker != null) {
                marker.title = local.local_donacion
                markerList.add(marker)
                //onAlertDialog(marker, local)
            }
        }
        map.setOnMarkerClickListener { marker ->
            println(marker.title)
            marker.showInfoWindow()
            onAlertDialog(marker, viewModel.locales.value)
            true
        }
    }
    fun onAlertDialog(marker: Marker, local: ArrayList<Locales>?) {
        val builder = AlertDialog.Builder(requireContext())
        if (local != null) {
            for(i in 0 until local.size){
                println(local.get(i))
                if (local[i].local_donacion == marker.title){
                    builder.setTitle(marker.title)
                    builder.setMessage("Direccion: ${local[i].direccion} \nHorario: ${local.get(i).hora_apertura}:00 - ${local.get(i).hora_cierre}:00" )
                    builder.setPositiveButton(
                        "Ok") { dialog, id ->
                    }
                    builder.setNegativeButton(
                        "Ir") { dialog, id ->
                        val coordenadas = local.get(i)?.latitud.toString()+","+local.get(i)?.longitud.toString()
                        val IntentUbi = Uri.parse("geo:0,0?q=$coordenadas")

                        val mapIntent = Intent(Intent.ACTION_VIEW, IntentUbi)
                        mapIntent.setPackage("com.google.android.apps.maps")
                        context?.startActivity(mapIntent)
                        }
                    builder.show()
                    break
                }
            }
        }
    }
    fun zoomMap(){
        viewModel.locales.value?.forEach { local ->
            val latLng = LatLng(local.latitud.toDouble(), local.longitud.toDouble())
            map.animateCamera(
                CameraUpdateFactory.newLatLngZoom(latLng, 14f),
                4000,
                null
            )
        }

//        map.animateCamera(
//            CameraUpdateFactory.newLatLngZoom(cantaro, 14f),
//            4000,
//            null
//        )
//        map.animateCamera(
//            CameraUpdateFactory.newLatLngZoom(cantaro2, 14f),
//            4000,
//            null
//        )
    }
}