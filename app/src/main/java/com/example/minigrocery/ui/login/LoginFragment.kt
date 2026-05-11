package com.example.minigrocery.ui.login

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.minigrocery.R
import com.example.minigrocery.databinding.FragmentLoginBinding
import com.example.minigrocery.utils.Constants
import com.example.minigrocery.utils.SharedPrefManager

class LoginFragment : Fragment(R.layout.fragment_login) {

    private var _binding: FragmentLoginBinding? = null

    private val binding get() = _binding!!

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        super.onViewCreated(view, savedInstanceState)

        _binding = FragmentLoginBinding.bind(view)

        binding.btnLogin.setOnClickListener {

            validateLogin()
        }
    }

    private fun validateLogin() {

        val phone = binding.etPhone.text.toString().trim()

        val otp = binding.etOtp.text.toString().trim()

        when {

            phone.isEmpty() -> {
                toast("Enter phone number")
            }

            phone.length < 10 -> {
                toast("Invalid phone number")
            }

            otp.isEmpty() -> {
                toast("Enter OTP")
            }

            otp != Constants.FAKE_OTP -> {
                toast("Invalid OTP")
            }

            else -> {
                SharedPrefManager(requireContext())
                    .setLoggedIn(true)
                toast("Login Successful")

                findNavController().navigate(
                    R.id.action_loginFragment_to_homeFragment
                )
            }
        }
    }

    private fun toast(message: String) {

        Toast.makeText(
            requireContext(),
            message,
            Toast.LENGTH_SHORT
        ).show()
    }

    override fun onDestroyView() {

        super.onDestroyView()

        _binding = null
    }
}

