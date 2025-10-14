package com.example.littlemonsterplaylist.application

import android.app.Application
import com.example.littlemonsterplaylist.data.SongRepository
import com.example.littlemonsterplaylist.data.remote.RetrofitHelper
import retrofit2.Retrofit

class LittleMonsterPlaylistApp: Application() {
    private val retrofit by lazy {
        RetrofitHelper().getRetrofit()
    }

    val repository by lazy {
        SongRepository(retrofit)
    }
}