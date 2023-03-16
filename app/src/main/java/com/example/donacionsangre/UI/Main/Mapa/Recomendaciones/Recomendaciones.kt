package com.example.donacionsangre.UI.Main.Mapa.Recomendaciones

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.donacionsangre.R
import com.example.donacionsangre.UI.Main.Mapa.FragmentMapa


class Recomendaciones : Fragment() {
    companion object {
        fun newInstance() = FragmentMapa()
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_recomendaciones, container, false)
    }

}