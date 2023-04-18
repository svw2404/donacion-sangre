package com.example.donacionsangre.UI.Main.Perfil.Editar_Info

import android.app.DatePickerDialog
import android.content.Context
import android.graphics.Color
import android.os.Bundle
import android.view.*
import android.widget.*
import androidx.appcompat.app.ActionBar
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.example.donacionsangre.R
import com.example.donacionsangre.UI.Main.Certificado.FragmentCertificado
import com.example.donacionsangre.UI.Main.Perfil.Editar_Info.model.Editar
import com.example.donacionsangre.config.PrefRepository
import com.example.donacionsangre.databinding.FragmentEditarInfoBinding

import java.util.*
import kotlin.collections.HashMap

class FragmentEditarInfo : Fragment() {
    var prefRepository: PrefRepository? = null


    private lateinit var binding: FragmentEditarInfoBinding
    private var sex: Spinner? = null
    lateinit var name: EditText
    lateinit var surname: EditText
    lateinit var email: EditText
    lateinit var check1: TextView
    lateinit var check2: TextView
    lateinit var check3: TextView
    lateinit var check4: TextView
    lateinit var check5: TextView
    lateinit var date: TextView
    lateinit var button: Button
    private lateinit var context2: Context
    var sexo: String? = ""
    val regex_celular = Regex("09([6-9])([0-9]{7})")
    val regex_email = Regex("(.*)@([A-z]*)[.]([A-z]{1,4}|([A-z]{1,4}).([A-z]{1,4}))")
    val regex_ruc = Regex("(([1-9])[0-9]*)-([0-9])")
    val regex_nombre = Regex("([A-z]{1,})|([A-z]{1,})([ ]([A-z]{1,})){1,}")
    val regex_apellido = Regex("([A-z]{1,})|([A-z]{1,})([ ]([A-z]{1,})){1,}")
    var days = 0
    private lateinit var viewModel: FragmentEditarInfoViewModel
    private lateinit var fc: FragmentCertificado

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }
    


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        prefRepository = context?.let { PrefRepository(it) }
        binding = FragmentEditarInfoBinding.inflate(inflater, container, false)
        (activity as AppCompatActivity).supportActionBar?.displayOptions = ActionBar.DISPLAY_SHOW_CUSTOM
        (activity as AppCompatActivity).supportActionBar?.setDisplayHomeAsUpEnabled(true)
        name = binding.name
        surname = binding.surname
        sex = binding.spinner

        date = binding.date
        email = binding.email

        check1 = binding.check1
        check2 = binding.check2
        check3 = binding.check3
        check4 = binding.check4
        check5 = binding.check5
        button = binding.button


        date.setOnClickListener {
            val myCalendar = Calendar.getInstance()
            val year = myCalendar.get(Calendar.YEAR)
            val month = myCalendar.get(Calendar.MONTH)
            val day = myCalendar.get(Calendar.DAY_OF_MONTH)
            DatePickerDialog(
                context2,
                DatePickerDialog.OnDateSetListener { view, year, month, day ->
                    date.setText("$day/${month + 1}/$year")
                    days=1
                },
                year,
                month,
                day
            ).show()

        }

        val hashSexo: HashMap<String, String> = hashMapOf("" to "", "F" to "Femenino", "M" to "Masculino")

        val listaSexo = arrayListOf(hashSexo.get(""), hashSexo.get("F"), hashSexo.get("M"))

        var adaptador: ArrayAdapter<String> =
            ArrayAdapter(context2, android.R.layout.simple_spinner_item, listaSexo)
        sex?.adapter = adaptador

        button.setOnClickListener {

            if (regex_nombre.matches(name.text.toString()) == false || regex_email.matches(email.text.toString()) == false || regex_apellido.matches(surname.text.toString()) == false || days != 1 || sex?.getSelectedItem() == "")  {


                if (regex_email.matches(email.text.toString()) == false) {
                    check5.visibility = View.VISIBLE
                    check5.text = "X"
                    check5.setTextColor(Color.RED)
                } else {
                    check5.visibility = View.VISIBLE
                    check5.text = "✓"
                    check5.setTextColor(Color.GREEN)
                }

                if (regex_nombre.matches(name.text.toString()) == false) {
                    check1.visibility = View.VISIBLE
                    check1.text = "X"
                    check1.setTextColor(Color.RED)
                } else {
                    check1.visibility = View.VISIBLE
                    check1.text = "✓"
                    check1.setTextColor(Color.GREEN)
                }

                if (regex_apellido.matches(surname.text.toString()) == false) {
                    check2.visibility = View.VISIBLE
                    check2.text = "X"
                    check2.setTextColor(Color.RED)
                } else {
                    check2.visibility = View.VISIBLE
                    check2.text = "✓"
                    check2.setTextColor(Color.GREEN)
                }

                if (sex?.getSelectedItem() == "") {
                    check3.visibility = View.VISIBLE
                    check3.text = "X"
                    check3.setTextColor(Color.RED)
                } else {
                    check3.visibility = View.VISIBLE
                    check3.text = "✓"
                    check3.setTextColor(Color.GREEN)
                }

                if (days != 1) {
                    check4.visibility = View.VISIBLE
                    check4.text = "X"
                    check4.setTextColor(Color.RED)
                } else {
                    check4.visibility = View.VISIBLE
                    check4.text = "✓"
                    check4.setTextColor(Color.GREEN)
                }

                Toast.makeText(
                    context2,
                    "Ocurrió un error. Revisa tu info.",
                    Toast.LENGTH_SHORT
                ).show()


            } else {

                check1.visibility = View.VISIBLE
                check1.text = "✓"
                check1.setTextColor(Color.GREEN)

                check2.visibility = View.VISIBLE
                check2.text = "✓"
                check2.setTextColor(Color.GREEN)

                check3.visibility = View.VISIBLE
                check3.text = "✓"
                check3.setTextColor(Color.GREEN)

                check4.visibility = View.VISIBLE
                check4.text = "✓"
                check4.setTextColor(Color.GREEN)

                check5.visibility = View.VISIBLE
                check5.text = "✓"
                check5.setTextColor(Color.GREEN)

                Toast.makeText(
                    context2,
                    "Gracias por la info. Acabas de ser DOXEADOOO",
                    Toast.LENGTH_SHORT
                ).show()



                val info = Editar(name.text.toString(), surname.text.toString(), hashSexo.entries.find { it.value == sex?.getSelectedItem() }?.key.toString(),
                    date.text.toString(), email.text.toString())
                viewModel.putInfos(info, prefRepository?.getToken().toString())
//                apiService.putInfos(info) {
//                    if (it.nombre != null) {
//                        it.nombre = name.toString()
//                        it.apellido = surname.toString()
//                        it.correo = email.toString()
//                        it.created_at = ""
//                        it.sexo = sexo.toString()
//                        it.fecha_nacimiento= date.toString()
//
//                    }
            }
        }
        return binding.root
    }

    /*fun getUser(): Editar{
        return Editar(name.text.toString(), surname.text.toString(), hashSexo.get(sex?.getSelectedItem()).toString(),
            date.text.toString(), email.text.toString())
    }*/
    override fun onAttach(context: Context) {
        super.onAttach(context)
        this.context2 = context
    }

    override fun onActivityCreated(savedInstanceState: Bundle?) {
        super.onActivityCreated(savedInstanceState)
        viewModel = ViewModelProvider(this).get(FragmentEditarInfoViewModel::class.java)
//        viewModel.putInfos()
    }

}


