package com.example.gallery

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.ActionBar
import com.google.android.material.bottomnavigation.BottomNavigationView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.navigation.findNavController
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.setupActionBarWithNavController
import androidx.navigation.ui.setupWithNavController
import com.example.gallery.databinding.ActivityMain2Binding
import com.example.gallery.ui.OrderItem
import com.example.gallery.ui.notifications.NotificationsFragment
import com.example.gallery.ui.notifications.NotificationsViewModel
import com.yandex.mapkit.MapKitFactory
class MainActivity2 : AppCompatActivity() {
    private lateinit var binding: ActivityMain2Binding
    private val sharedViewModel: NotificationsViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMain2Binding.inflate(layoutInflater)
        setContentView(binding.root)

        val actionBar = binding.toolbar
        setSupportActionBar(actionBar)
        supportActionBar?.hide()

        val navView: BottomNavigationView = binding.navView
        val navController = findNavController(R.id.nav_host_fragment_activity_main2)

        val appBarConfiguration = AppBarConfiguration(
            setOf(
                R.id.navigation_home, R.id.navigation_dashboard, R.id.navigation_notifications
            )
        )

        setupActionBarWithNavController(navController, appBarConfiguration)
        navView.setupWithNavController(navController)
    }

    fun addItemToCart(item: OrderItem) {
        sharedViewModel.addItem(item)
        binding.navView.selectedItemId = R.id.navigation_notifications
    }
}