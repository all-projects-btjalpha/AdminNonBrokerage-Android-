package com.websinfotech.nonbrokerageadmin.newfragment

import android.graphics.Color
import android.graphics.Typeface
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.github.mikephil.charting.data.PieData
import com.github.mikephil.charting.data.PieDataSet
import com.github.mikephil.charting.data.PieEntry
import com.github.mikephil.charting.formatter.PercentFormatter
import com.github.mikephil.charting.utils.MPPointF
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator
import com.websinfotech.nonbrokerageadmin.Adapter.MyPagerAdapter
import com.websinfotech.nonbrokerageadmin.Adapter.MyPagerCustomerAdapter
import com.websinfotech.nonbrokerageadmin.Base.BaseFragment
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.homepageadmin.HomePageAdminResponse
import com.websinfotech.nonbrokerageadmin.MVVM.ViewModel.MainViewModel
import com.websinfotech.nonbrokerageadmin.R
import com.websinfotech.nonbrokerageadmin.databinding.FragmentCustomerManageBinding
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class CustomerManageFragment : BaseFragment<FragmentCustomerManageBinding>() {

    private val pagerAdapter by lazy {
        MyPagerCustomerAdapter(requireActivity(), onClick = {
            val action =
                CustomerManageFragmentDirections.actionCustomerManageFragmentToUserProfileFragment(it)
            findNavController().navigate(action)
        })
    }


    @Inject
    lateinit var viewModel: MainViewModel
    override fun getFragmentBinding(
        inflater: LayoutInflater,
        container: ViewGroup?,
    ): FragmentCustomerManageBinding = FragmentCustomerManageBinding.inflate(layoutInflater)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)


        loadTabLayoutWithFragments()


        viewModel.adminHomePage()
        viewModel.adminHomePageLiveData.observe(viewLifecycleOwner) {
            if (it.status == "success") {
                binding.tvRemoveProveCount.text = it.inactive_user_count.toString()
                binding.totalPropertyCount.text = it.active_user_count.toString()
                binding.totalUserCount.text = it.total_user_count.toString()

               // piechartCode(it)
//
            }
        }
    }

    private fun loadTabLayoutWithFragments() {
        // Set the initial fragment
        replaceFragment(ActiveUserFragment(activeUserClick = {}))

        // Set up TabLayout
        binding.tabLayout.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {
            override fun onTabSelected(tab: TabLayout.Tab?) {
                tab?.view?.setBackgroundResource(R.drawable.selected_toggle_option)
                when (tab?.position) {
                    0 -> replaceFragment(ActiveUserFragment(activeUserClick = {}))
                    1 -> replaceFragment(InActiveUserFragment(inActiveUser = {}))
                }
            }

            override fun onTabUnselected(tab: TabLayout.Tab?) {
                tab?.view?.setBackgroundResource(R.drawable.default_selected_tab)
            }

            override fun onTabReselected(tab: TabLayout.Tab?) {
                // Optional: Handle reselection if needed
            }
        })
    }

    // Function to replace fragments
    private fun replaceFragment(fragment: Fragment) {
        childFragmentManager.beginTransaction()
            .replace(R.id.view_pager, fragment)
            .commit()
    }




//    private fun piechartCode(homePageAdminResponse: HomePageAdminResponse) {
//        binding.pieChart.apply {
//            // Enable percent values and center text
//            setUsePercentValues(true)
//            setDrawHoleEnabled(true)
//            setDrawCenterText(true)
//
//            setCenterText("Total User\n" + homePageAdminResponse.total_user_count.toString())
//            setCenterTextSize(20f) // Set the text size
//            setCenterTextColor(Color.BLACK) // Set the text color
//            setCenterTextTypeface(Typeface.DEFAULT_BOLD)
//            // Customize appearance
//            setExtraOffsets(5f, 10f, 5f, 5f)
//            setDragDecelerationFrictionCoef(0.95f)
//            setHoleColor(Color.WHITE)
//            setTransparentCircleColor(Color.WHITE)
//            setTransparentCircleAlpha(110)
//            setHoleRadius(90f) // Adjust this value to control how much of the circle is visible
//            setTransparentCircleRadius(20f)
//            setRotationEnabled(true)
//            setHighlightPerTapEnabled(true)
//
//            // Rotate the chart to only show the semi-circle
//            setRotationAngle(270f) // Rotates the chart so the semi-circle is on top
//
//            // Disable legend and entry labels
//            legend.isEnabled = false
//            setEntryLabelColor(Color.WHITE)
//            setEntryLabelTextSize(12f)
//
//            // Prepare the data entries
//            val entries: ArrayList<PieEntry> = ArrayList()
//            entries.add(PieEntry(90f, ""))
//            entries.add(PieEntry(0f, ""))
//            entries.add(PieEntry(10f, ""))
//
//            // Create and customize the data set
//            val dataSet = PieDataSet(entries, "Labels")
//            dataSet.setDrawIcons(false)
//            dataSet.sliceSpace = 3f
//            dataSet.iconsOffset = MPPointF(0f, 40f)
//            dataSet.selectionShift = 5f
//
//            // Set the colors for the slices
//            val colors: ArrayList<Int> = ArrayList()
//            colors.add(resources.getColor(R.color.green))
//            colors.add(resources.getColor(R.color.green))
//            colors.add(resources.getColor(R.color.grayRealEstate))
//            dataSet.colors = colors
//
//            // Create and set the data
//            val data = PieData(dataSet)
//            data.setValueFormatter(PercentFormatter())
//            data.setValueTextSize(15f)
//            data.setValueTypeface(Typeface.DEFAULT_BOLD)
//            data.setValueTextColor(Color.WHITE)
//            setData(data)
//
//            // Undo all highlights
//            highlightValues(null)
//
//            // Refresh the chart
//            invalidate()
//
//        }
//    }

}