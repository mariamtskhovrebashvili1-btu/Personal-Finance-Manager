package com.example.financeapp

import android.graphics.Color
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.financeapp.databinding.MtFragmentResultBinding

private const val MT_SALARY = "mt_salary"
private const val MT_RENT = "mt_rent"
private const val MT_FOOD = "mt_food"

class MtResultFragment : Fragment() {

    lateinit var binding: MtFragmentResultBinding

    private var salary: Double = 0.0
    private var rent: Double = 0.0
    private var food: Double = 0.0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        arguments?.let {
            salary = it.getDouble(MT_SALARY)
            rent = it.getDouble(MT_RENT)
            food = it.getDouble(MT_FOOD)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = MtFragmentResultBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val financeModel = FinanceModel(
            salary = salary,
            rent = rent,
            food = food
        )

        val financeManager = FinanceManager()
        val resultText = financeManager.calculateResult(financeModel)

        binding.mtTextResult.text = resultText

        if (financeManager.isSalaryLessThanExpenses(financeModel)) {
            binding.mtTextResult.setTextColor(Color.RED)
        } else {
            binding.mtTextResult.setTextColor(Color.parseColor("#1B8A3B"))
        }

        binding.mtTextIdentity.text = "მარიამ ცხოვრებაშვილი, 2000"

        binding.mtButtonBack.setOnClickListener {
            parentFragmentManager.popBackStack()
        }
    }

    companion object {
        @JvmStatic
        fun newInstance(salary: Double, rent: Double, food: Double) =
            MtResultFragment().apply {
                arguments = Bundle().apply {
                    putDouble(MT_SALARY, salary)
                    putDouble(MT_RENT, rent)
                    putDouble(MT_FOOD, food)
                }
            }
    }
}