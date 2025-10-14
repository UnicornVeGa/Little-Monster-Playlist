package com.example.littlemonsterplaylist.data

import com.example.littlemonsterplaylist.data.remote.SongsApi
import com.example.littlemonsterplaylist.data.remote.model.SongDetailDto
import com.example.littlemonsterplaylist.data.remote.model.SongDto
import retrofit2.Retrofit

class SongRepository (
    private val retrofit: Retrofit
) {
    private val songsApi = retrofit.create(SongsApi::class.java)

    suspend fun getSongs(): List<SongDto> = songsApi.getSongsApiary()

    suspend fun getSongDetail(id: String?): SongDetailDto = songsApi.getSongDetailApiary(id)
}