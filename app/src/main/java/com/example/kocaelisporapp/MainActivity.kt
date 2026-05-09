package com.example.kocaelisporapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.example.kocaelisporapp.databinding.ActivityMainBinding // Senin paket adınla aynı olmalı

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 1. Adımda açtığımız ViewBinding'i çalıştırıyoruz
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Android'in varsayılan üst çubuğunu gizliyoruz ki tasarımımız tam ekran şık dursun
        supportActionBar?.hide()

        // Uygulama ilk açıldığında Ana Sayfa (senin efsane tasarım) ekrana gelsin
        loadFragment(HomeFragment())

        // Alt menüdeki butonlara basıldığında sayfaları değiştiriyoruz
        binding.bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> loadFragment(HomeFragment())
                R.id.nav_fixture -> loadFragment(FixtureFragment())
                R.id.nav_chants -> loadFragment(ChantsFragment())
                R.id.nav_profile -> loadFragment(ProfileFragment())
            }
            true // Tıklamanın başarılı olduğunu sisteme söylüyoruz
        }
    }

    // Seçilen sayfayı ekrandaki boşluğa (FrameLayout) yerleştiren o sihirli fonksiyon
    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()
    }
}