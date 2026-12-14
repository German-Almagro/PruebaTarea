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
import android.view.Menu
import android.view.MenuInflater
import android.view.MenuItem
import androidx.activity.viewModels
import androidx.appcompat.widget.SearchView
import androidx.core.view.MenuProvider
import com.example.pruebatarea.viewmodels.ListViewModel
import androidx.drawerlayout.widget.DrawerLayout

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    val viewModel: ListViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?)
    {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)

        setSupportActionBar(binding.toolbar)

        /* Manejo del botón en la barra superior */
        val toggle = ActionBarDrawerToggle(
            this, binding.drawerLayout, binding.toolbar,
            R.string.navigation_drawer_open,
            R.string.navigation_drawer_close
        )


        binding.drawerLayout.addDrawerListener(toggle)
        toggle.syncState()



        val navHostFragment = supportFragmentManager.findFragmentById(R.id.nav_host_fragment)
                as NavHostFragment
        val navController = navHostFragment.navController

        navController.addOnDestinationChangedListener { _, destination, _ ->

            val enPantallaPrincipal = when (destination.id) {
                R.id.listFragment,
                R.id.contactFragment,
                R.id.preferencesFragment -> true
                else -> false
            }

            binding.appBarLayout.isVisible = enPantallaPrincipal
            binding.bottomNavigation.isVisible = enPantallaPrincipal

            binding.floatingActionButton.isVisible = destination.id == R.id.listFragment

            binding.drawerLayout.setDrawerLockMode(
                if (enPantallaPrincipal) DrawerLayout.LOCK_MODE_UNLOCKED
                else DrawerLayout.LOCK_MODE_LOCKED_CLOSED
            )

            invalidateMenu()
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

        /* DRAWER MENU */
        binding.navigationView.setNavigationItemSelectedListener { item ->
            when (item.itemId) {
                R.id.listFragment -> {
                    navController.navigate(R.id.listFragment)
                    binding.drawerLayout.closeDrawers()
                    true
                }
                R.id.contactFragment -> {
                    navController.navigate(R.id.contactFragment)
                    binding.drawerLayout.closeDrawers()
                    true
                }
                R.id.preferencesFragment -> {
                    navController.navigate(R.id.preferencesFragment)
                    binding.drawerLayout.closeDrawers()
                    true
                }
                R.id.logout -> {
                    navController.navigate(R.id.fragment_inicio_sesion4)
                    binding.drawerLayout.closeDrawers()
                    true
                }
                else -> false
            }
        }

        /* TOOLBAR */
        addMenuProvider(object : MenuProvider {

            /* Infla la vista del menú */
            override fun onCreateMenu(menu: Menu, menuInflater: MenuInflater) {
                menuInflater.inflate(R.menu.toolbar, menu)

                val searchItem = menu.findItem(R.id.action_search)
                val searchView = searchItem.actionView as SearchView

                searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
                    override fun onQueryTextSubmit(query: String?): Boolean {
                        return false
                    }

                    override fun onQueryTextChange(newText: String?): Boolean {
                        if (newText != null)
                            viewModel.filterZapatos(newText)

                        return true
                    }
                })
            }

            /* Muestra la lupa y ordenar solo en la lista */
            override fun onPrepareMenu(menu: Menu) {
                val enLista = navController.currentDestination?.id == R.id.listFragment
                menu.findItem(R.id.action_search).isVisible = enLista
                menu.findItem(R.id.action_sort).isVisible = enLista
            }

            /* Gestiona evento onClick */
            override fun onMenuItemSelected(menuItem: MenuItem): Boolean {
                return when (menuItem.itemId) {
                    R.id.action_sort -> {
                        viewModel.sortZapatos()
                        true
                    }
                    else -> false
                }
            }
        })
        


    }

    override fun onSupportNavigateUp(): Boolean
    {
        val navHostFragment = supportFragmentManager.findFragmentById(R.id.nav_host_fragment)
                as NavHostFragment

        val navController = navHostFragment.navController

        return navController.navigateUp() || super.onSupportNavigateUp()
    }
}