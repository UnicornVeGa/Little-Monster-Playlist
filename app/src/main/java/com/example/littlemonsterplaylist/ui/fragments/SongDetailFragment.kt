package com.example.littlemonsterplaylist.ui.fragments

import android.content.Intent
import android.content.pm.ActivityInfo
import android.net.Uri
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.lifecycleScope
import com.bumptech.glide.Glide
import com.example.littlemonsterplaylist.R
import com.example.littlemonsterplaylist.application.LittleMonsterPlaylistApp
import com.example.littlemonsterplaylist.data.SongRepository
import com.example.littlemonsterplaylist.databinding.FragmentSongDetailBinding
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.YouTubePlayer
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.AbstractYouTubePlayerListener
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
    ): View {
        // Inflate the layout for this fragment
        _binding = FragmentSongDetailBinding.inflate(inflater,container,false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        repository = (requireActivity().application as LittleMonsterPlaylistApp).repository
        lifecycleScope.launch {
            try {
                // Obtención de los detalles de la canción desde la API
                val songDetail = repository.getSongDetail(songId)
                val videoId = (songDetail.songLink?.substringAfter('=')).toString()

                binding.tvTitle.text = songDetail.name
                binding.tvLongDesc.text = songDetail.favPart
                binding.tvAlbum.text = getString(R.string.album_text_detail, songDetail.album)
                binding.tvYear.text = getString(R.string.year_text_detail, songDetail.year)
                binding.tvGenre.text = getString(R.string.genre_text_detail, songDetail.genre)
                binding.tvHasVideoOfficial.text = if (songDetail.hasOfficialVideo.toBoolean()) getString(
                    R.string.song_has_off_video
                ) else getString(R.string.song_hasnt_off_video)

                /*
                binding.btnLinkVideo.setOnClickListener {
                    val webpage: Uri = Uri.parse(songDetail.songLink)
                    val intent = Intent(Intent.ACTION_VIEW, webpage)
                    intent.setPackage(null)
                    startActivity(intent)
                }*/

                Glide.with(requireActivity())
                    .load(songDetail.imageLink)
                    .into(binding.ivImage)

                binding.linearLayDetails.visibility = View.VISIBLE

                binding.ytpyVideo.addYouTubePlayerListener(
                    object : AbstractYouTubePlayerListener() {
                        override fun onReady(youTubePlayer: YouTubePlayer) { // Ya está listo el player
                            youTubePlayer.loadVideo(videoId,0f)
                        }
                    }
                )

                lifecycle.addObserver(binding.ytpyVideo)

            }catch (e: IOException) {
                // Se lanza el fragment mostrando un error de conexión
                requireActivity().supportFragmentManager.beginTransaction().replace(
                    R.id.fcvMain,
                    InternetErrorFragment.newInstance(songId)
                ).disallowAddToBackStack()
                    .commit()

            }catch (e: Exception) {
                // Se lanza el fragment mostrando un error del servidor
                requireActivity().supportFragmentManager.beginTransaction().replace(
                    R.id.fcvMain,
                    ServerErrorFragment.newInstance(songId)
                ).disallowAddToBackStack()
                    .commit()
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