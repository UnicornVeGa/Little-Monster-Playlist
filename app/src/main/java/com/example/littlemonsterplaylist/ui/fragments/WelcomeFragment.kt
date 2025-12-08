package com.example.littlemonsterplaylist.ui.fragments

import android.content.Intent
import android.media.MediaPlayer
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.os.bundleOf
import com.example.littlemonsterplaylist.R
import com.example.littlemonsterplaylist.databinding.FragmentSongDetailBinding
import com.example.littlemonsterplaylist.databinding.FragmentWelcomeBinding
import com.example.littlemonsterplaylist.ui.LoginActivity
import com.example.littlemonsterplaylist.utils.message
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser

class WelcomeFragment : Fragment() {

    private var _binding: FragmentWelcomeBinding? = null
    private val binding get() = _binding!!

    private lateinit var firebaseAuth: FirebaseAuth

    private var user: FirebaseUser? = null
    private var userId: String? = null

    private lateinit var mediaPlayer: MediaPlayer

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentWelcomeBinding.inflate(inflater,container,false)
        return binding.root
    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Instanciamos nuestor objeto firebaseAuth
        firebaseAuth = FirebaseAuth.getInstance()
        mediaPlayer = MediaPlayer.create(requireContext(), R.raw.welcome_audio_lady_gaga)
        mediaPlayer.setVolume((0.7).toFloat(),(0.7).toFloat())

        // Recuperamos la info del usuario autenticado
        user = firebaseAuth.currentUser
        userId = user?.uid

        binding.tvUsuario.text = user?.email

        binding.ivLadyGaga.setOnClickListener {
            mediaPlayer.start()
        }

        binding.btnIrListado.setOnClickListener {
            requireActivity().supportFragmentManager.beginTransaction().replace(
                R.id.fcvMain,
                SongsListFragment()
            ).addToBackStack(null)
                .commit()
        }

        binding.btnCerrarSesion.setOnClickListener {
            firebaseAuth.signOut()
            startActivity(Intent(requireContext(), LoginActivity::class.java))

            requireActivity().message(getString(R.string.sesi_n_cerrada_exitosamente))

            requireActivity().finish()
        }
    }

    override fun onPause() {
        super.onPause()
        mediaPlayer.pause()
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
        mediaPlayer.release()
    }

}