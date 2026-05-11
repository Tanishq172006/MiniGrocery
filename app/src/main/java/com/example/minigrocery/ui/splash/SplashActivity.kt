package com.example.minigrocery.ui.splash

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.minigrocery.databinding.ActivitySplashBinding
import com.example.minigrocery.ui.main.MainActivity
import com.example.minigrocery.utils.SharedPrefManager

class SplashActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySplashBinding

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        binding =
            ActivitySplashBinding.inflate(layoutInflater)

        setContentView(binding.root)
        val isLoggedIn =
            SharedPrefManager(this)
                .isLoggedIn()

        binding.root.postDelayed({

            if (isLoggedIn) {

                startActivity(
                    Intent(
                        this,
                        MainActivity::class.java
                    )
                )

            } else {

                startActivity(
                    Intent(
                        this,
                        MainActivity::class.java
                    )
                )
            }

            finish()

        }, 2000)
    }
}