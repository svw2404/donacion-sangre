package com.example.donacionsangre

import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.view.MenuItem
import android.widget.TextView
import androidx.appcompat.app.ActionBar
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.example.donacionsangre.UI.Main.Certificado.FragmentCertificado
import com.example.donacionsangre.UI.Main.Login.FragmentLogin
import com.example.donacionsangre.UI.Main.Mapa.FragmentMapa
import com.example.donacionsangre.UI.Main.Perfil.FragmentPerfil
import com.example.donacionsangre.UI.Main.Solicitud.FragmentSolicitud
import com.google.android.material.bottomnavigation.BottomNavigationView


class MainActivity : AppCompatActivity() {
    private lateinit var tituloActionBar: TextView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        if (savedInstanceState == null) {
           // supportActionBar?.title = "Donacion Sangre Paraguay"
            //supportActionBar?.setBackgroundDrawable(ColorDrawable(resources.getColor(R.color.white)));

            supportFragmentManager.beginTransaction()
                .replace(R.id.container, FragmentMapa.newInstance())
                .commitNow()
        }
        

        val navListener =
            BottomNavigationView.OnNavigationItemSelectedListener { item: MenuItem ->

                var selectedFragment: Fragment? = null
                val itemId = item.itemId
                if (itemId == R.id.Mapa) {
                    selectedFragment = FragmentMapa()
                    /*supportActionBar?.setCustomView(R.layout.action_bar)
                    tituloActionBar = findViewById(R.id.loginActionBar)

                    tituloActionBar.text = "Mapa"*/
//                    supportActionBar?.displayOptions = ActionBar.DISPLAY_SHOW_CUSTOM;
//                    supportActionBar?.setCustomView(R.layout.action_bar);




                } else if (itemId == R.id.Solicitud) {
                    selectedFragment = FragmentSolicitud()
                } else if (itemId == R.id.Certificado) {
                    selectedFragment = FragmentCertificado()
                } else if (itemId == R.id.Perfil) {
//                    selectedFragment = FragmentPerfil()
                 //  supportActionBar?.title = "Timba";  // provide compatibility to all the versions
                    supportActionBar?.setCustomView(R.layout.action_bar);
                    //supportActionBar?.setBackgroundDrawable(ColorDrawable(resources.getColor(R.color.white)));
                    supportActionBar?.title = "Donacion Sangre Paraguay"
                    //supportActionBar?.
                    //supportActionBar?.setBackgroundDrawable(ColorDrawable(resources.getColor(R.color.white)));
                    selectedFragment = FragmentLogin()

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
}