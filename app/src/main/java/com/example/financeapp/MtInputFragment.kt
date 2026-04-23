package com.example.financeapp

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.financeapp.databinding.MtFragmentInputBinding

class MtInputFragment : Fragment() {

    lateinit var binding: MtFragmentInputBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = MtFragmentInputBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.mtButtonCalculate.setOnClickListener {
            val salaryText = binding.mtEditSalary.text.toString().trim()
            val rentText = binding.mtEditRent.text.toString().trim()
            val foodText = binding.mtEditFood.text.toString().trim()

            var hasError = false

            if (salaryText.isEmpty()) {
                binding.mtEditSalary.error = "Please enter salary"
                hasError = true
            }

            if (rentText.isEmpty()) {
                binding.mtEditRent.error = "Please enter rent"
                hasError = true
            }

            if (foodText.isEmpty()) {
                binding.mtEditFood.error = "Please enter food expense"
                hasError = true
            }

            if (hasError) return@setOnClickListener

            val salary = salaryText.toDoubleOrNull()
            val rent = rentText.toDoubleOrNull()
            val food = foodText.toDoubleOrNull()

            if (salary == null) {
                binding.mtEditSalary.error = "Invalid number"
                return@setOnClickListener
            }

            if (rent == null) {
                binding.mtEditRent.error = "Invalid number"
                return@setOnClickListener
            }

            if (food == null) {
                binding.mtEditFood.error = "Invalid number"
                return@setOnClickListener
            }

            val resultFragment = MtResultFragment.newInstance(salary, rent, food)
            (activity as MainActivity).loadFragment(resultFragment, true)
        }
    }
}