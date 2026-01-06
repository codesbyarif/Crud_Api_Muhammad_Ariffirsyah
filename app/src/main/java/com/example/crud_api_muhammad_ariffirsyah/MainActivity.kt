package com.example.crud_api_muhammad_ariffirsyah

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.crud_api_muhammad_ariffirsyah.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity(), CrudView {
    private lateinit var presenter: Presenter
    private lateinit var binding : ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        presenter = Presenter(this)
        presenter.getData()

        binding.btnTambah.setOnClickListener {
            startActivity(Intent(applicationContext, UpdateAddActivity::class.java))
        }
    }

    override fun onResume() {
        super.onResume()
        presenter.getData()
    }

    override fun onSuccessGet(data: List<DataItem>?) {
        Log.d("MainActivity", "Data berhasil dimuat: ${data?.size} items")
        binding.rvCategory.adapter = DataAdapter(data, object : DataAdapter.onClickItem {
            override fun clicked(item: DataItem?) {
                val bundle = Bundle()
                bundle.putSerializable("dataItem", item)
                val intent = Intent(applicationContext, UpdateAddActivity::class.java)
                intent.putExtras(bundle)
                startActivity(intent)
            }

            override fun delete(item: DataItem?) {
                presenter.hapusData(item?.staffId)
            }
        })
    }

    override fun onFailedGet(msg: String) {
        Log.e("MainActivity", "Failed get data: $msg")
        Toast.makeText(this, "Gagal memuat data: $msg", Toast.LENGTH_SHORT).show()
    }

    override fun onSuccessDelete(msg: String) {
        Toast.makeText(this, "Data berhasil dihapus", Toast.LENGTH_SHORT).show()
        presenter.getData()
    }

    override fun onErrorDelete(msg: String) {
        Toast.makeText(this, "Delete Tidak Berhasil: $msg", Toast.LENGTH_SHORT).show()
    }

    override fun successAdd(msg: String) {}
    override fun errorAdd(msg: String) {}
    override fun onSuccessUpdate(msg: String) {}
    override fun onErrorUpdate(msg: String) {}
}