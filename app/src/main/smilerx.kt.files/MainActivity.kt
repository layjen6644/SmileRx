// Name: Layla Jenkins
// Date: 12/06/2026

package com.example.smilerx

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val txtName = findViewById<EditText>(R.id.txtName)
        val txtChartNo = findViewById<EditText>(R.id.txtChartNo)
        val btnNext = findViewById<Button>(R.id.btnNext)

        btnNext.setOnClickListener {
            // Get the information entered by the user
            val patientName = txtName.text.toString().trim()
            val chartNumber = txtChartNo.text.toString().trim()

            // Error handling to make sure something is entered
            if (patientName.isEmpty() || chartNumber.isEmpty()) {

                Toast.makeText(
                    this,
                    "Please enter the patient name and chart number.",
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                // Open the periodontal assessment screen
                val intent = Intent(this, PeriodontalAssessment::class.java)
                // Transfer patient information to the next activity
                intent.putExtra("patientName", patientName)
                intent.putExtra("chartNumber", chartNumber)
                startActivity(intent)
            }
        }
    }
}
