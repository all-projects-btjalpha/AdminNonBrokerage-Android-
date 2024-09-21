package com.websinfotech.nonbrokerageadmin

import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.navigation.fragment.NavHostFragment
import com.google.firebase.FirebaseApp
import com.websinfotech.nonbrokerageadmin.MVVM.ViewModel.MainViewModel
import com.websinfotech.nonbrokerageadmin.databinding.ActivityMainBinding
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
//    lateinit var icons: List<Int>
//    lateinit var circles: List<View>
//    lateinit var imageViews: List<ImageView>
//    lateinit var uid : String
    @Inject
    lateinit var viewModel: MainViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

//        icons = listOf(R.drawable.icc_home_outline,
//            R.drawable.ic_search,
//            R.drawable.icc_account,
//            R.drawable.payment_rent_icon
//        )

//        circles = listOf(binding.homeIconCircle,binding.searchIconCircle,binding.profileIconCircle)
//        imageViews = listOf(binding.iccHome,binding.iccSearch,binding.iccAccount)

        FirebaseApp.initializeApp(this)

        val navHost = supportFragmentManager.findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        val navController = navHost.navController

        binding.cardMenu.setOnClickListener {
            binding.drawer.openDrawer(Gravity.LEFT)
        }

        binding.navigationView.setNavigationItemSelectedListener {
            when (it.itemId) {
                R.id.payment_manage -> {
                    if (navController.currentDestination?.id != R.id.paymentFragment) {
                        navController.navigate(R.id.paymentFragment)
                        binding.drawer.closeDrawers()
                    }
                }
                R.id.property_manage -> {
                    if (navController.currentDestination?.id != R.id.analysisFragment) {
                        navController.navigate(R.id.analysisFragment)
                        binding.drawer.closeDrawers()
                    }
                }
                R.id.customer_manage -> {
                    if (navController.currentDestination?.id != R.id.customerManageFragment) {
                        navController.navigate(R.id.customerManageFragment)
                        binding.drawer.closeDrawers()
                    }
                }

                R.id.search ->{
                    if (navController.currentDestination?.id != R.id.searchFragment) {
                        navController.navigate(R.id.searchFragment)
                        binding.drawer.closeDrawers()
                    }
                }
            }
            true
        }




//        viewModel.homePageadmin()
//        viewModel.adminHomePageModelLiveData.observe(this) {
//            try {
//                uid = it.properties[0].uid.toString()
//            }catch (e:Exception){
//
//            }
//
//        }

//        navController.addOnDestinationChangedListener { _, destination, _ ->
//            when (destination.id) {
//                R.id.homeFragment -> {
//                    binding.iccHome.setImageResource(R.drawable.home_filled)
//                    outlineOthers(R.drawable.icc_home_outline)
//                    binding.llbottomnav.visibility = View.VISIBLE
//                }
//                R.id.searchFragment -> {
//                    outlineOthers(R.drawable.ic_search)
//                    binding.iccSearch.setImageResource(R.drawable.icc_search_filled)
//                    binding.llbottomnav.visibility = View.GONE
//                }
//
//                R.id.profileFragment -> {
//                    binding.iccAccount.setImageResource(R.drawable.icc_account_filled)
//                    outlineOthers(R.drawable.icc_account)
//                    binding.llbottomnav.visibility = View.VISIBLE
//                }
////                R.id.featuredRequestListFragment ->{
////                    binding.iccFeature.setImageResource(R.drawable.payment_rent_icon)
////                    outlineOthers(R.drawable.payment_rent_icon)
////                    binding.llbottomnav.visibility= View.VISIBLE
////                }
//
//                else -> {
//                    binding.llbottomnav.visibility = View.GONE
//                }
//            }
//        }

//
//        binding.homeIcon.setOnClickListener {
//            if (navController.currentDestination?.id != R.id.homeFragment) {
//                navController.navigate(R.id.homeFragment)
//            }
//        }
//
//        binding.searchIcon.setOnClickListener {
//            if (navController.currentDestination?.id != R.id.searchFragment) {
//                navController.navigate(R.id.searchFragment)
//            }
//        }


//        binding.featureIcon.setOnClickListener {
//            if (navController.currentDestination?.id!=R.id.featuredRequestListFragment)
//                navController.navigate(R.id.featuredRequestListFragment)
//        }

//        binding.profileIcon.setOnClickListener {
//            if (navController.currentDestination?.id != R.id.profileFragment) {
////                val bundle = Bundle().apply {
////                    putString("id", uid.toString()) // Use the same name as defined in the navigation graph
////                }
////                navController.navigate(R.id.profileFragment,bundle)
//                navController.navigate(R.id.profileFragment)
//            }
//
//        }
    }

//    fun outlineOthers(safeIcon:Int) {
//        for (i in 0..2) {
//            if(icons[i] != safeIcon) {
//                imageViews[i].setImageResource(icons[i])
//                circles[i].visibility = View.GONE
//            }
//            else {
//                circles[i].visibility = View.VISIBLE
//            }
//        }
//    }
}