package com.mobile2.exercicio3

import android.app.Fragment
import android.os.Bundle
import android.view.MenuItem
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.fragment.app.FragmentManager
import com.google.android.material.navigation.NavigationView
import com.mobile2.exercicio3.databinding.ActivityMainBinding
import com.mobile2.exercicio3.fragments.navmenu.CablesFragment
import com.mobile2.exercicio3.fragments.navmenu.ComponentsFragment
import com.mobile2.exercicio3.fragments.navmenu.MonitorsFragment
import com.mobile2.exercicio3.fragments.navmenu.OfficeFragment
import com.mobile2.exercicio3.fragments.navmenu.OthersFragment
import com.mobile2.exercicio3.fragments.navmenu.PeripheralsFragment
import com.mobile2.exercicio3.fragments.navmenu.PrebuiltFragment

class MainActivity : AppCompatActivity(), NavigationView.OnNavigationItemSelectedListener {

    private lateinit var fragmentManager: FragmentManager
    private lateinit var binding: ActivityMainBinding


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        WindowCompat.setDecorFitsSystemWindows(window, false)
        WindowInsetsControllerCompat(window, window.decorView).hide(WindowInsetsCompat.Type.statusBars())

        setSupportActionBar(binding.toolbar)

        val toggle = ActionBarDrawerToggle(this,
            binding.drawerLayout, binding.toolbar,
            R.string.nav_open, R.string.nav_close)
        binding.drawerLayout.addDrawerListener(toggle)
        toggle.syncState()

        binding.navigationDrawer.setNavigationItemSelectedListener(this)

    }

    override fun onNavigationItemSelected(item: MenuItem): Boolean {
        when(item.itemId) {
            R.id.nav_other -> openFragment(OthersFragment())
            R.id.nav_cables -> openFragment(CablesFragment())
            R.id.nav_office -> openFragment(OfficeFragment())
            R.id.nav_components -> openFragment(ComponentsFragment())
            R.id.nav_peripherals -> openFragment(PeripheralsFragment())
            R.id.nav_prebuilt -> openFragment(PrebuiltFragment())

        }
        binding.drawerLayout.closeDrawer(GravityCompat.START)
        return true
    }

    private fun openFragment(fragment: androidx.fragment.app.Fragment) {
        val fragmentTransaction = fragmentManager.beginTransaction()
        fragmentTransaction.commit()
    }
}