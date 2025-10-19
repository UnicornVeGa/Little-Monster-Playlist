package com.example.littlemonsterplaylist.ui.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.littlemonsterplaylist.R
import com.example.littlemonsterplaylist.data.remote.model.SongDto
import com.example.littlemonsterplaylist.databinding.SongElementBinding

class SongViewHolder (
    private val binding: SongElementBinding,
    private val onGameClick: (SongDto) -> Unit
): RecyclerView.ViewHolder(binding.root) {

    private var currentItem: SongDto? = null

    // Se asocia a la tarjeta la función que representa el click en ella
    init {
        binding.root.setOnClickListener {
            currentItem?.let(onGameClick)
        }
    }

    // Función para poner los elementos del currentItem en la tarjeta de presentación de una canción
    fun bind(song: SongDto) {
        currentItem = song
        binding.tvName.text = song.name
        binding.tvYear.text = song.year
        binding.tvAlbum.text = binding.root.context.getString(R.string.album_text, song.album)
        binding.tvGenre.text = binding.root.context.getString(R.string.genero_text, song.genre)

        Glide.with(binding.root.context) // Manejo de la imagen con Glide:
            .load(song.imageLink)
            .into(binding.ivThumbnail)
    }

    // Se crea y retorna la tarjetita (view holder) en el contexto del padre que será un ViewGroup que contenga varias tarjetitas
    companion object {
        fun create(
            parent: ViewGroup,
            onSongClick: (SongDto) -> Unit
        ): SongViewHolder {
            val binding = SongElementBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
            return SongViewHolder(binding, onSongClick)
        }
    }

}