package com.example.littlemonsterplaylist.ui.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.littlemonsterplaylist.R
import com.example.littlemonsterplaylist.application.LittleMonsterPlaylistApp
import com.example.littlemonsterplaylist.data.SongRepository
import com.example.littlemonsterplaylist.databinding.FragmentSongsListBinding
import com.example.littlemonsterplaylist.ui.adapters.SongsAdapter
import kotlinx.coroutines.launch
import java.io.IOException

class SongsListFragment : Fragment() {

    private var _binding: FragmentSongsListBinding? = null
    private val binding get() = _binding!!

    private lateinit var repository: SongRepository

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        _binding = FragmentSongsListBinding.inflate(inflater,container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        repository = (requireActivity().application as LittleMonsterPlaylistApp).repository

        lifecycleScope.launch {
            try {
                val songs = repository.getSongs()
                binding.rvSongs.apply {
                    layoutManager = LinearLayoutManager(requireContext())
                    adapter = SongsAdapter(songs) { selectedSong ->

                        /*Toast.makeText(
                            requireContext(),
                            "Canción seleccionada: ${selectedSong.name}",
                            Toast.LENGTH_SHORT
                        ).show()*/

                        selectedSong.id?.let { id ->
                            requireActivity().supportFragmentManager.beginTransaction().replace(
                                R.id.fcvMain,
                                SongDetailFragment.newInstance(id)
                            ).addToBackStack(null)
                                .commit()
                        }
                    }
                }
            } catch (e: IOException) {
                Toast.makeText(
                    requireContext(),
                    "No hay conexión",
                    Toast.LENGTH_SHORT
                )
                    .show()

                requireActivity().supportFragmentManager.beginTransaction().replace(
                    R.id.fcvMain,
                    InternetErrorFragment()
                ).disallowAddToBackStack()
                    .commit()

            } catch (e: Exception) {
                Toast.makeText(
                    requireContext(),
                    "Error inesperado",
                    Toast.LENGTH_SHORT
                )
                    .show()
            } finally {
                binding.pbLoading.visibility = View.INVISIBLE
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }

}