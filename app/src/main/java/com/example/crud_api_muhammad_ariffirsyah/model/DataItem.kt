package com.example.crud_api_muhammad_ariffirsyah
import com.google.gson.annotations.SerializedName
import java.io.Serializable

class DataItem : Serializable {
    @field:SerializedName("staff_name")
    val staffName: String? = null

    @field:SerializedName("staff_id")
    val staffId: String? = null

    @field:SerializedName("staff_hp")
    val staffHp: String? = null

    @field:SerializedName("staff_alamat")
    val staffAlamat: String? = null

    // Tambahan Baru
    @field:SerializedName("staff_pekerjaan")
    val staffPekerjaan: String? = null

    @field:SerializedName("staff_hobi")
    val staffHobi: String? = null
}