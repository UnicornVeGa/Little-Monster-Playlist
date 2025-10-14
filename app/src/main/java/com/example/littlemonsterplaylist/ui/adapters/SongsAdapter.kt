package com.example.littlemonsterplaylist.ui.adapters

import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.littlemonsterplaylist.data.remote.model.SongDto

class SongsAdapter (
    private val songs: List<SongDto>,
    private val onSongClick: (SongDto) -> Unit
): RecyclerView.Adapter<SongViewHolder> () {

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int): SongViewHolder = SongViewHolder.create(parent, onSongClick)

    override fun onBindViewHolder(
        holder: SongViewHolder,
        position: Int
    ) {
        holder.bind(songs[position])
    }

    override fun getItemCount(): Int = songs.size
}