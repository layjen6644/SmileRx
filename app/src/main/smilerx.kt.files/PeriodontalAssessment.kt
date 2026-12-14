// Name: Layla Jenkins
// Date: 12/06/2026

package com.example.smilerx

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity


class PeriodontalAssessment : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_periodontal_assessment)

        // gets pt info from first screen
        val patientName = intent.getStringExtra("patientName")
        val chartNumber = intent.getStringExtra("chartNumber")

        // display pt info
        val txtName2 = findViewById<TextView>(R.id.txtName2)
        val txtChartNo2 = findViewById<TextView>(R.id.txtChartNo2)

        txtName2.text = "Patient Name: $patientName"
        txtChartNo2.text = "Chart No.: $chartNumber"

        // Clinical parameters
        val selStage = findViewById<Spinner>(R.id.selStage)
        val selGrade = findViewById<Spinner>(R.id.selGrade)
        val selTissue = findViewById<Spinner>(R.id.selTissue)
        val selCalc = findViewById<Spinner>(R.id.selCalc)
        val selTherapy = findViewById<Spinner>(R.id.selTherapy)

        // Risk factors
        val selRisk1 = findViewById<Spinner>(R.id.selRisk1)
        val selRisk2 = findViewById<Spinner>(R.id.selRisk2)
        val selRisk3 = findViewById<Spinner>(R.id.selRisk3)
        val selRisk4 = findViewById<Spinner>(R.id.selRisk4)

        // The following is button functions
        val btnBack = findViewById<Button>(R.id.btnBack)
        val btnNext = findViewById<Button>(R.id.btnNext)


        btnBack.setOnClickListener {
            finish()
        }

        btnNext.setOnClickListener {


            if (selStage.selectedItemPosition == 0 ||
                selGrade.selectedItemPosition == 0 ||
                selTissue.selectedItemPosition == 0 ||
                selCalc.selectedItemPosition == 0 ||
                selTherapy.selectedItemPosition == 0
            ) {
                Toast.makeText(
                    this,
                    "Please complete all clinical selections.",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            // Get the selected assessment information
            val stage = selStage.selectedItem.toString()
            val grade = selGrade.selectedItem.toString()
            val tissue = selTissue.selectedItem.toString()
            val calculus = selCalc.selectedItem.toString()
            val therapy = selTherapy.selectedItem.toString()

            // Get selected risk factors
            val risk1 = selRisk1.selectedItem.toString()
            val risk2 = selRisk2.selectedItem.toString()
            val risk3 = selRisk3.selectedItem.toString()
            val risk4 = selRisk4.selectedItem.toString()

            // Open the Patient Report screen
            val intent = Intent(this, PatientReport::class.java)

            // Transfer patient information
            intent.putExtra("patientName", patientName)
            intent.putExtra("chartNumber", chartNumber)

            // Transfer periodontal assessment results
            intent.putExtra("stage", stage)
            intent.putExtra("grade", grade)
            intent.putExtra("tissue", tissue)
            intent.putExtra("calculus", calculus)
            intent.putExtra("therapy", therapy)

            // Transfer risk factors
            intent.putExtra("risk1", risk1)
            intent.putExtra("risk2", risk2)
            intent.putExtra("risk3", risk3)
            intent.putExtra("risk4", risk4)

            startActivity(intent)
        }
    }
}
