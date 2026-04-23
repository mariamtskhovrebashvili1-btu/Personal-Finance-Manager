package com.example.financeapp

class FinanceManager {

    private val lastName = "ცხოვრებაშვილი"
    private val birthMonth = 10

    fun getSavingsPercent(): Int {
        return lastName.length + birthMonth
    }

    fun getTotalExpenses(financeModel: FinanceModel): Double {
        return financeModel.rent + financeModel.food
    }

    fun getSavingsAmount(financeModel: FinanceModel): Double {
        return financeModel.salary * getSavingsPercent() / 100.0
    }

    fun getRemainingMoney(financeModel: FinanceModel): Double {
        return financeModel.salary - getTotalExpenses(financeModel) - getSavingsAmount(financeModel)
    }

    fun isSalaryLessThanExpenses(financeModel: FinanceModel): Boolean {
        return financeModel.salary < getTotalExpenses(financeModel)
    }

    fun calculateResult(financeModel: FinanceModel): String {
        val totalExpenses = getTotalExpenses(financeModel)
        val savingsPercent = getSavingsPercent()
        val savingsAmount = getSavingsAmount(financeModel)
        val remainingMoney = getRemainingMoney(financeModel)

        return """
            Salary: ${"%.2f".format(financeModel.salary)}
            Rent: ${"%.2f".format(financeModel.rent)}
            Food: ${"%.2f".format(financeModel.food)}
            
            Total Expenses: ${"%.2f".format(totalExpenses)}
            Personal Savings Percent: $savingsPercent%
            Savings Amount: ${"%.2f".format(savingsAmount)}
            Remaining Money: ${"%.2f".format(remainingMoney)}
        """.trimIndent()
    }
}