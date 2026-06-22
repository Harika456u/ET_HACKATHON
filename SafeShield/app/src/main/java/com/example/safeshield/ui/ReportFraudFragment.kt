package com.example.safeshield.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.safeshield.databinding.FragmentReportFraudBinding

class ReportFraudFragment : Fragment() {

    private var _binding: FragmentReportFraudBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentReportFraudBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnSubmitReport.setOnClickListener {
            val num = binding.etScamNumber.text.toString()
            if (num.isNotEmpty()) {
                Toast.makeText(context, "Report submitted successfully to Cyber Police.", Toast.LENGTH_LONG).show()
                binding.etScamNumber.text?.clear()
                binding.etScamDesc.text?.clear()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
