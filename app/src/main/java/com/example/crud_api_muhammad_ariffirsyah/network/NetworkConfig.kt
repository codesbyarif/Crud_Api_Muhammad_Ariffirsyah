package com.example.crud_api_muhammad_ariffirsyah
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Call
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.GET
import retrofit2.http.POST

object NetworkConfig {
    fun getInterceptor() : OkHttpClient {
        val logging = HttpLoggingInterceptor()
        logging.level = HttpLoggingInterceptor.Level.BODY
        val okHttpClient = OkHttpClient.Builder()
            .addInterceptor(logging)
            .build()
        return okHttpClient
    }
    //Retrofit
    fun getRetrofit(): Retrofit {
        return Retrofit.Builder()
            .baseUrl("http://192.168.100.6/server_api/")
            .client(getInterceptor())
            .addConverterFactory(GsonConverterFactory.create())  .build()
    }
    fun getService() = getRetrofit().create(StaffService::class.java) }
interface StaffService {
    // Fungsi Create Data (Update parameter)
    @FormUrlEncoded
    @POST("add-staff")
    fun addStaff(
        @Field("name") name: String,
        @Field("hp") hp: String,
        @Field("alamat") alamat: String,
        @Field("pekerjaan") pekerjaan: String, // Baru
        @Field("hobi") hobi: String            // Baru
    ): Call<ResultStatus>

    // Fungsi Get Data (Tetap)
    @GET("get-staff")
    fun getData(): Call<ResultStaff>

    // Fungsi Delete Data (Tetap)
    @FormUrlEncoded
    @POST("delete-staff")
    fun deleteStaff(@Field("id") id: String?): Call<ResultStatus>

    // Fungsi Update Data (Update parameter)
    @FormUrlEncoded
    @POST("update-staff")
    fun updateStaff(
        @Field("id") id: String,
        @Field("name") name: String,
        @Field("hp") hp: String,
        @Field("alamat") alamat: String,
        @Field("pekerjaan") pekerjaan: String, // Baru
        @Field("hobi") hobi: String            // Baru
    ): Call<ResultStatus>
}