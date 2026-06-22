package com.example.safeshield.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.safeshield.databinding.FragmentLinkCheckerBinding

class LinkCheckerFragment : Fragment() {

    private var _binding: FragmentLinkCheckerBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentLinkCheckerBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnCheckLink.setOnClickListener {
            val url = binding.etUrl.text.toString()
            if (url.isNotEmpty()) {
                binding.cardResult.visibility = View.VISIBLE
                if (url.contains("safe")) {
                    binding.tvRiskLevel.text = "Risk Level: Safe"
                    binding.tvRiskLevel.setTextColor(resources.getColor(android.R.color.holo_green_dark))
                } else {
                    binding.tvRiskLevel.text = "Risk Level: High (Phishing)"
                    binding.tvRiskLevel.setTextColor(resources.getColor(android.R.color.holo_red_dark))
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
