package com.example.littlemonsterplaylist.data.remote.model

import com.google.gson.annotations.SerializedName

data class SongDetailDto(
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
    @SerializedName("best_part")
    var favPart: String? = null,
    @SerializedName("has_oficial_video")
    var hasOfficialVideo: String? = null,
    @SerializedName("song_link")
    var songLink: String? = null,
    @SerializedName("image_link")
    var imageLink: String? = null
)
