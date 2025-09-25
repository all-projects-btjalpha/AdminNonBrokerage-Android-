package com.websinfotech.nonbrokerageadmin.newfragment

import android.app.DatePickerDialog
import android.graphics.Color
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CalendarView
import android.widget.Toast
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.github.mikephil.charting.components.XAxis
import com.github.mikephil.charting.data.Entry
import com.github.mikephil.charting.data.LineData
import com.github.mikephil.charting.data.LineDataSet
import com.github.mikephil.charting.utils.ColorTemplate
import com.websinfotech.nonbrokerageadmin.Adapter.PaymentAdapter
import com.websinfotech.nonbrokerageadmin.Adapter.PaymentDateWiseAdapter
import com.websinfotech.nonbrokerageadmin.Base.BaseFragment
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.Model
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.datewisepayment.DatewisePaymentRequest
import com.websinfotech.nonbrokerageadmin.MVVM.ViewModel.MainViewModel
import com.websinfotech.nonbrokerageadmin.R
import com.websinfotech.nonbrokerageadmin.databinding.FragmentPaymentBinding
import dagger.hilt.android.AndroidEntryPoint
import java.util.Calendar
import javax.inject.Inject

@AndroidEntryPoint
class PaymentFragment : BaseFragment<FragmentPaymentBinding>() {
    private lateinit var paymentAdapter: PaymentAdapter
    private lateinit var paymentDateWiseAdapter: PaymentDateWiseAdapter
    @Inject
    lateinit var viewModel : MainViewModel

    lateinit var calendarView: CalendarView
    override fun getFragmentBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentPaymentBinding = FragmentPaymentBinding.inflate(inflater, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.rvpaymentrecyclerDateWise.visibility = View.GONE
        binding.rvpaymentrecycler.visibility = View.VISIBLE
        viewModel.adminHomePage()
        viewModel.adminHomePageLiveData.observe(viewLifecycleOwner){
            if (it.status=="success"){
             try {
                 binding.tvTotalFailedPayment.text = it.failed_payment_count.toString()
                 binding.tvToalSuccessPrice.text = it.total_success_price.toString()
                 binding.tvToatalSuccessPay.text = it.success_payment_count.toString()
             }
             catch (e:Exception){}
//                barChart(it)
            }
            else{
                Toast.makeText(requireContext(), "API Failed", Toast.LENGTH_SHORT).show()
            }
        }


        //selected date
        binding.cardSelectedDate.setOnClickListener {
            showDatePicker();
        }

        //payment history api
        viewModel.paymentHistoryGet()
        viewModel.paymentHistoryGetLiveData.observe(viewLifecycleOwner){
            if (it.status=="success"){
                Log.d("PaymentHistory",it.payment_history.toString())
                paymentAdapter.submitList(it.payment_history)
            }
        }


        paymentAdapter = PaymentAdapter()
        binding.rvpaymentrecycler.apply {
            layoutManager = LinearLayoutManager(requireContext()) // or GridLayoutManager, StaggeredGridLayoutManager as per your need
            adapter = paymentAdapter
        }
        paymentDateWiseAdapter = PaymentDateWiseAdapter()
        binding.rvpaymentrecyclerDateWise.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = paymentDateWiseAdapter
        }

        binding.viewall.setOnClickListener {
            findNavController().navigate(R.id.action_paymentFragment_to_detailHistoryTransactionsFragment)
        }
//        val list= listOf(
//            Model("User 1"),
//            Model("User 2"),
//            Model("User 3"),
//            Model("User 4"),
//            Model("User 5")
//        )
//        paymentAdapter.submitList(list)


        lineChartFun()

    }

    private fun showDatePicker() {
        val calendar = Calendar.getInstance()
        val year = calendar.get(Calendar.YEAR)
        val month = calendar.get(Calendar.MONTH)
        val day = calendar.get(Calendar.DAY_OF_MONTH)

        val datePickerDialog = DatePickerDialog(
            requireContext(),
            { _, selectedYear, selectedMonth, selectedDay ->
                val date = "$selectedYear/${selectedMonth + 1}/$selectedDay" // Month is 0-indexed
                binding.tvSelectedDate.text = date

                viewModel.dateWisePaymentApi(DatewisePaymentRequest(date))
                viewModel.dateWisePaymentApiLiveData.observe(viewLifecycleOwner){
                    if (it.status=="success"){
                        binding.rvpaymentrecyclerDateWise.visibility = View.VISIBLE
                        binding.rvpaymentrecycler.visibility = View.GONE

                        showErrorSnackBar(it.msg,false)
                        paymentDateWiseAdapter.submitList(it.payment_date_history)
                    }
                }

            },
            year, month, day
        )

        datePickerDialog.show()

}

    private fun lineChartFun() {
        val entries = ArrayList<Entry>()
        entries.add(Entry(0f, 10f))
        entries.add(Entry(1f, 15f))
        entries.add(Entry(2f, 25f))
        entries.add(Entry(3f, 20f))
        entries.add(Entry(4f, 30f))
        entries.add(Entry(5f, 18f))
        entries.add(Entry(6f, 25f))

        // Create the dataset and customize it
        val dataSet = LineDataSet(entries, "Earning")
        dataSet.color = Color.BLUE
        dataSet.setDrawFilled(true) // Fill the area below the line
        dataSet.fillColor = ColorTemplate.getHoloBlue()
        dataSet.setDrawValues(false)

// Make the line curved
        dataSet.mode = LineDataSet.Mode.CUBIC_BEZIER
        dataSet.cubicIntensity = 0.2f // Control how "curvy" the line is (0.0f to 1.0f)

// Create LineData and set it to the chart
        val lineData = LineData(dataSet)
        binding.lineChart.data = lineData


        // Customize the chart appearance
        binding.lineChart.description.isEnabled = false // Disable the description
        binding.lineChart.axisRight.isEnabled = false // Disable right Y-axis
        binding.lineChart.xAxis.position = XAxis.XAxisPosition.BOTTOM // Set X-axis to the bottom
        binding.lineChart.xAxis.setDrawGridLines(false) // Disable grid lines for X-axis

        // Customize X and Y axis ranges
        binding.lineChart.axisLeft.axisMinimum = 0f // Minimum value for Y-axis
        binding.lineChart.axisLeft.axisMaximum = 50f // Maximum value for Y-axis

        // Customize X-axis labels
        val xAxis = binding.lineChart.xAxis
        xAxis.valueFormatter = XAxisValueFormatter(arrayOf("29 Aug", "30 Aug", "31 Aug", "1 Sep", "2 Sep", "3 Sep", "4 Sep"))
        xAxis.granularity = 1f

        // Refresh the chart
        binding.lineChart.invalidate()
    }

    // Custom X-axis label formatter
    class XAxisValueFormatter(private val values: Array<String>) : com.github.mikephil.charting.formatter.ValueFormatter() {
        override fun getFormattedValue(value: Float): String {
            return values.getOrNull(value.toInt()) ?: value.toString()
        }

    }
}