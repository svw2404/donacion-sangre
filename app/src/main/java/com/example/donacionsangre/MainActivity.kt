package com.example.donacionsangre

//import com.example.donacionsangre.UI.Main.Perfil.FragmentPerfil
import android.os.Bundle
import android.view.MenuItem
import androidx.appcompat.app.ActionBar
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.example.donacionsangre.UI.Main.Certificado.FragmentCertificado
import com.example.donacionsangre.UI.Main.Mapa.FragmentMapa
import com.example.donacionsangre.UI.Main.Perfil.FragmentPerfil
import com.example.donacionsangre.UI.Main.Solicitud.FragmentSolicitud
import com.google.android.material.bottomnavigation.BottomNavigationView

@Suppress("DEPRECATION")
class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.container, FragmentMapa.newInstance())
                .commitNow()
            supportActionBar?.displayOptions = ActionBar.DISPLAY_SHOW_CUSTOM
            supportActionBar?.setCustomView(R.layout.nombreactionbarmapa)
            //supportActionBar?.setDisplayHomeAsUpEnabled(true);
//            val actionBar = supportActionBar
//            actionBar!!.title = "Mapa"
        }

        val navListener =
            BottomNavigationView.OnNavigationItemSelectedListener { item: MenuItem ->

                var selectedFragment: Fragment? = null
                val itemId = item.itemId
                if (itemId == R.id.Mapa) {
                    selectedFragment = FragmentMapa()
                    supportActionBar?.displayOptions = ActionBar.DISPLAY_SHOW_CUSTOM
                    supportActionBar?.setCustomView(R.layout.nombreactionbarmapa)
//                    supportActionBar?.setDisplayHomeAsUpEnabled(true)
                } else if (itemId == R.id.Solicitud) {
                    selectedFragment = FragmentSolicitud()
                    supportActionBar?.displayOptions = ActionBar.DISPLAY_SHOW_CUSTOM
                    supportActionBar?.setCustomView(R.layout.nombreactionbarsolicitudes)
//                    supportActionBar?.setDisplayHomeAsUpEnabled(true)
                } else if (itemId == R.id.Certificado) {
                    selectedFragment = FragmentCertificado()
                    supportActionBar?.setCustomView(R.layout.nombreactionbarcertificado)
                   // supportActionBar?.setDisplayHomeAsUpEnabled(true)
                } else if (itemId == R.id.Perfil) {
                    selectedFragment = FragmentPerfil()
                    supportActionBar?.displayOptions = ActionBar.DISPLAY_SHOW_CUSTOM
                    supportActionBar?.setCustomView(R.layout.nombreactionbarperfil)
//                    supportActionBar?.setDisplayHomeAsUpEnabled(true)
//                    selectedFragment = FragmentPerfil()
                 //  supportActionBar?.title = "Timba";  // provide compatibility to all the versions
                   // supportActionBar?.setCustomView(R.layout.action_bar);
                    //supportActionBar?.setBackgroundDrawable(ColorDrawable(resources.getColor(R.color.white)));
                    //supportActionBar?.title = "Donacion Sangre Paraguay"
                    //supportActionBar?.
                    //supportActionBar?.setBackgroundDrawable(ColorDrawable(resources.getColor(R.color.white)));
                    //selectedFragment = FragmentLogin()
                    selectedFragment = FragmentPerfil()
                    val actionBar = supportActionBar
                    actionBar!!.title = "Perfil"
                }
                if (selectedFragment != null) {
                    supportFragmentManager.beginTransaction().replace(R.id.container, selectedFragment).commit()
                }
                true
            }
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_navigation)
        bottomNav.setOnNavigationItemSelectedListener(navListener)
    }

//    override fun onOptionsItemSelected(item: MenuItem) = when (item.itemId) {
//        R.id.btnrecomendaciones -> {
//            val actionBar = supportActionBar
//            actionBar!!.title = "Recomendaciones"
//            supportFragmentManager.popBackStack()
//            supportFragmentManager.beginTransaction()
//                .replace(R.id.container, Recomendaciones3())
//                .commitNow()
//            true
//        }
//        else -> {
//            supportActionBar?.setDisplayHomeAsUpEnabled(true)
//            super.onOptionsItemSelected(item)
//        }
//    }
override fun onOptionsItemSelected(item: MenuItem): Boolean {
    when (item.itemId) {
        android.R.id.home -> {
            supportFragmentManager.popBackStack()
            return true
        }
    }
    return false
}

}