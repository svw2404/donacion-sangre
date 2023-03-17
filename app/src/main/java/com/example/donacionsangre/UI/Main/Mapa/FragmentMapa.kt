package com.example.donacionsangre.UI.Main.Mapa


import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.MenuItem
import android.view.View
import android.view.ViewGroup
import android.widget.RelativeLayout
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.RecyclerView
import com.example.donacionsangre.R
import com.example.donacionsangre.UI.Main.Certificado.FragmentCertificado
import com.example.donacionsangre.UI.Main.Perfil.FragmentPerfil
import com.example.donacionsangre.UI.Main.Solicitud.FragmentSolicitud
import com.example.donacionsangre.adapter.AdapterLocales
import com.example.donacionsangre.databinding.FragmentMapaBinding
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.MapView
import com.google.android.gms.maps.MapsInitializer
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.model.BitmapDescriptorFactory
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.Marker
import com.google.android.gms.maps.model.MarkerOptions
import com.google.android.material.bottomnavigation.BottomNavigationView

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
//        val buttonVerMas: Button =
        configureMaps(savedInstanceState)
//        Api.retrofitService.getSolicitudes().enqueue(object: Callback<String> {
//            override fun onResponse(call: Call<String>, response: Response<String>){
//                binding.mensaje.text = response.body()
//            }
//            override fun onFailure(call: Call<String>,t:Throwable){
//                binding.mensaje.text = " "
//            }
//        })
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
            //Button Center Location:
            val locationButton =
                (binding.mapViewFragment.findViewById<View>(Integer.parseInt("1"))?.parent as View).findViewById<View>(
                    Integer.parseInt("2")
                )
            val rlp = locationButton.layoutParams as RelativeLayout.LayoutParams
            rlp.addRule(RelativeLayout.ALIGN_PARENT_TOP, RelativeLayout.TRUE)
            rlp.addRule(RelativeLayout.ALIGN_PARENT_BOTTOM, 0)
            rlp.setMargins(0, 160, 30, 0)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
    private fun createMarker() {
        viewModel.locales.value?.forEach {local ->
            val latLng = LatLng(local.latitud.toDouble(), local.longitud.toDouble())
            val marker = map.addMarker(MarkerOptions().position(latLng).icon(BitmapDescriptorFactory.fromResource(R.drawable.hospital)))
            if (marker != null) {
                marker.title = local.local_donacion
                markerList.add(marker)
            }
        }
        map.setOnMarkerClickListener { marker ->
            println(marker.title)
            marker.showInfoWindow()
            true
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

    /*
    val markerLamda = fun(marker: String) {
        _binding.linearInfoMarker.visibility = View.VISIBLE
        _binding.linearInfoMarker.startAnimation(
            _binding.linearInfoMarker.animationCreate(
                R.anim.slide_up
            )
        )
        val cityObject = listCitys.find { it.description == marker }
        if (cityObject != null){
            _binding.tvCiudad.text = cityObject.description
            cityObject.quality.index.let {
                this.textsAQI(
                    _binding.tvDescripcion,
                    _binding.iconInfo,
                    _binding.tvQquality,
                    it
                )
            }
            GoogleMap.animateCamera(
                CameraUpdateFactory.newLatLngZoom(
                    LatLng(
                        cityObject.latitude,
                        cityObject.longitude
                    ), zoomMap ?: 13f
                )
            )
        }
        markerList.find { it.title  == marker }?.showInfoWindow()
     */
}