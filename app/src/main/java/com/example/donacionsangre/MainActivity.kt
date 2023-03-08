package com.example.donacionsangre

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.example.donacionsangre.UI.Main.FragmentMain

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.container, FragmentMain.newInstance())
                .commitNow()
        }
    }
}