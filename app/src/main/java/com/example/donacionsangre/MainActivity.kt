package com.example.donacionsangre

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.Menu
import android.view.MenuInflater
import android.view.MenuItem
import androidx.fragment.app.Fragment
import com.example.donacionsangre.UI.Main.Certificado.FragmentCertificado
import com.example.donacionsangre.UI.Main.Mapa.FragmentMapa
import com.example.donacionsangre.UI.Main.Mapa.Recomendaciones.Recomendaciones
import com.example.donacionsangre.UI.Main.Perfil.FragmentPerfil
import com.example.donacionsangre.UI.Main.Perfil.Login.FragmentLogin
import com.example.donacionsangre.UI.Main.Registro.FragmentRegistro
//import com.example.donacionsangre.UI.Main.Perfil.FragmentPerfil

//import com.example.donacionsangre.UI.Main.Perfil.FragmentPerfil

import com.example.donacionsangre.UI.Main.Solicitud.FragmentSolicitud
import com.example.donacionsangre.config.PrefRepository
import com.google.android.material.bottomnavigation.BottomNavigationView


class MainActivity : AppCompatActivity() {
    var prefRepository: PrefRepository? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        prefRepository = this.let { PrefRepository(it) }
        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.container, FragmentMapa.newInstance())
                .commitNow()
            val actionBar = supportActionBar
            actionBar!!.title = "Mapa"
        }

        val navListener =
            BottomNavigationView.OnNavigationItemSelectedListener { item: MenuItem ->

                var selectedFragment: Fragment? = null
                val itemId = item.itemId
                if (itemId == R.id.Mapa) {
                    selectedFragment = FragmentMapa()
                    val actionBar = supportActionBar
                    actionBar!!.title = "Mapa"
                } else if (itemId == R.id.Solicitud) {
                    selectedFragment = FragmentSolicitud()
                    val actionBar = supportActionBar
                    actionBar!!.title = "Solicitudes"
                } else if (itemId == R.id.Certificado) {

                    if (!(prefRepository?.getToken().toString().isEmpty() || prefRepository?.getToken().toString().equals("null"))) {
                        selectedFragment = FragmentCertificado()
                    } else {
                        selectedFragment = FragmentLogin()
                    }

                    supportActionBar?.title = "Certificado"
                } else if (itemId == R.id.Perfil) {
                    if (!(prefRepository?.getToken().toString().isEmpty() || prefRepository?.getToken().toString().equals("null"))) {
                        selectedFragment = FragmentPerfil()

                        supportActionBar?.setCustomView(R.layout.action_bar);

                    } else {
                        selectedFragment = FragmentLogin()
                    }

/*if (!(prefRepository?.getToken().toString().isEmpty()) || prefRepository?.getToken() != "null"){
                        selectedFragment = FragmentCertificado()
                    }
                    else{
                        selectedFragment = FragmentLogin()
                    }

                    supportActionBar?.title= "Certificado"
                } else if (itemId == R.id.Perfil) {
                     if (!(prefRepository?.getToken().toString().isEmpty()) || prefRepository?.getToken() != "null"){
                         selectedFragment = FragmentPerfil()*/

                }
                if (selectedFragment != null) {
                    supportFragmentManager.beginTransaction()
                        .replace(R.id.container, selectedFragment).commit()
                }
                true
            }
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_navigation)
        bottomNav.setOnNavigationItemSelectedListener(navListener)
    }

    fun onCreateOptionsMenu(menu: Menu, inflater: MenuInflater) {
        inflater.inflate(R.menu.mapa, menu)
    }

    override fun onOptionsItemSelected(item: MenuItem) = when (item.itemId) {
        R.id.btnrecomendaciones -> {
            supportFragmentManager.beginTransaction()
                .replace(R.id.container, Recomendaciones.newInstance())
                .commitNow()
            true
        }
        else -> {
            // If we got here, the user's action was not recognized.
            // Invoke the superclass to handle it.
            super.onOptionsItemSelected(item)
        }
    }
}