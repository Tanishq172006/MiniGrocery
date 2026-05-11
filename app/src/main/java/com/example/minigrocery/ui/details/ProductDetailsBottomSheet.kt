package com.example.minigrocery.ui.details

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.minigrocery.data.model.Product
import com.example.minigrocery.databinding.BottomsheetProductDetailsBinding
import com.google.android.material.bottomsheet.BottomSheetDialogFragment

class ProductDetailsBottomSheet(
    private val product: Product
) : BottomSheetDialogFragment() {

    private var _binding:
            BottomsheetProductDetailsBinding? = null

    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding =
            BottomsheetProductDetailsBinding.inflate(
                inflater,
                container,
                false
            )

        return binding.root
    }

    override fun onViewCreated(
        view: View,
        savedInstanceState: Bundle?
    ) {

        super.onViewCreated(view, savedInstanceState)

        binding.ivProduct.setImageResource(product.image)

        binding.tvName.text = product.name

        binding.tvPrice.text = "₹${product.price}"
    }

    override fun onDestroyView() {

        super.onDestroyView()

        _binding = null
    }
}