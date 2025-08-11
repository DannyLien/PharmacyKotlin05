package com.hom.pharmacy

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.RecyclerView.ViewHolder
import com.hom.pharmacy.databinding.RowPharmViewBinding

class PharmacyAdapter(val context: Context, val pharmData: List<Feature>) :
    RecyclerView.Adapter<PharmacyAdapter.PharmacyInfoViewHolder>() {
    class PharmacyInfoViewHolder(val view: RowPharmViewBinding) : ViewHolder(view.root) {
        val pharmName = view.rowItemName
        val pharmAdult = view.rowItemAdult
        val pharmChild = view.rowItemChild
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PharmacyInfoViewHolder {
        val v = RowPharmViewBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return PharmacyInfoViewHolder(v)
    }

    override fun getItemCount(): Int {
        return pharmData.size
    }

    override fun onBindViewHolder(holder: PharmacyInfoViewHolder, position: Int) {
        val data = pharmData.get(position)
        holder.pharmName.setText(data.properties.name)
        holder.pharmAdult.setText(data.properties.mask_adult.toString())
        holder.pharmChild.setText(data.properties.mask_child.toString())
        holder.itemView.setOnClickListener {
            PharmacyViewModel.PharmacyDataHolder.filterData = data
            Intent(context, PharmacyActivity::class.java)
                .also { context.startActivity(it) }
        }
    }

}






