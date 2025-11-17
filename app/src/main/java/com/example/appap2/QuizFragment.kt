package com.example.appap2

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.RadioGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.google.android.material.switchmaterial.SwitchMaterial

class QuizFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.fragment_quiz, container, false)
    }

    fun collectAnswers(): QuizResponses? {
        val view = view ?: return null
        val riskGroup = view.findViewById<RadioGroup>(R.id.riskRadioGroup)
        val selectedRisk = when (riskGroup.checkedRadioButtonId) {
            R.id.radioRiskLow -> RiskTolerance.LOW
            R.id.radioRiskMedium -> RiskTolerance.MEDIUM
            R.id.radioRiskHigh -> RiskTolerance.HIGH
            else -> null
        }

        if (selectedRisk == null) {
            Toast.makeText(
                requireContext(),
                R.string.validation_select_risk,
                Toast.LENGTH_SHORT
            ).show()
            return null
        }

        val investments = mutableListOf<InvestmentType>()
        collectInvestment(view.findViewById(R.id.checkboxFixedIncome), investments, InvestmentType.FIXED_INCOME)
        collectInvestment(view.findViewById(R.id.checkboxFunds), investments, InvestmentType.FUNDS)
        collectInvestment(view.findViewById(R.id.checkboxStocks), investments, InvestmentType.STOCKS)
        collectInvestment(view.findViewById(R.id.checkboxCrypto), investments, InvestmentType.CRYPTO)

        val emergencySwitch = view.findViewById<SwitchMaterial>(R.id.switchEmergencyFund)
        val hasEmergencyFund = emergencySwitch.isChecked

        return QuizResponses(
            riskTolerance = selectedRisk,
            selectedInvestments = investments,
            hasEmergencyFund = hasEmergencyFund
        )
    }

    private fun collectInvestment(
        checkBox: CheckBox,
        selected: MutableList<InvestmentType>,
        investmentType: InvestmentType
    ) {
        if (checkBox.isChecked) {
            selected.add(investmentType)
        }
    }
}
