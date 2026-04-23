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
            val salary = binding.mtEditSalary.text.toString().toDoubleOrNull() ?: 0.0
            val rent = binding.mtEditRent.text.toString().toDoubleOrNull() ?: 0.0
            val food = binding.mtEditFood.text.toString().toDoubleOrNull() ?: 0.0

            val resultFragment = MtResultFragment.newInstance(salary, rent, food)

            (activity as MainActivity).loadFragment(resultFragment)
        }
    }
}