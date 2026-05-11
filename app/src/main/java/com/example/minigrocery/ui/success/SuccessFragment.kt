package com.example.minigrocery.ui.success

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.minigrocery.R
import com.example.minigrocery.databinding.FragmentSuccessBinding
import kotlin.random.Random

class SuccessFragment :
    Fragment(R.layout.fragment_success) {

    private var _binding: FragmentSuccessBinding? = null

    private val binding get() = _binding!!

    override fun onViewCreated(
        view: View,
        savedInstanceState: Bundle?
    ) {

        super.onViewCreated(view, savedInstanceState)

        _binding = FragmentSuccessBinding.bind(view)

        val orderId =
            Random.nextInt(1000, 9999)

        binding.tvOrderId.text =
            "Order ID: #MG$orderId"

        binding.btnContinueShopping.setOnClickListener {

            findNavController().navigate(
                R.id.homeFragment
            )
        }
    }

    override fun onDestroyView() {

        super.onDestroyView()

        _binding = null
    }
}