package com.example.safeshield.ui

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.safeshield.databinding.FragmentScreenshotAnalysisBinding

class ScreenshotAnalysisFragment : Fragment() {

    private var _binding: FragmentScreenshotAnalysisBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentScreenshotAnalysisBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.cardUpload.setOnClickListener {
            binding.progressBar.visibility = View.VISIBLE
            binding.cardOcrResult.visibility = View.GONE
            
            // Mock OCR delay
            Handler(Looper.getMainLooper()).postDelayed({
                if (_binding != null) {
                    binding.progressBar.visibility = View.GONE
                    binding.cardOcrResult.visibility = View.VISIBLE
                }
            }, 1500)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
