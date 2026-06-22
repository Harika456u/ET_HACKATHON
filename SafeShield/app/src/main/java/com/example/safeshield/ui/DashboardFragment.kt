package com.example.safeshield.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.safeshield.databinding.FragmentDashboardBinding

import androidx.navigation.fragment.findNavController

class DashboardFragment : Fragment() {

    private var _binding: FragmentDashboardBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDashboardBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.cardAnalyzeMessage.setOnClickListener {
            findNavController().navigate(com.example.safeshield.R.id.navigation_message_analysis)
        }
        
        binding.cardScreenshot.setOnClickListener {
            findNavController().navigate(com.example.safeshield.R.id.navigation_screenshot_analysis)
        }
        
        binding.cardLinkChecker.setOnClickListener {
            findNavController().navigate(com.example.safeshield.R.id.navigation_link_checker)
        }

        binding.cardReportFraud.setOnClickListener {
            findNavController().navigate(com.example.safeshield.R.id.navigation_report_fraud)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
