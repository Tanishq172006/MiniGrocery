package com.example.minigrocery.ui.checkout

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.minigrocery.R
import com.example.minigrocery.databinding.FragmentCheckoutBinding

class CheckoutFragment :
    Fragment(R.layout.fragment_checkout) {

    private var _binding: FragmentCheckoutBinding? = null

    private val binding get() = _binding!!

    override fun onViewCreated(
        view: View,
        savedInstanceState: Bundle?
    ) {

        super.onViewCreated(view, savedInstanceState)

        _binding = FragmentCheckoutBinding.bind(view)

        binding.btnPlaceOrder.setOnClickListener {

            placeOrder()
        }
    }

    private fun placeOrder() {

        val address =
            binding.etAddress.text.toString().trim()

        if (address.isEmpty()) {

            Toast.makeText(
                requireContext(),
                "Enter delivery address",
                Toast.LENGTH_SHORT
            ).show()

            return
        }

        findNavController().navigate(
            R.id.action_checkoutFragment_to_successFragment
        )
    }

    override fun onDestroyView() {

        super.onDestroyView()

        _binding = null
    }
}