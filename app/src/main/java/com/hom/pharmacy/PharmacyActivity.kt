package com.hom.pharmacy

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.hom.pharmacy.databinding.ActivityPharmacyBinding

class PharmacyActivity : AppCompatActivity() {
    private lateinit var tvPharmAddress: TextView
    private lateinit var tvPharmPhone: TextView
    private lateinit var tvPharmChild: TextView
    private lateinit var tvPharmAdult: TextView
    private lateinit var tvPharmName: TextView
    private lateinit var binding: ActivityPharmacyBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityPharmacyBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        findViews()
        val pharmacyData = PharmacyViewModel.PharmacyDataHolder.filterData
        pharmacyData?.also {
            tvPharmName.setText(it.properties.name)
            tvPharmAdult.setText(it.properties.mask_adult.toString())
            tvPharmChild.setText(it.properties.mask_child.toString())
            tvPharmPhone.setText(it.properties.phone)
            tvPharmAddress.setText(it.properties.address)
        }
    }

    fun setShowMaps(view: View) {
        Intent(this, MapsActivity::class.java)
            .also { startActivity(it) }
    }

    private fun findViews() {
        tvPharmName = binding.tvPharmName
        tvPharmAdult = binding.tvPharmAdult
        tvPharmChild = binding.tvPharmChild
        tvPharmPhone = binding.tvPharmPhone
        tvPharmAddress = binding.tvPharmAddress
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_pharmacy, menu)
        return super.onCreateOptionsMenu(menu)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        val menuId = item.itemId
        when (menuId) {
            R.id.action_back -> {
                finish()
            }
        }
        return super.onOptionsItemSelected(item)
    }

}





