package com.websinfotech.nonbrokerageadmin.MVVM.ApiModel.datewisepayment

data class DateWisePaymentResponse(
    val msg: String,
    val payment_date_history: List<PaymentDateHistory>,
    val status: String
) {
    data class PaymentDateHistory(
        val acc_num: String,
        val agr_img_url: String,
        val beneficiar_pan: String,
        val bhk_type: String,
        val code: Any,
        val country_code: String,
        val date: String,
        val email: Any,
        val id: String,
        val ifsc: String,
        val landlord_name: String,
        val landlord_phone: String,
        val name: String,
        val pay_mode: String,
        val pay_status: String,
        val pay_token: String,
        val pay_type: String,
        val payment_id: String,
        val payment_type: String,
        val phone: String,
        val property_address: String,
        val rent_amt: String,
        val response: Any,
        val status: Any,
        val tenant_pan: String,
        val time: String,
        val trash: String,
        val uid: String,
        val upi_id: String,
        val utr_number: Any
    )
}