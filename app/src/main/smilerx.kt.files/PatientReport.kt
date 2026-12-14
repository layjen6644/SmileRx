
// Name: Layla Jenkins
// Date: 12/13/2026

package com.example.smilerx

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class PatientReport : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_patient_report)

        // Get patient information
        val patientName = intent.getStringExtra("patientName") ?: ""
        val chartNumber = intent.getStringExtra("chartNumber") ?: ""

        // get periodontal assessment selections
        val stage = intent.getStringExtra("stage") ?: ""
        val grade = intent.getStringExtra("grade") ?: ""
        val tissue = intent.getStringExtra("tissue") ?: ""
        val calculus = intent.getStringExtra("calculus") ?: ""
        val therapy = intent.getStringExtra("therapy") ?: ""

        // get risk factors
        val risks = listOf(
            intent.getStringExtra("risk1") ?: "",
            intent.getStringExtra("risk2") ?: "",
            intent.getStringExtra("risk3") ?: "",
            intent.getStringExtra("risk4") ?: ""
        ).filter {
            it.isNotBlank() && !it.equals("Select", ignoreCase = true)
        }.distinct()


        val txtPatientName = findViewById<TextView>(R.id.txtPatientName)
        val txtPatientChart = findViewById<TextView>(R.id.txtPatientChart)
        val txtGumStatus = findViewById<TextView>(R.id.txtGumStatus)
        val txtGumRisk = findViewById<TextView>(R.id.txtGumRisk)
        val txtGumFactors = findViewById<TextView>(R.id.txtGumFactors)
        val txtPerioDetails = findViewById<TextView>(R.id.txtPerioDetails)
        val txtRoutine1 = findViewById<TextView>(R.id.txtRoutine1)
        val txtRoutine2 = findViewById<TextView>(R.id.txtRoutine2)
        val btnEmail = findViewById<Button>(R.id.btnEmail)


        txtPatientName.text = "Patient Name: $patientName"
        txtPatientChart.text = "Chart No.: $chartNumber"

        // Explain periodontal stage
        val stageDescription = when {
            stage.startsWith("Stage I") ->
                "Stage I: Periodontal disease is in its early stage. " +
                        "There is initial loss of the supporting structures around the teeth. " +
                        "Early treatment and ongoing maintenance can help prevent further damage."

            stage.startsWith("Stage II") ->
                "Stage II: Periodontal disease has progressed and there is " +
                        "moderate loss of the supporting structures around the teeth. " +
                        "Treatment is important to control the infection and protect the remaining support."

            stage.startsWith("Stage III") ->
                "Stage III: Periodontal disease has caused significant damage " +
                        "to the supporting structures around the teeth. More complex treatment " +
                        "and careful maintenance may be needed."

            stage.startsWith("Stage IV") ->
                "Stage IV: Periodontal disease has caused advanced damage " +
                        "to the supporting structures. Comprehensive treatment and ongoing " +
                        "maintenance are important to help preserve oral function."

            else -> "Stage: $stage"
        }

        // Explain periodontal grade
        val gradeDescription = when {
            grade.startsWith("Grade A") ->
                "Grade A: The disease appears to be progressing slowly. " +
                        "Continued monitoring and preventive care are important."

            grade.startsWith("Grade B") ->
                "Grade B: The disease appears to be progressing at a moderate rate. " +
                        "Consistent treatment and maintenance can help manage its progression."

            grade.startsWith("Grade C") ->
                "Grade C: The disease appears to be progressing rapidly. " +
                        "Closer monitoring and a carefully planned treatment approach are important."

            else -> "Grade: $grade"
        }

        // Explain tissue condition
        val tissueDescription = when (tissue) {
            "Healthy" ->
                "Tissue Condition: Your gum tissue appears firm and healthy, " +
                        "with no obvious signs of inflammation."

            "Mild Inflammation" ->
                "Tissue Condition: Your gums show mild redness or inflammation. " +
                        "Improved plaque control and professional care can help."

            "Moderate Erythematous" ->
                "Tissue Condition: Your gums show moderate redness and swelling, " +
                        "which may indicate active inflammation."

            "Severe Edematous/Fibrotic" ->
                "Tissue Condition: Your gum tissue shows significant swelling " +
                        "or changes in firmness. Further professional evaluation and treatment are important."

            else -> "Tissue Condition: $tissue"
        }

        // Explain calculus buildup
        val calculusDescription = when (calculus) {
            "Light/Supragingival" ->
                "Calculus: A light amount of buildup is present, primarily above the gumline."

            "Moderate/Subgingival" ->
                "Calculus: A moderate amount of buildup is present, including deposits below the gumline."

            "Heavy/Calculus Bands" ->
                "Calculus: Heavy buildup is present. Professional removal is needed to address these deposits."

            else -> "Calculus: $calculus"
        }

        // Explain recommended therapy
        val therapyDescription = when (therapy) {
            "Routine Prophylaxis" ->
                "Recommended Therapy: Routine Prophylaxis. " +
                        "A standard preventive cleaning to help maintain oral health."

            "Scaling in the Presence of Inflammation" ->
                "Recommended Therapy: Scaling in the Presence of Inflammation. " +
                        "Professional scaling to remove plaque and buildup associated with inflamed gum tissue."

            "Scaling and Root Planing" ->
                "Recommended Therapy: Scaling and Root Planing. " +
                        "A deep cleaning procedure to remove deposits from below the gumline and smooth affected root surfaces."

            else -> "Recommended Therapy: $therapy"
        }

        // Explain selected risk factors
        val riskDescriptions = risks.map { risk ->
            when {
                risk.contains("Suboptimal Oral Hygiene", ignoreCase = true) ->
                    "Suboptimal Oral Hygiene: Inconsistent brushing and interdental cleaning " +
                            "can allow plaque to accumulate and contribute to gum inflammation."

                risk.contains("Tobacco", ignoreCase = true) ->
                    "Tobacco Use / Vaping: Tobacco and nicotine exposure can affect " +
                            "gum health, blood flow, and the body's ability to heal."

                risk.contains("Diabetes", ignoreCase = true) ->
                    "Diabetes: Diabetes, particularly when blood glucose is not well controlled, " +
                            "can increase the risk of periodontal disease and make treatment response more difficult to manage."

                risk.contains("Blood Pressure", ignoreCase = true) ->
                    "High Blood Pressure / Cardiovascular Disease: These conditions are important " +
                            "to consider when planning dental care. Share your medical history and medications " +
                            "with your dental provider."

                else -> risk
            }
        }


        txtGumStatus.text = stageDescription
        txtGumRisk.text = gradeDescription
        txtGumFactors.text =
            "$tissueDescription\n\n$calculusDescription"

        txtPerioDetails.text =
            "$therapyDescription\n\n" +
                    if (riskDescriptions.isEmpty()) {
                        "Risk Factors: No additional risk factors were selected."
                    } else {
                        "Risk Factors:\n\n" + riskDescriptions.joinToString("\n\n")
                    }

        // Display home-care instructions
        txtRoutine1.text =
            "Brush twice daily with a fluoride toothpaste. " +
                    "Clean between your teeth daily and follow your hygienist's instructions."

        txtRoutine2.text =
            "Keep your recommended periodontal maintenance appointments. " +
                    "Contact your dental provider if you notice changes in your gums."

        // Create the email report
        btnEmail.setOnClickListener {

            val report = """
                SmileRx - Periodontal Assessment Report

                Patient Name: $patientName
                Chart Number: $chartNumber

                $stageDescription

                $gradeDescription

                $tissueDescription

                $calculusDescription

                $therapyDescription

                Risk Factors:
                ${if (riskDescriptions.isEmpty()) "None selected." else riskDescriptions.joinToString("\n\n")}

                Daily Home-Care Instructions:
                ${txtRoutine1.text}

                ${txtRoutine2.text}
            """.trimIndent()

            // Open the patient's email application
            val emailIntent = Intent(Intent.ACTION_SENDTO).apply {
                data = Uri.parse("mailto:")
                putExtra(Intent.EXTRA_SUBJECT, "SmileRx Periodontal Report")
                putExtra(Intent.EXTRA_TEXT, report)
            }

            try {
                startActivity(emailIntent)
            } catch (e: Exception) {
                Toast.makeText(
                    this,
                    "No email application is available.",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }
}
