package com.example.pruebatarea.recycler

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.pruebatarea.R
import com.example.pruebatarea.databinding.ItemZapatoBinding

class ZapatoAdapter(var items: List<Zapato>) :
    RecyclerView.Adapter<ZapatoAdapter.ZapatoViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ZapatoViewHolder {
        val binding = ItemZapatoBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ZapatoViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ZapatoViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int {
        return items.size
    }

    class ZapatoViewHolder(private val binding: ItemZapatoBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(data: Zapato) {
            binding.itemTitulo.text = data.titulo
            binding.itemDescripcion.text = data.descripcion

            Glide
                .with(binding.root.context)
                .load(data.imagen)
                .into(binding.ImageViewItem)

            if (data.fav)
                binding.fav.setImageResource(R.drawable.ic_fav_true)
            else
                binding.fav.setImageResource(R.drawable.ic_fav_false)

            binding.fav.setOnClickListener {
                if (data.fav)
                    binding.fav.setImageResource(R.drawable.ic_fav_true)
                else
                    binding.fav.setImageResource(R.drawable.ic_fav_false)

                data.fav = !data.fav
            }
        }
    }
}