package com.websinfotech.nonbrokerageadmin.Fragment

import android.graphics.Color
import android.graphics.Typeface
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import com.github.mikephil.charting.charts.BarChart
import com.github.mikephil.charting.data.BarData
import com.github.mikephil.charting.data.BarDataSet
import com.github.mikephil.charting.data.BarEntry
import com.github.mikephil.charting.data.PieData
import com.github.mikephil.charting.data.PieDataSet
import com.github.mikephil.charting.data.PieEntry
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter
import com.github.mikephil.charting.formatter.PercentFormatter
import com.github.mikephil.charting.utils.MPPointF
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator
import com.websinfotech.nonbrokerageadmin.Adapter.MyPagerAdapter
import com.websinfotech.nonbrokerageadmin.Base.BaseFragment
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.homepageadmin.HomePageAdminResponse
import com.websinfotech.nonbrokerageadmin.MVVM.ViewModel.MainViewModel
import com.websinfotech.nonbrokerageadmin.R
import com.websinfotech.nonbrokerageadmin.databinding.FragmentAnalysisBinding
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject


@AndroidEntryPoint
class AnalysisFragment : BaseFragment<FragmentAnalysisBinding>() {

    @Inject
    lateinit var viewModel : MainViewModel

//    lateinit var barChart: BarChart
    lateinit var barData: BarData
    lateinit var barDataSet: BarDataSet
    lateinit var barEntriesList: ArrayList<BarEntry>
     var totalUser =""


    override fun getFragmentBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentAnalysisBinding = FragmentAnalysisBinding.inflate(layoutInflater)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)


        viewModel.adminHomePage()
        viewModel.adminHomePageLiveData.observe(viewLifecycleOwner){
            if (it.status=="success"){

                totalUser = it.total_user_count.toString()

                piechartCode(it)
//                barChart(it)
            }
        }


        binding.viewAll.setOnClickListener {
            findNavController().navigate(R.id.action_analysisFragment_to_explorePropertyFragment)
        }


        FragmentOpens();

    }

    private fun FragmentOpens() {
        val pagerAdapter = MyPagerAdapter(requireActivity())
        binding.viewPager.adapter = pagerAdapter

        TabLayoutMediator(binding.tabLayout, binding.viewPager) { tab, position ->
            when (position) {
                0 -> tab.text = "Approve"
                1 -> tab.text = "DisApprove"

            }
        }.attach()





        binding.tabLayout.addOnTabSelectedListener(object  : TabLayout.OnTabSelectedListener {
            override fun onTabSelected(tab: TabLayout.Tab?) {
                tab?.view?.setBackgroundResource(R.drawable.selected_toggle_option)
            }

            override fun onTabUnselected(tab: TabLayout.Tab?) {
                tab?.view?.setBackgroundResource(R.drawable.default_selected_tab)
            }

            override fun onTabReselected(tab: TabLayout.Tab?) {

                //as per condition
            }
        })
    }


    private fun piechartCode(homePageAdminResponse: HomePageAdminResponse) {
        binding.pieChart.apply {
            // Enable percent values and center text
            setUsePercentValues(true)
            setDrawHoleEnabled(true)
            setDrawCenterText(true)

            setCenterText("Total User\n"+homePageAdminResponse.total_user_count.toString())
            setCenterTextSize(20f) // Set the text size
            setCenterTextColor(Color.BLACK) // Set the text color
            setCenterTextTypeface(Typeface.DEFAULT_BOLD)
            // Customize appearance
            setExtraOffsets(5f, 10f, 5f, 5f)
            setDragDecelerationFrictionCoef(0.95f)
            setHoleColor(Color.WHITE)
            setTransparentCircleColor(Color.WHITE)
            setTransparentCircleAlpha(110)
            setHoleRadius(90f) // Adjust this value to control how much of the circle is visible
            setTransparentCircleRadius(20f)
            setRotationEnabled(true)
            setHighlightPerTapEnabled(true)

            // Rotate the chart to only show the semi-circle
            setRotationAngle(270f) // Rotates the chart so the semi-circle is on top

            // Disable legend and entry labels
            legend.isEnabled = false
            setEntryLabelColor(Color.WHITE)
            setEntryLabelTextSize(12f)

            // Prepare the data entries
            val entries: ArrayList<PieEntry> = ArrayList()
            entries.add(PieEntry(90f, ""))
            entries.add(PieEntry(0f, ""))
            entries.add(PieEntry(10f, ""))

            // Create and customize the data set
            val dataSet = PieDataSet(entries, "Labels")
            dataSet.setDrawIcons(false)
            dataSet.sliceSpace = 3f
            dataSet.iconsOffset = MPPointF(0f, 40f)
            dataSet.selectionShift = 5f

            // Set the colors for the slices
            val colors: ArrayList<Int> = ArrayList()
            colors.add(resources.getColor(R.color.green))
            colors.add(resources.getColor(R.color.green))
            colors.add(resources.getColor(R.color.grayRealEstate))
            dataSet.colors = colors

            // Create and set the data
            val data = PieData(dataSet)
            data.setValueFormatter(PercentFormatter())
            data.setValueTextSize(15f)
            data.setValueTypeface(Typeface.DEFAULT_BOLD)
            data.setValueTextColor(Color.WHITE)
            setData(data)

            // Undo all highlights
            highlightValues(null)

            // Refresh the chart
            invalidate()

        }

    }

}