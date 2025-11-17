package com.example.appap2

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class SummaryActivity : AppCompatActivity() {

    private lateinit var participantName: String
    private var participantAge: Int = 0
    private lateinit var investmentHorizon: String
    private var riskLabelRes: Int = 0
    private lateinit var investmentSummary: String
    private var hasEmergencyFund: Boolean = false
    private var quizScore: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_summary)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.summaryRoot)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        readExtras()
        populateSummary()

        findViewById<Button>(R.id.buttonCalculateProfile).setOnClickListener {
            openResultScreen()
        }
    }

    private fun readExtras() {
        participantName = intent.getStringExtra(IntentKeys.EXTRA_NAME).orEmpty()
        participantAge = intent.getIntExtra(IntentKeys.EXTRA_AGE, 0)
        investmentHorizon = intent.getStringExtra(IntentKeys.EXTRA_HORIZON).orEmpty()
        riskLabelRes = intent.getIntExtra(IntentKeys.EXTRA_RISK_LABEL_RES, R.string.risk_medium)
        investmentSummary =
            intent.getStringExtra(IntentKeys.EXTRA_INVESTMENTS)
                ?: getString(R.string.summary_no_investments)
        hasEmergencyFund = intent.getBooleanExtra(IntentKeys.EXTRA_EMERGENCY, false)
        quizScore = intent.getIntExtra(IntentKeys.EXTRA_SCORE, 0)
    }

    private fun populateSummary() {
        findViewById<TextView>(R.id.textSummaryName).text =
            getString(R.string.summary_name, participantName)
        findViewById<TextView>(R.id.textSummaryAge).text =
            getString(R.string.summary_age, participantAge)
        findViewById<TextView>(R.id.textSummaryHorizon).text =
            getString(R.string.summary_horizon, investmentHorizon)
        findViewById<TextView>(R.id.textSummaryRisk).text =
            getString(R.string.summary_risk, getString(riskLabelRes))
        findViewById<TextView>(R.id.textSummaryInvestments).text =
            getString(R.string.summary_investments, investmentSummary)
        findViewById<TextView>(R.id.textSummaryEmergency).text =
            if (hasEmergencyFund) {
                getString(R.string.summary_emergency_yes)
            } else {
                getString(R.string.summary_emergency_no)
            }
    }

    private fun openResultScreen() {
        val profileResult = InvestorProfileCalculator.determineProfile(quizScore)
        val profileName = getString(profileResult.labelRes)
        val shareMessage = getString(
            R.string.share_message,
            participantName,
            profileName,
            investmentHorizon
        )

        val intent = Intent(this, ResultActivity::class.java).apply {
            putExtra(IntentKeys.EXTRA_PROFILE_LABEL_RES, profileResult.labelRes)
            putExtra(IntentKeys.EXTRA_PROFILE_DESCRIPTION_RES, profileResult.descriptionRes)
            putExtra(IntentKeys.EXTRA_SHARE_TEXT, shareMessage)
        }
        startActivity(intent)
    }
}
