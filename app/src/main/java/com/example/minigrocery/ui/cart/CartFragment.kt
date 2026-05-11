package com.example.minigrocery.ui.cart

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.minigrocery.R
import com.example.minigrocery.databinding.FragmentCartBinding
import com.example.minigrocery.utils.CartManager

class CartFragment : Fragment(R.layout.fragment_cart) {

    private var _binding: FragmentCartBinding? = null

    private val binding get() = _binding!!

    override fun onViewCreated(
        view: View,
        savedInstanceState: Bundle?
    ) {

        super.onViewCreated(view, savedInstanceState)

        _binding = FragmentCartBinding.bind(view)

        setupCart()

        binding.btnCheckout.setOnClickListener {

            findNavController().navigate(
                R.id.action_cartFragment_to_checkoutFragment
            )
        }
    }

    private fun setupCart() {

        binding.rvCart.layoutManager =
            LinearLayoutManager(requireContext())

        binding.rvCart.adapter =
            CartAdapter(
                CartManager.cartItems
            ) {

                updateTotal()
            }

        updateTotal()
    }

    private fun updateTotal() {

        binding.tvTotal.text =
            "Total: ₹${CartManager.getTotalPrice()}"

        if (CartManager.cartItems.isEmpty()) {

            binding.tvEmptyCart.visibility =
                View.VISIBLE

            binding.rvCart.visibility =
                View.GONE

            binding.btnCheckout.visibility =
                View.GONE

        } else {

            binding.tvEmptyCart.visibility =
                View.GONE

            binding.rvCart.visibility =
                View.VISIBLE

            binding.btnCheckout.visibility =
                View.VISIBLE
        }
    }

    override fun onDestroyView() {

        super.onDestroyView()

        _binding = null
    }
}