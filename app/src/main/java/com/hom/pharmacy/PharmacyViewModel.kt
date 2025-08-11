package com.hom.pharmacy

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.net.URL

class PharmacyViewModel : ViewModel() {
    private var pharmInfo: PharmacyInfo? = null

    companion object {
        val pharmUrl_5K = "http://delexons.ddns.net:81/pharmacies/info.json"
        val pharmUrl_132 = "http://delexons.ddns.net:81/pharmacies/info_132.json"
    }

    object PharmacyDataHolder {
        var pharmacyData: PharmacyInfo? = null
        var filterData: Feature? = null
    }

    val getPharmInfo = MutableLiveData<PharmacyInfo>()
    fun vmLoadPharmacy() {
        CoroutineScope(Dispatchers.IO).launch {
            val json = URL(pharmUrl_132).readText()
            pharmInfo = Gson().fromJson(json, PharmacyInfo::class.java)
            getPharmInfo.postValue(pharmInfo!!)
            PharmacyDataHolder.pharmacyData = pharmInfo
            vmUpdataCounty()
        }
    }

    var getAllCounty = MutableLiveData<List<String>>()
    var allCounty = mutableListOf<String>()
    fun vmUpdataCounty() {
        pharmInfo?.also { pharm ->
            val data = pharm.features.groupBy { it.properties.county }
            data.forEach {
                allCounty.add(it.key)
            }
            getAllCounty.postValue(allCounty)
        }
    }

    var getAllTown = MutableLiveData<List<String>>()
    var allTown = mutableListOf<String>()
    fun vmUpdataTown(currentCounty: String) {
        pharmInfo?.also { pharm ->
            val data = pharm.features.filter { it.properties.county == currentCounty }
            allTown.clear()
            data.forEach {
                allTown.add(it.properties.town)
            }
            allTown = allTown.distinct().toMutableList()
            getAllTown.postValue(allTown)
        }
    }

}









