package com.example.disasterapp

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.disasterapp.databinding.ItemDisasterBinding

typealias onClickDisaster = (Disaster) -> Unit

//class untuk mengatur tampilan data dari activity ke UI
//ubah DisasterAdapter untuk menerima parameter listDisaster
class DisasterAdapter(private val listDisaster: List<Disaster>,
    private val onClickDisaster: onClickDisaster):
    RecyclerView.Adapter<DisasterAdapter.ItemDisasterViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ItemDisasterViewHolder {
        val binding = ItemDisasterBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false)
        return ItemDisasterViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: ItemDisasterViewHolder,
        position: Int
    ) {
        holder.bind(listDisaster[position])
    }

    override fun getItemCount(): Int {
        return listDisaster.count()
    }

    inner class ItemDisasterViewHolder(private val binding: ItemDisasterBinding) :
        RecyclerView.ViewHolder(binding.root) {

            //datanya mau ditampilkan dimana
            fun bind(data: Disaster){
                with(binding){
                    txtDisasterName.setText(data.name)
                    txtDisasterType.setText(data.type)
                    txtDisasterLoc.setText(data.location)
                    itemView.setOnClickListener{
                        onClickDisaster(data)
                    }
                }
            }
    }


}