package com.example.minigrocery.ui.home

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.minigrocery.R
import com.example.minigrocery.data.dummy.DummyData
import com.example.minigrocery.data.model.CartItem
import com.example.minigrocery.data.model.Product
import com.example.minigrocery.databinding.FragmentHomeBinding
import android.text.Editable
import android.text.TextWatcher
import androidx.fragment.app.viewModels
import com.example.minigrocery.ui.details.ProductDetailsBottomSheet
import com.example.minigrocery.utils.CartManager
import com.example.minigrocery.utils.SharedPrefManager

class HomeFragment :
    Fragment(R.layout.fragment_home),
    ProductClickListener {

    private var _binding: FragmentHomeBinding? = null
    private lateinit var productAdapter: ProductAdapter

    private val binding get() = _binding!!

    override fun onViewCreated(
        view: View,
        savedInstanceState: Bundle?
    ) {

        super.onViewCreated(view, savedInstanceState)

        _binding = FragmentHomeBinding.bind(view)

        setupCategories()

        setupProducts()
        setupSearch()
        setupRefresh()
        showShimmer()
        setupLogout()


        binding.ivCart.setOnClickListener {

            findNavController().navigate(
                R.id.action_homeFragment_to_cartFragment
            )
        }
    }

    private fun setupCategories() {

        binding.rvCategories.layoutManager =
            LinearLayoutManager(
                requireContext(),
                LinearLayoutManager.HORIZONTAL,
                false
            )

        binding.rvCategories.adapter =
            CategoryAdapter(
                DummyData.categories
            ) { category ->

                val filteredProducts =
                    DummyData.products.filter {

                        it.category == category.name
                    }

                productAdapter.updateList(filteredProducts)
            }
    }

    private fun setupProducts() {

        productAdapter =
            ProductAdapter(
                DummyData.products,
                this
            )

        binding.rvProducts.layoutManager =
            GridLayoutManager(requireContext(), 2)

        binding.rvProducts.adapter =
            productAdapter
    }

    private fun setupSearch() {

        binding.etSearch.addTextChangedListener(

            object : TextWatcher {

                override fun beforeTextChanged(
                    s: CharSequence?,
                    start: Int,
                    count: Int,
                    after: Int
                ) {}

                override fun onTextChanged(
                    s: CharSequence?,
                    start: Int,
                    before: Int,
                    count: Int
                ) {

                    val query =
                        s.toString().trim()

                    val filteredList =
                        DummyData.products.filter {

                            it.name.contains(
                                query,
                                ignoreCase = true
                            )
                        }

                    productAdapter.updateList(filteredList)
                }

                override fun afterTextChanged(s: Editable?) {}
            }
        )
    }

    override fun onAddToCart(product: Product) {

        val cartItem = CartItem(
            productId = product.id,
            name = product.name,
            price = product.price,
            image = product.image,
            quantity = 1
        )

        CartManager.addItem(cartItem)

        Toast.makeText(
            requireContext(),
            "${product.name} added to cart",
            Toast.LENGTH_SHORT
        ).show()
    }

    override fun onDestroyView() {

        super.onDestroyView()

        _binding = null
    }

    private fun setupRefresh() {

        binding.swipeRefresh.setOnRefreshListener {

            binding.swipeRefresh.postDelayed({

                if (_binding == null) return@postDelayed

                binding.swipeRefresh.isRefreshing = false

            }, 1000)
        }
    }
    private fun showShimmer() {

        binding.shimmerView.shimmerLayout.startShimmer()

        binding.rvProducts.visibility = View.GONE

        binding.shimmerView.root.visibility = View.VISIBLE

        view?.postDelayed({

            if (_binding == null) return@postDelayed

            binding.shimmerView.shimmerLayout.stopShimmer()

            binding.shimmerView.root.visibility = View.GONE

            binding.rvProducts.visibility = View.VISIBLE

        }, 1200)
    }

    override fun onProductClick(product: Product) {

        ProductDetailsBottomSheet(product)
            .show(
                parentFragmentManager,
                "details"
            )
    }
    private fun setupLogout() {

        binding.ivLogout.setOnClickListener {

            SharedPrefManager(requireContext())
                .logout()

            findNavController().navigate(
                R.id.loginFragment,
                null,
                androidx.navigation.NavOptions.Builder()
                    .setPopUpTo(
                        R.id.homeFragment,
                        true
                    )
                    .build()
            )
        }
    }

}