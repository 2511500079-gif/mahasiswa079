package com.a251150079.mahasiswa.model
import com.google.gson.annotations.SerializedName
import java.io.Serial

data class MahasiswaResponse(
    @SerializedName("status")
    val satus: Boolean,

    @SerializedName("message")
    val message: String,

    @SerializedName("data")
    val data: List<Mahasiswa>
)

data class Mahasiswa(
    @SerializedName("id")
    val id: String,

    @SerializedName("nim")
    val nim: String,

    @SerializedName("nama")
    val nama: String,

    @SerializedName("jurusan")
    val jurusan: String
)

data class MahasiswaDetailResponse(
    @SerializedName("status")
    val status: Boolean,

    @SerializedName("message")
    val message: String? = null,

    @SerializedName("data")
    val data: Mahasiswa? = null
)