package com.example.financeapp

class FinanceManager {

    private val savingsPercent = 22.0

    fun calculateResult(financeModel: FinanceModel): String {
        val totalExpenses = financeModel.rent + financeModel.food
        val savingsAmount = financeModel.salary * (savingsPercent / 100.0)
        val remainingMoney = financeModel.salary - totalExpenses - savingsAmount

        return """
            Salary: ${financeModel.salary}
            Rent: ${financeModel.rent}
            Food: ${financeModel.food}
            
            Total Expenses: $totalExpenses
            Savings Percent: $savingsPercent%
            Savings Amount: $savingsAmount
            Remaining Money: $remainingMoney
        """.trimIndent()
    }

    fun isSalaryLessThanExpenses(financeModel: FinanceModel): Boolean {
        val totalExpenses = financeModel.rent + financeModel.food
        return financeModel.salary < totalExpenses
    }
}