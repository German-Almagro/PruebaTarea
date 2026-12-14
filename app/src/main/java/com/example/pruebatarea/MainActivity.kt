package com.example.pruebatarea

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.ActionBar
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.isVisible
import androidx.navigation.fragment.NavHostFragment
import com.example.pruebatarea.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?)
    {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)

        /* Manejo del botón en la barra superior */
        val toggle = ActionBarDrawerToggle(
            this, binding.drawerLayout, binding.toolbar,
            R.string.navigation_drawer_open,
            R.string.navigation_drawer_close
        )

        setSupportActionBar(binding.toolbar)

        binding.drawerLayout.addDrawerListener(toggle)
        toggle.syncState()



        val navHostFragment = supportFragmentManager.findFragmentById(R.id.nav_host_fragment)
                as NavHostFragment
        val navController = navHostFragment.navController

        navController.addOnDestinationChangedListener { _, destination, _ ->
            when (destination.id) {
                R.id.listFragment,
                R.id.contactFragment,
                R.id.preferencesFragment -> binding.bottomNavigation.isVisible = true
                else -> binding.bottomNavigation.isVisible = false
            }
        }

        /* BOTTOM NAVIGATION MENU */
        binding.bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.listFragment -> {
                    navController.navigate(R.id.listFragment)
                    true
                }
                R.id.contactFragment -> {
                    navController.navigate(R.id.contactFragment)
                    true
                }
                R.id.preferencesFragment -> {
                    navController.navigate(R.id.preferencesFragment)
                    true
                }
                else -> false
            }
        }
        


    }

    override fun onSupportNavigateUp(): Boolean
    {
        val navHostFragment = supportFragmentManager.findFragmentById(R.id.nav_host_fragment)
                as NavHostFragment

        val navController = navHostFragment.navController

        return navController.navigateUp() || super.onSupportNavigateUp()
    }
}