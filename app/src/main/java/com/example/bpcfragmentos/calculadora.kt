package com.example.bpcfragmentos

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [calculadora.newInstance] factory method to
 * create an instance of this fragment.
 */
class calculadora : Fragment() {
    // TODO: Rename and change types of parameters
    private var param1: String? = null
    private var param2: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_calculadora, container, false)

        val btn1 = view.findViewById<Button>(R.id.one)
        val btn2 = view.findViewById<Button>(R.id.two)
        val btn3 = view.findViewById<Button>(R.id.three)
        val btn4 = view.findViewById<Button>(R.id.faw)
        val btn5 = view.findViewById<Button>(R.id.five)
        val btn6 = view.findViewById<Button>(R.id.six)
        val btn7 = view.findViewById<Button>(R.id.seven)
        val btn8 = view.findViewById<Button>(R.id.eight)
        val btn9 = view.findViewById<Button>(R.id.nine)
        val btn0 = view.findViewById<Button>(R.id.zero)

        val btnADD = view.findViewById<Button>(R.id.ADD)
        val btnMIN = view.findViewById<Button>(R.id.MIN)
        val btnMUL = view.findViewById<Button>(R.id.MUL)
        val btnDIV = view.findViewById<Button>(R.id.DIV)
        val btnAC = view.findViewById<Button>(R.id.AC)
        val btnEQ = view.findViewById<Button>(R.id.EQ)
        val btnNEG = view.findViewById<Button>(R.id.NEG)

        val pantalla = view.findViewById<TextView>(R.id.pantalla)

        btn1.setOnClickListener {
            pantalla.text=pantalla.text.toString()+"1"
        }

        btn2.setOnClickListener {
            pantalla.text=pantalla.text.toString()+"2"
        }

        btn3.setOnClickListener {
            pantalla.text=pantalla.text.toString()+"3"
        }

        btn4.setOnClickListener {
            pantalla.text=pantalla.text.toString()+"4"
        }
        btn5.setOnClickListener {
            pantalla.text=pantalla.text.toString()+"5"
        }

        btn6.setOnClickListener {
            pantalla.text=pantalla.text.toString()+"6"
        }

        btn7.setOnClickListener {
            pantalla.text=pantalla.text.toString()+"7"
        }

        btn8.setOnClickListener {
            pantalla.text=pantalla.text.toString()+"8"
        }

        btn9.setOnClickListener {
            pantalla.text=pantalla.text.toString()+"9"
        }

        btn0.setOnClickListener {
            pantalla.text=pantalla.text.toString()+"0"
        }

        btnADD.setOnClickListener {
            pantalla.text=pantalla.text.toString()+"+"
        }

        btnMIN.setOnClickListener {
            pantalla.text=pantalla.text.toString()+"-"
        }

        btnDIV.setOnClickListener {
            pantalla.text=pantalla.text.toString()+"/"
        }

        btnMUL.setOnClickListener {
            pantalla.text=pantalla.text.toString()+"*"
        }

        btnNEG.setOnClickListener {
            pantalla.text=pantalla.text.toString()+"-"
        }

        btnAC.setOnClickListener {
            pantalla.text=""
        }

        btnEQ.setOnClickListener {

            try {
                var operate = pantalla.text.toString()
                val numbers = mutableListOf<Double>()
                val operadores = mutableListOf<Char>()

                var numeroActual = ""

                for (i in operate.indices) {
                    val c = operate[i]

                    if (c.isDigit() || c == '.') {
                        numeroActual += c
                    }
                    else if (c == '+' || c == '-' || c == '*' || c == '/') {

                        // Si es un negativo y está al inicio o después de otro operador
                        if (c == '-' && (i == 0 || operate[i - 1] in "+-*/")) {
                            numeroActual += c
                        } else {
                            numbers.add(numeroActual.toDouble())
                            numeroActual = ""
                            operadores.add(c)
                        }
                    }
                }
                if (numeroActual.isNotEmpty()) {
                    numbers.add(numeroActual.toDouble())
                }
                var resultado = numbers[0]
                for (i in operadores.indices) {

                    val nextNum = numbers[i + 1].toDouble()

                    /* when (operadores[i]) {
                         '+' -> resultado += siguienteNumero
                         '-' -> resultado -= siguienteNumero
                         '*' -> resultado *= siguienteNumero
                         '/' -> resultado /= siguienteNumero
                     }*/

                    if (operadores[i]!=null){
                        if (operadores[i]=='+'){
                            resultado += nextNum
                        } else if(operadores[i]=='-'){
                            resultado -= nextNum
                        } else if(operadores[i]=='*'){
                            resultado *= nextNum
                        } else if(operadores[i]=='/'){
                            resultado /= nextNum
                        }
                    }
                }


                pantalla.text = resultado.toString()

            } catch (e: Exception) {
                pantalla.text = "Error"
            }
        }
        return view
    }

    companion object {
        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param param1 Parameter 1.
         * @param param2 Parameter 2.
         * @return A new instance of fragment calculadora.
         */
        // TODO: Rename and change types and number of parameters
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            calculadora().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}