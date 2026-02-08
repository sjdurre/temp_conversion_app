package com.example.patempconversion

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.*

//Sean Durre
//PA Temperature Conversion
//2/8/2026

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        //Show custom launcher icon in Action Bar
        supportActionBar?.setIcon(R.mipmap.ic_launcher)
        supportActionBar?.setDisplayUseLogoEnabled(true)
        supportActionBar?.setDisplayShowHomeEnabled(true)

        val txtTemp = findViewById<EditText>(R.id.txtTemp)
        val radFtoC = findViewById<RadioButton>(R.id.radFtoC)
        val radCtoF = findViewById<RadioButton>(R.id.radCtoF)
        val btnConvert = findViewById<Button>(R.id.btnConvert)
        val txtResult = findViewById<TextView>(R.id.txtResult)

        btnConvert.setOnClickListener {
            val raw = txtTemp.text.toString().trim()

            //Basic validation: empty/not a number
            val entered = raw.toDoubleOrNull()
            if (entered == null) {
                Toast.makeText(this, "Enter a valid number.", Toast.LENGTH_LONG).show()
                txtResult.text = ""
                return@setOnClickListener
            }

            if (radFtoC.isChecked) {
                //Bounds for F input
                val minF = -100.0
                val maxF = 250.0
                if (entered < minF || entered > maxF) {
                    Toast.makeText(this, "Farenheit must be between -100 and 250.", Toast.LENGTH_LONG).show()
                    txtResult.text = ""
                    return@setOnClickListener
                }

                //F to C: (F - 32) * 5/9
                val c = (entered -32.0) * (5.0 / 9.0)
                txtResult.text = "${String.format("%.2f", c)} Celcius"
            } else if (radCtoF.isChecked) {
                //Bounds for Celcius input
                val minC = -75.0
                val maxC = 125.0
                if (entered < minC || entered > maxC) {
                    Toast.makeText(this, "Celcius must be between -75 and 125.", Toast.LENGTH_LONG).show()
                    txtResult.text = ""
                    return@setOnClickListener
                }

                //C to F: (C x 9/5) + 32
                val f = (entered * (9.0 / 5.0)) + 32.0
                txtResult.text = "${String.format("%.2f", f)} Farenheit"
            } else {
                Toast.makeText(this, "Select a conversion type.", Toast.LENGTH_LONG).show()
                txtResult.text = ""
            }
        }
    }
}