package com.example.donacionsangre.UI.Main.Mapa.Recomendaciones
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatActivity
import com.example.donacionsangre.databinding.FragmentRecomendaciones3Binding

class Recomendaciones3 : Fragment() {
    lateinit var binding: FragmentRecomendaciones3Binding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        binding= FragmentRecomendaciones3Binding.inflate(inflater, container, false)
        (activity as AppCompatActivity).supportActionBar?.title = "Recomendaciones"
        (activity as AppCompatActivity).supportActionBar?.setDisplayHomeAsUpEnabled(true)
        return binding.root
    }

}
