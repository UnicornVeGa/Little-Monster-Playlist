package com.example.littlemonsterplaylist.ui.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.littlemonsterplaylist.R
import com.example.littlemonsterplaylist.databinding.FragmentServerErrorBinding

private const val SONG_ID = "song_id"

class ServerErrorFragment : Fragment() {

    private var _binding: FragmentServerErrorBinding? = null
    private val binding get() = _binding!!

    private var songId: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let { args ->
            songId = args.getString(SONG_ID)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        // Inflate the layout for this fragment
        _binding = FragmentServerErrorBinding.inflate(inflater,container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Implementación manual de la reconexión
        binding.btRetry.setOnClickListener {
            loadFragment()
        }
    }

    private fun loadFragment() {
        val nextFragment = if (songId.isNullOrEmpty()) SongsListFragment() else SongDetailFragment.newInstance(songId!!)

        requireActivity().supportFragmentManager.beginTransaction()
            .replace(R.id.fcvMain, nextFragment)
            .disallowAddToBackStack()
            .commit()
    }

    companion object {
        @JvmStatic
        fun newInstance(song_id: String?) =
            ServerErrorFragment().apply {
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