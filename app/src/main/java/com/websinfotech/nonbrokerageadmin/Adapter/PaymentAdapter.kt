package com.websinfotech.nonbrokerageadmin.Adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView

import com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.paymenthstory.PaymentHistoryShowResponse.PaymentHistory
import com.websinfotech.nonbrokerageadmin.databinding.CustompaymentBinding

class PaymentAdapter : ListAdapter<PaymentHistory, PaymentAdapter.MyViewHolder>(Diff) {
    inner class MyViewHolder(private val binding:CustompaymentBinding ): RecyclerView.ViewHolder(binding.root){
        fun bind(model: PaymentHistory){
            try {
                binding.tvusername.text=model.name.toString()
                binding.tvRentAmmonunt.text = " ₹"+model.rent_amt.toString()
                binding.date.text = model.date.toString()+" "+model.time.toString()
            }catch (e:Exception){

            }

        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PaymentAdapter.MyViewHolder {
        return MyViewHolder(CustompaymentBinding.inflate(LayoutInflater.from(parent.context),parent,false))
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        val payment = getItem(position)
        holder.bind(payment)
    }

    companion object Diff : DiffUtil.ItemCallback<PaymentHistory>() {
        override fun areItemsTheSame(oldItem: PaymentHistory, newItem: PaymentHistory): Boolean {
            return oldItem.id == newItem.id // Assuming PaymentHistory has a unique ID
        }

        override fun areContentsTheSame(oldItem: PaymentHistory, newItem: PaymentHistory): Boolean {
            return oldItem == newItem
        }
    }
}