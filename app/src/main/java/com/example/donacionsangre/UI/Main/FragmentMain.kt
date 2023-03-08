package com.example.donacionsangre.UI.Main


import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.donacionsangre.R
import com.example.donacionsangre.databinding.FragmentMainBinding
import com.example.donacionsangre.network.Api
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class FragmentMain : Fragment() {
    companion object {
        fun newInstance() = FragmentMain()
    }
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val binding = FragmentMainBinding.inflate(inflater,container,false)
        Api.retrofitService.getSolicitudes().enqueue(object: Callback<String> {
            override fun onResponse(call: Call<String>, response: Response<String>){
                binding.mensaje.text = response.body()
            }
            override fun onFailure(call: Call<String>,t:Throwable){
                binding.mensaje.text = " "
            }
        })
        return binding.root
    }
}