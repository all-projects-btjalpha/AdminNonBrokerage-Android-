package com.websinfotech.nonbrokerageadmin.Activity

import android.os.Build
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.view.WindowManager
import android.widget.ImageView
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
    lateinit var icons: List<Int>

    lateinit var imageViews: List<ImageView>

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
        icons = listOf(
            R.drawable.homebutton2,
            R.drawable.ic_search,
            R.drawable.ic_userss,
            R.drawable.chat_without_back,
            R.drawable.ic_pay

        )


        imageViews = listOf(
            binding.iccHome,
            binding.iccSearch,
            binding.iccAccount,
            binding.chatPay,
            binding.icPayment)


        val navHost =
            supportFragmentManager.findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        val navController = navHost.navController

        navController.addOnDestinationChangedListener { _, destination, _ ->
            when (destination.id) {
                R.id.customerManageFragment -> {
                    binding.llbottomnav.visibility = View.VISIBLE
                    binding.iccHome.setImageResource(R.drawable.homebutton)
                    outlineOthers(R.drawable.homebutton2)

                }
                R.id.searchFragment -> {
                    outlineOthers(R.drawable.ic_search)
                    binding.iccSearch.setImageResource(R.drawable.icc_search_filled)
                    binding.llbottomnav.visibility = View.GONE
                }

                R.id.searchUserFragment -> {
                    binding.llbottomnav.visibility = View.GONE
                    binding.iccAccount.setImageResource(R.drawable.ic_user)
                    outlineOthers(R.drawable.ic_userss)
                }
                R.id.allUserChatListFragment ->{
                    binding.llbottomnav.visibility = View.VISIBLE
                    binding.chatPay.setImageResource(R.drawable.chat_color)
                    outlineOthers(R.drawable.chat_without_back)
                }
                R.id.paymentFragment ->{
                    binding.llbottomnav.visibility = View.VISIBLE
                    binding.icPayment.setImageResource(R.drawable.ic_payment)
                    outlineOthers(R.drawable.ic_pay)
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
        binding.llPayment.setOnClickListener{
            navigateToFragment(R.id.paymentFragment)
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
    private fun outlineOthers(safeIcon: Int) {
        for (i in 0..4) {
            if (icons[i] != safeIcon) {
                imageViews[i].setImageResource(icons[i])

            }else {

            }
        }
    }
}