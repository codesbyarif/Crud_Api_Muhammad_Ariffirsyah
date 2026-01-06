package com.example.crud_api_muhammad_ariffirsyah

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.crud_api_muhammad_ariffirsyah.databinding.ActivityUpdateAddBinding

@Suppress("SENSELESS_COMPARISON")
class UpdateAddActivity : AppCompatActivity(), CrudView {
    private lateinit var presenter: Presenter2
    private lateinit var binding: ActivityUpdateAddBinding

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityUpdateAddBinding.inflate(layoutInflater)
        setContentView(binding.root)
        presenter = Presenter2(this)

        val itemDataItem = intent.getSerializableExtra("dataItem")

        if (itemDataItem == null) {
            // --- Mode TAMBAH DATA ---
            binding.btnAction.text = "Tambah"
            binding.btnAction.setOnClickListener {
                presenter.addData(
                    binding.etName.text.toString(),
                    binding.etPhone.text.toString(),
                    binding.etAlamat.text.toString(),
                    // Tambahan Parameter Pekerjaan & Hobi
                    binding.etPekerjaan.text.toString(),
                    binding.etHobi.text.toString()
                )
            }
        } else if (itemDataItem != null) {
            // --- Mode UPDATE (EDIT) DATA ---
            binding.btnAction.text = "Update"
            // Casting item agar aman
            val item = itemDataItem as DataItem

            // Set text awal pada EditText agar user bisa melihat data lama
            binding.etName.setText(item.staffName)
            binding.etPhone.setText(item.staffHp)
            binding.etAlamat.setText(item.staffAlamat)
            // Tambahan: Set text Pekerjaan & Hobi
            binding.etPekerjaan.setText(item.staffPekerjaan)
            binding.etHobi.setText(item.staffHobi)

            binding.btnAction.setOnClickListener {
                presenter.updateData(
                    item.staffId ?: "",
                    binding.etName.text.toString(),
                    binding.etPhone.text.toString(),
                    binding.etAlamat.text.toString(),
                    // Tambahan Parameter Pekerjaan & Hobi
                    binding.etPekerjaan.text.toString(),
                    binding.etHobi.text.toString()
                )
            }
        }
    }

    // Fungsi navigasi untuk kembali ke layar utama dan refresh data
    private fun navigateToMain() {
        val intent = Intent(this, MainActivity::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK)
        startActivity(intent)
        finish()
    }

    override fun successAdd(msg: String) {
        Toast.makeText(this, "Berhasil menambah data", Toast.LENGTH_SHORT).show()
        navigateToMain()
    }

    override fun errorAdd(msg: String) {
        Toast.makeText(this, "Gagal menambah data: $msg", Toast.LENGTH_SHORT).show()
    }

    override fun onSuccessUpdate(msg: String) {
        Toast.makeText(this, "Berhasil update data", Toast.LENGTH_SHORT).show()
        navigateToMain()
    }

    override fun onErrorUpdate(msg: String) {
        Toast.makeText(this, "Gagal update data: $msg", Toast.LENGTH_SHORT).show()
    }

    // Implementasi method lain dari interface CrudView (tidak dipakai di activity ini)
    override fun onSuccessGet(data: List<DataItem>?) {}
    override fun onFailedGet(msg: String) {}
    override fun onSuccessDelete(msg: String) {}
    override fun onErrorDelete(msg: String) {}
}