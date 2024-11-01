package com.websinfotech.nonbrokerageadmin.Base

import java.text.SimpleDateFormat
import java.util.Locale

class DateFormat {

    fun formatDateTime(datetime: String): String {
        return try {
            val inputFormat =
                java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss", java.util.Locale.getDefault())
            val outputFormat =
                java.text.SimpleDateFormat("dd MMM yyyy", java.util.Locale.getDefault())
            val date = inputFormat.parse(datetime)
            outputFormat.format(date ?: java.util.Date())
        } catch (e: Exception) {
            "Invalid date"
        }
    }

    fun formatDate(inputDate: String): String {
        return try {
            // Define the input date format
            val inputFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
            // Define the desired output date format
            val outputFormat = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())

            // Parse the input date
            val date = inputFormat.parse(inputDate)
            // Format the date into the desired format
            outputFormat.format(date ?: java.util.Date())
        } catch (e: Exception) {
            "Invalid date" // Handle the exception
        }
    }
}