package com.example.donacionsangre.data

import com.example.donacionsangre.ItemsCertificado
import com.example.donacionsangre.R

class DataCertificado {
    fun loadItemsCertificado(): List<ItemsCertificado> {
        return listOf<ItemsCertificado>(
            ItemsCertificado("Cantaro", "Benitez", "Carlos","Masculino",
                5098791,"29/05/2022"),
            ItemsCertificado("Nissei", "Rey", "Carlos","Masculino",
                5098791,"29/05/2022")
        )
    }

}