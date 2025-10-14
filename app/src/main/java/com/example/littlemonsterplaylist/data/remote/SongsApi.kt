package com.example.littlemonsterplaylist.data.remote

import com.example.littlemonsterplaylist.data.remote.model.SongDetailDto
import com.example.littlemonsterplaylist.data.remote.model.SongDto
import retrofit2.http.GET
import retrofit2.http.Path

interface SongsApi {
    // Aquí definimos los endpoints a consumir:
    //https://private-c542a1-top10ladygagasongs1.apiary-mock.com/myfavoriteladygagasongs/my_favorite_lady_gaga_songs_list
    //https://private-c542a1-top10ladygagasongs1.apiary-mock.com/myfavoriteladygagasongs/song_detail/1001

    @GET("myfavoriteladygagasongs/my_favorite_lady_gaga_songs_list")
    suspend fun getSongsApiary(): List<SongDto>

    @GET("myfavoriteladygagasongs/song_detail/{id}") // aquí se colocan las diagonales y parámetros que sean necesarios para armar los endpoints
    suspend fun getSongDetailApiary(
        @Path("id") id: String?
    ): SongDetailDto
}