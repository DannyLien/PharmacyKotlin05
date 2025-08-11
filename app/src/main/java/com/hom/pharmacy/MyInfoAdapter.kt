package com.hom.pharmacy

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.model.Marker
import com.hom.pharmacy.databinding.RowInfoWindowBinding

class MyInfoAdapter(val context: Context) : GoogleMap.InfoWindowAdapter {
    override fun getInfoContents(marker: Marker): View? {
        var binding = RowInfoWindowBinding.inflate(
            context.getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater
        )
        val mask = marker.snippet.toString().split(",")
        binding.tvInfoName.setText(marker.title)
        binding.tvInfoAdult.setText(mask.get(0))
        binding.tvInfoChild.setText(mask.get(1))
        return binding.root
    }

    override fun getInfoWindow(p0: Marker): View? {
        return null
    }


}
