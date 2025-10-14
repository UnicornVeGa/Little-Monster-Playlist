package com.example.littlemonsterplaylist.ui.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.littlemonsterplaylist.R
import com.example.littlemonsterplaylist.data.SongRepository
import com.example.littlemonsterplaylist.databinding.FragmentInternetErrorBinding
import com.example.littlemonsterplaylist.databinding.FragmentSongsListBinding

private const val SONG_ID = "song_id"

class InternetErrorFragment : Fragment() {

    private var _binding: FragmentInternetErrorBinding? = null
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
    ): View? {
        // Inflate the layout for this fragment
        _binding = FragmentInternetErrorBinding.inflate(inflater,container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.btRetry.setOnClickListener {
            val nextFragment = if (songId.isNullOrEmpty()) SongsListFragment() else SongDetailFragment.newInstance(songId!!)

            requireActivity().supportFragmentManager.beginTransaction().replace(
                R.id.fcvMain,
                nextFragment
            ).disallowAddToBackStack()
                .commit()
        }
    }

    companion object {
        @JvmStatic
        fun newInstance(song_id: String?) =
            InternetErrorFragment().apply {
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