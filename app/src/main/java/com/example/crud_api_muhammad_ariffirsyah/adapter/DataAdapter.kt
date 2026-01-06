package com.example.crud_api_muhammad_ariffirsyah

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.crud_api_muhammad_ariffirsyah.databinding.ItemDataBinding

//
class DataAdapter(val data: List<DataItem>?, private val click: onClickItem) :
    RecyclerView.Adapter<DataAdapter.MyHolder>() {

    // Perbaikan: Binding dipindahkan ke constructor ViewHolder, bukan di class Adapter
    inner class MyHolder(val binding: ItemDataBinding) : RecyclerView.ViewHolder(binding.root) {
        // Di dalam class MyHolder -> fun onBind
        fun onBind(get: DataItem?) {
            binding.tvName.text = get?.staffName
            binding.tvPhone.text = get?.staffHp
            binding.tvAddress.text = get?.staffAlamat
            // Tambahan
            binding.tvPekerjaan.text = get?.staffPekerjaan
            binding.tvHobi.text = get?.staffHobi
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyHolder {
        val binding = ItemDataBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return MyHolder(binding)
    }

    override fun getItemCount() = data?.size ?: 0

    override fun onBindViewHolder(holder: MyHolder, position: Int) {
        holder.onBind(data?.get(position))

        // Klik Tombol EDIT (Menggunakan interface 'clicked')
        // Pastikan ID di xml adalah btnEdit
        holder.binding.btnEdit.setOnClickListener {
            click.clicked(data?.get(position))
        }

        // Klik Tombol HAPUS
        holder.binding.btnHapus.setOnClickListener {
            click.delete(data?.get(position))
        }

        // Klik pada item list (Opsional, jika ingin klik card juga untuk edit)
        holder.itemView.setOnClickListener {
            click.clicked(data?.get(position))
        }
    }

    interface onClickItem {
        fun clicked(item: DataItem?)
        fun delete(item: DataItem?)
    }
}