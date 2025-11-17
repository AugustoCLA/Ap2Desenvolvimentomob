package com.example.appap2

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.commit

class QuizActivity : AppCompatActivity() {

    private val participantName: String by lazy {
        intent.getStringExtra(IntentKeys.EXTRA_NAME).orEmpty()
    }
    private val participantAge: Int by lazy {
        intent.getIntExtra(IntentKeys.EXTRA_AGE, 0)
    }
    private val investmentHorizon: String by lazy {
        intent.getStringExtra(IntentKeys.EXTRA_HORIZON).orEmpty()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_quiz)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.quizRoot)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        if (savedInstanceState == null) {
            supportFragmentManager.commit {
                replace(R.id.quizFragmentContainer, QuizFragment())
            }
        }

        findViewById<Button>(R.id.buttonShowSummary).setOnClickListener {
            openSummaryScreen()
        }
    }

    private fun openSummaryScreen() {
        val fragment =
            supportFragmentManager.findFragmentById(R.id.quizFragmentContainer) as? QuizFragment
                ?: return
        val answers = fragment.collectAnswers() ?: return
        val score = InvestorProfileCalculator.calculateScore(answers)
        val summaryIntent = Intent(this, SummaryActivity::class.java).apply {
            putExtra(IntentKeys.EXTRA_NAME, participantName)
            putExtra(IntentKeys.EXTRA_AGE, participantAge)
            putExtra(IntentKeys.EXTRA_HORIZON, investmentHorizon)
            putExtra(IntentKeys.EXTRA_RISK_LABEL_RES, answers.riskTolerance.labelRes)
            putExtra(IntentKeys.EXTRA_INVESTMENTS, formatInvestments(answers.selectedInvestments))
            putExtra(IntentKeys.EXTRA_EMERGENCY, answers.hasEmergencyFund)
            putExtra(IntentKeys.EXTRA_SCORE, score)
        }
        startActivity(summaryIntent)
    }

    private fun formatInvestments(options: List<InvestmentType>): String {
        return if (options.isEmpty()) {
            getString(R.string.summary_no_investments)
        } else {
            options.joinToString(", ") { getString(it.labelRes) }
        }
    }
}
