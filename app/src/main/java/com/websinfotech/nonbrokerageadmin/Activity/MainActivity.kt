package com.websinfotech.nonbrokerageadmin.Activity

import android.os.Build
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.view.WindowManager
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.fragment.app.Fragment
import androidx.navigation.findNavController
import androidx.navigation.fragment.NavHostFragment
import com.google.firebase.FirebaseApp
import com.websinfotech.nonbrokerageadmin.Base.AndroidBug5497Workaround
import com.websinfotech.nonbrokerageadmin.MVVM.ViewModel.MainViewModel
import com.websinfotech.nonbrokerageadmin.R
import com.websinfotech.nonbrokerageadmin.databinding.ActivityMainBinding
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    @Inject
    lateinit var viewModel: MainViewModel

    @RequiresApi(Build.VERSION_CODES.P)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        fullScreen()
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        AndroidBug5497Workaround(this).addListener()


        val navHost =
            supportFragmentManager.findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        val navController = navHost.navController

        navController.addOnDestinationChangedListener { _, destination, _ ->
            when (destination.id) {
                R.id.homeFragment -> {
                    binding.llbottomnav.visibility = View.VISIBLE
                }
                R.id.searchFragment -> {
                    binding.llbottomnav.visibility = View.VISIBLE
                }

                R.id.searchUserFragment -> {
                    binding.llbottomnav.visibility = View.VISIBLE
                }
                R.id.allUserChatListFragment ->{
                    binding.llbottomnav.visibility = View.VISIBLE
                }
                else -> {
                    binding.llbottomnav.visibility = View.GONE

                }
            }
        }

        initClickListeners()

    }

    // Helper method to navigate between fragments
    private fun navigateToFragment(fragmentId: Int) {
        val navController = findNavController(R.id.nav_host_fragment)
        if (navController.currentDestination?.id != fragmentId) {
            navController.navigate(fragmentId)
        }
    }

    private fun initClickListeners() {
        binding.homeIcon.setOnClickListener {
            navigateToFragment(R.id.customerManageFragment)
        }
        binding.searchIcon.setOnClickListener {
            navigateToFragment(R.id.searchFragment)
        }
//        binding.favoriteIcon.setOnClickListener {
//            navigateToFragment(R.id.favoriteFragment)
//        }
        binding.profileIcon.setOnClickListener {
            navigateToFragment(R.id.searchUserFragment)
        }
        binding.chatIcon.setOnClickListener {
            navigateToFragment(R.id.allUserChatListFragment)
        }
    }

    @RequiresApi(Build.VERSION_CODES.P)
    fun fullScreen() {
        window.attributes.layoutInDisplayCutoutMode =
            WindowManager.LayoutParams.LAYOUT_IN_DISPLAY_CUTOUT_MODE_SHORT_EDGES
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            window.setDecorFitsSystemWindows(false)
        }
        val windowInsetsController = WindowCompat.getInsetsController(window, window.decorView)
        windowInsetsController.systemBarsBehavior =
            WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
        window.decorView.setOnApplyWindowInsetsListener { view, windowInsets ->
            windowInsetsController.hide(WindowInsetsCompat.Type.statusBars())
            view.onApplyWindowInsets(windowInsets)
        }
    }
}