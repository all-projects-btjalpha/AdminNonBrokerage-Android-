package com.websinfotech.nonbrokerageadmin.Adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.ListAdapter
import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.paymenthstory.PaymentHistoryShowResponse.PaymentHistory

import com.websinfotech.nonbrokerageadmin.databinding.LayoutTransactionDetailHistoryBinding

class DetaiTransactionAdapter : ListAdapter<PaymentHistory, DetaiTransactionAdapter.MyViewHolder>(Diff) {
    inner class MyViewHolder(private val binding: LayoutTransactionDetailHistoryBinding): RecyclerView.ViewHolder(binding.root){
        fun bind(model: PaymentHistory){
            try {
                binding.paymentId.text = "Payment ID: "+model.payment_id.toString()
                binding.upiId.text = "UPI ID: : "+model.upi_id.toString()
                binding.name.text = "Name:  "+model.name.toString()
                binding.number.text = "Phone: "+model.phone.toString()
                binding.landlordName.text = "Landlord Name:  "+model.landlord_name.toString()
                binding.landLordNumber.text = "Landlord Number:  "+model.landlord_phone.toString()
                binding.paymentType.text = "Payment Type:"+model.payment_type.toString()
                binding.status.text = "Status: "+model.status.toString()
                binding.adrress.text = "Property Address: "+model.property_address.toString()

                binding.rentAmount.text = " Rent Amount: ₹"+" "+ model.rent_amt.toString()
                binding.date.text = "Date :"+model.date.toString()
                binding.time.text = "Time :"+model.time.toString()
            }catch (e:Exception){

            }

        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DetaiTransactionAdapter.MyViewHolder {
        return MyViewHolder(LayoutTransactionDetailHistoryBinding.inflate(LayoutInflater.from(parent.context),parent,false))
    }

    override fun onBindViewHolder(holder: DetaiTransactionAdapter.MyViewHolder, position: Int) {
        val review = getItem(position)
        holder.bind(review)
    }
}

       object Diff : DiffUtil.ItemCallback<PaymentHistory>() {
    override fun areItemsTheSame(oldItem: PaymentHistory, newItem: PaymentHistory): Boolean {
        return oldItem == newItem

    }

    override fun areContentsTheSame(oldItem: PaymentHistory, newItem: PaymentHistory): Boolean {
        return oldItem == newItem
    }


}