package com.example.crud_api_muhammad_ariffirsyah
import retrofit2.Call
import retrofit2.Response

class Presenter2 (val crudView: UpdateAddActivity) {

    // Add data (Update parameter)
    fun addData(name: String, hp: String, alamat: String, pekerjaan: String, hobi: String) {
        NetworkConfig.getService()
            .addStaff(name, hp, alamat, pekerjaan, hobi)
            .enqueue(object : retrofit2.Callback<ResultStatus> {
                override fun onFailure(call: Call<ResultStatus>, t: Throwable) {
                    crudView.errorAdd(t.localizedMessage)
                }
                override fun onResponse(call: Call<ResultStatus>, response: Response<ResultStatus>) {
                    if (response.isSuccessful && response.body()?.status == 200) {
                        crudView.successAdd(response.body()?.pesan ?: "")
                    } else {
                        crudView.errorAdd(response.body()?.pesan ?: "")
                    }
                }
            })
    }

    // Update Data (Update parameter)
    fun updateData(id: String, name: String, hp: String, alamat: String, pekerjaan: String, hobi: String) {
        NetworkConfig.getService()
            .updateStaff(id, name, hp, alamat, pekerjaan, hobi)
            .enqueue(object : retrofit2.Callback<ResultStatus> {
                override fun onFailure(call: Call<ResultStatus>, t: Throwable) {
                    crudView.onErrorUpdate(t.localizedMessage)
                }
                override fun onResponse(call: Call<ResultStatus>, response: Response<ResultStatus>) {
                    if (response.isSuccessful && response.body()?.status == 200) {
                        crudView.onSuccessUpdate(response.body()?.pesan ?: "")
                    } else {
                        crudView.onErrorUpdate(response.body()?.pesan ?: "")
                    }
                }
            })
    }
}