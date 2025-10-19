package com.example.littlemonsterplaylist

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.example.littlemonsterplaylist.data.SongRepository
import com.example.littlemonsterplaylist.data.remote.RetrofitHelper
import com.example.littlemonsterplaylist.databinding.ActivityMainBinding
import com.example.littlemonsterplaylist.ui.fragments.SongsListFragment
import com.example.littlemonsterplaylist.utils.Constants
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import androidx.core.splashscreen.SplashScreen
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen


class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        val splashScreen = installSplashScreen()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        supportFragmentManager.beginTransaction().replace(
            binding.fcvMain.id,
            SongsListFragment()
        ).commit()
    }
}