package com.example.littlemonsterplaylist.ui.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.lifecycle.lifecycleScope
import com.bumptech.glide.Glide
import com.example.littlemonsterplaylist.R
import com.example.littlemonsterplaylist.application.LittleMonsterPlaylistApp
import com.example.littlemonsterplaylist.data.SongRepository
import com.example.littlemonsterplaylist.databinding.FragmentSongDetailBinding
import com.example.littlemonsterplaylist.databinding.FragmentSongsListBinding
import kotlinx.coroutines.launch
import java.io.IOException

private const val SONG_ID = "song_id"

class SongDetailFragment : Fragment() {

    private var _binding: FragmentSongDetailBinding? = null
    private val binding get() = _binding!!

    private var songId: String? = null

    private lateinit var repository: SongRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let { args ->
            songId = args.getString(SONG_ID)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        _binding = FragmentSongDetailBinding.inflate(inflater,container,false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        repository = (requireActivity().application as LittleMonsterPlaylistApp).repository
        lifecycleScope.launch {
            try {
                Toast.makeText(
                    requireContext(),
                    "ID: $songId olaaaAaa",
                    Toast.LENGTH_SHORT
                ).show()

                val songDetail = repository.getSongDetail(songId)

                binding.tvTitle.text = songDetail.name
                binding.tvLongDesc.text = songDetail.favPart

                Glide.with(requireActivity())
                    .load(songDetail.imageLink)
                    .into(binding.ivImage)

            }catch (e: IOException) {
                Toast.makeText(
                    requireContext(),
                    "No hay conexión desde detail",
                    Toast.LENGTH_SHORT
                ).show()

                requireActivity().supportFragmentManager.beginTransaction().replace(
                    R.id.fcvMain,
                    InternetErrorFragment.newInstance(songId)
                ).disallowAddToBackStack()
                    .commit()
            }catch (e: Exception) {
                // Manejamos la excepción
            }finally {
                binding.pbLoading.visibility = View.INVISIBLE
            }
        }
    }

    companion object {
        @JvmStatic
        fun newInstance(song_id: String) =
            SongDetailFragment().apply {
                arguments = Bundle().apply {
                    putString(SONG_ID, song_id)
                }
            }
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}