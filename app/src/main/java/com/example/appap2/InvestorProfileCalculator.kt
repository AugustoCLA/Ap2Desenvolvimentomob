package com.example.appap2

import androidx.annotation.StringRes

object InvestorProfileCalculator {

    fun calculateScore(responses: QuizResponses): Int {
        var score = responses.riskTolerance.scoreValue * 3
        score += responses.selectedInvestments.sumOf { it.weight }
        if (responses.hasEmergencyFund) {
            score += 2
        }
        return score
    }

    fun determineProfile(score: Int): InvestorProfileResult {
        return when {
            score <= 5 -> InvestorProfileResult(
                R.string.profile_conservative_title,
                R.string.profile_conservative_description
            )
            score in 6..9 -> InvestorProfileResult(
                R.string.profile_moderate_title,
                R.string.profile_moderate_description
            )
            else -> InvestorProfileResult(
                R.string.profile_aggressive_title,
                R.string.profile_aggressive_description
            )
        }
    }
}

data class InvestorProfileResult(
    @StringRes val labelRes: Int,
    @StringRes val descriptionRes: Int
)

enum class RiskTolerance(@StringRes val labelRes: Int, val scoreValue: Int) {
    LOW(R.string.risk_low, 1),
    MEDIUM(R.string.risk_medium, 2),
    HIGH(R.string.risk_high, 3)
}

data class QuizResponses(
    val riskTolerance: RiskTolerance,
    val selectedInvestments: List<InvestmentType>,
    val hasEmergencyFund: Boolean
)

enum class InvestmentType(@StringRes val labelRes: Int, val weight: Int) {
    FIXED_INCOME(R.string.investment_fixed_income, 1),
    FUNDS(R.string.investment_funds, 1),
    STOCKS(R.string.investment_stocks, 1),
    CRYPTO(R.string.investment_crypto, 2)
}
