package com.example.littlemonsterplaylist

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.littlemonsterplaylist.databinding.ActivityMainBinding
import com.example.littlemonsterplaylist.ui.fragments.WelcomeFragment


class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private var insetTop = 0
    private var insetBottom = 0
    private var insetLeft = 0
    private var insetRight = 0


    override fun onCreate(savedInstanceState: Bundle?) {
        val splashScreen = installSplashScreen()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        supportFragmentManager.addOnBackStackChangedListener {
            applyDynamicPadding()
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())

            insetTop = systemBars.top
            insetBottom = systemBars.bottom
            insetLeft = systemBars.left
            insetRight = systemBars.right

            applyDynamicPadding()
            insets
        }


        supportFragmentManager.beginTransaction().replace(
            binding.fcvMain.id,
            WelcomeFragment()
        ).commit()
    }

    private fun applyDynamicPadding() {
        val currentFragment = supportFragmentManager.findFragmentById(binding.fcvMain.id)

        if (currentFragment is WelcomeFragment) {
            binding.main.setPadding(
                insetLeft,
                0,
                insetRight,
                insetBottom
            )
        } else {
            binding.main.setPadding(
                insetLeft,
                insetTop,
                insetRight,
                insetBottom
            )
        }
    }

}