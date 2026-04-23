package com.example.financeapp

class FinanceManager {

    private val lastName = "ცხოვრებაშვილი"
    private val birthMonth = 10

    fun getSavingsPercent(): Int {
        return lastName.length + birthMonth
    }

    fun calculateResult(financeModel: FinanceModel): String {

        val savingsPercent = getSavingsPercent()
        val totalExpenses = financeModel.rent + financeModel.food
        val savingsAmount = financeModel.salary * savingsPercent / 100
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
        return financeModel.salary < (financeModel.rent + financeModel.food)
    }
}