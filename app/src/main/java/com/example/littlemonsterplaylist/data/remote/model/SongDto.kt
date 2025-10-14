package com.example.littlemonsterplaylist.data.remote.model

import com.google.gson.annotations.SerializedName

data class SongDto(
    @SerializedName("id")
    var id: String? = null,
    @SerializedName("name")
    var name: String? = null,
    @SerializedName("album")
    var album: String? = null,
    @SerializedName("year")
    var year: String? = null,
    @SerializedName("genre")
    var genre: String? = null,
    @SerializedName("image_link")
    var imageLink: String? = null
)
