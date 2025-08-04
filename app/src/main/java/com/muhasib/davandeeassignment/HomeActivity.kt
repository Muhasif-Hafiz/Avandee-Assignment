package com.muhasib.davandeeassignment

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import com.muhasib.davandeeassignment.databinding.ActivityHomeBinding
import com.muhasib.davandeeassignment.fragments.AttendanceFragment
import com.muhasib.davandeeassignment.fragments.EditProfileFragment
import com.muhasib.davandeeassignment.fragments.HomeFragment
import com.muhasib.davandeeassignment.fragments.ProfileFragment

class HomeActivity : AppCompatActivity() {
    lateinit var binding: ActivityHomeBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        if (savedInstanceState == null) {
            replaceFragment(HomeFragment())
            binding.bottomNavigation.selectedItemId = R.id.nav_home
        }

        setupBottomNavigation()
    }
    private fun setupBottomNavigation() {
        binding.bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    replaceFragment(HomeFragment())
                    true
                }
                R.id.nav_attendance -> {
                    replaceFragment(AttendanceFragment())
                    true
                }
                R.id.nav_tracking -> {
                   // replaceFragment(TrackingFragment())
                    Toast.makeText(this, " Coming soon..", Toast.LENGTH_SHORT).show()

                    true
                }
                R.id.nav_report -> {
                   // replaceFragment(ReportFragment())
                    Toast.makeText(this, " Coming soon..", Toast.LENGTH_SHORT).show()
                    true
                }
                R.id.nav_profile -> {
                    replaceFragment(ProfileFragment())
                    true
                }
                else -> false
            }
        }
    }

    private fun replaceFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()
    }

    override fun onBackPressed() {
        supportFragmentManager.addOnBackStackChangedListener {
            val currentFragment = supportFragmentManager.findFragmentById(R.id.fragment_container)
            if (currentFragment is EditProfileFragment) {
                binding.bottomNavigationCard.visibility = View.GONE
            } else {
                binding.bottomNavigationCard.visibility = View.VISIBLE
            }
        }

        super.onBackPressed()
    }
}