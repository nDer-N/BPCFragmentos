package com.example.bpcfragmentos

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val inicio = findViewById<Button>(R.id.inicio)
        val calc = findViewById<Button>(R.id.calculadora)
        val imc = findViewById<Button>(R.id.IMC)

        inicio.setOnClickListener {
            changeFragment(Inicio())
        }

        calc.setOnClickListener {
            changeFragment(calculadora())
        }

        imc.setOnClickListener {
            changeFragment(IMC())
        }
    }

    fun changeFragment (fragment: Fragment){
        val manager = supportFragmentManager
        val transaccion = manager.beginTransaction()
        transaccion.replace(R.id.fragmentContainerView3, fragment).addToBackStack(null)
        transaccion.commit()
    }

    fun msg(){
        Toast.makeText(this, "msg from activity", Toast.LENGTH_LONG).show()
    }
}