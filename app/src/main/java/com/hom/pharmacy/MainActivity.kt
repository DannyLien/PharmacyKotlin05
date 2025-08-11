package com.hom.pharmacy

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.AdapterView
import android.widget.AdapterView.OnItemSelectedListener
import android.widget.ArrayAdapter
import android.widget.ProgressBar
import android.widget.Spinner
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.hom.pharmacy.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private val TAG: String? = MainActivity::class.java.simpleName
    private var currentCounty = ""
    private var currentTown: String = ""
    private var pharmacyInfo: PharmacyInfo? = null
    private lateinit var vm: PharmacyViewModel
    private lateinit var progBar: ProgressBar
    private lateinit var spCounty: Spinner
    private lateinit var spTown: Spinner
    private lateinit var recy: RecyclerView
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        findViews()
        PharmacyViewModel.PharmacyDataHolder.filterData = null
        vm = ViewModelProvider(this).get(PharmacyViewModel::class.java)
        vm.vmLoadPharmacy()
        vm.getPharmInfo.observe(this) {
            pharmacyInfo = it
        }
        vm.getAllCounty.observe(this) {
            setSPCounty(it)
        }
        vm.getAllTown.observe(this) {
            setSPTown(it)
            progBar.visibility = View.GONE
        }
    }

    private fun setSPCounty(countyName: List<String>) {
        val spAdapter =
            ArrayAdapter(this, android.R.layout.simple_spinner_item, countyName)
                .apply { setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item) }
        spCounty.adapter = spAdapter
        spCounty.prompt = " Select County "
        spCounty.onItemSelectedListener = object : OnItemSelectedListener {
            override fun onItemSelected(p0: AdapterView<*>?, p1: View?, p2: Int, p3: Long) {
                currentCounty = spCounty.selectedItem.toString()
                vm.vmUpdataTown(currentCounty)
            }

            override fun onNothingSelected(p0: AdapterView<*>?) {
            }
        }
    }

    private fun setSPTown(townName: List<String>) {
        val spAdapter =
            ArrayAdapter<String>(this, android.R.layout.simple_spinner_item, townName)
                .apply { setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item) }
        spTown.adapter = spAdapter
        spTown.prompt = " Select Town "
        spTown.onItemSelectedListener = object : OnItemSelectedListener {
            override fun onItemSelected(p0: AdapterView<*>?, p1: View?, p2: Int, p3: Long) {
                currentTown = spTown.selectedItem.toString()
                setRecyPharmacy()
            }

            override fun onNothingSelected(p0: AdapterView<*>?) {
            }
        }
    }

    private fun setRecyPharmacy() {
        pharmacyInfo?.also { pharm ->
            val data = pharm.features.filter {
                it.properties.county == currentCounty &&
                        it.properties.town == currentTown
            }
            if (!data.isNullOrEmpty()) {
                recy.adapter = PharmacyAdapter(this, data)
            }
        }
    }

    private fun findViews() {
        spCounty = binding.spCounty
        spTown = binding.spTown
        recy = binding.recyPharm
        recy.setHasFixedSize(true)
        recy.layoutManager = GridLayoutManager(this, 1)
        progBar = binding.progBar
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return super.onCreateOptionsMenu(menu)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        val menuId = item.itemId
        when (menuId) {
            R.id.action_maps -> {
                PharmacyViewModel.PharmacyDataHolder.filterData = null
                Intent(this, MapsActivity::class.java)
                    .also { startActivity(it) }
            }

            R.id.action_exit -> {
                finish()
            }
        }
        return super.onOptionsItemSelected(item)
    }

}

