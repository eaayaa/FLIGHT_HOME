package com.example.flight


data class Flight(
    val airline: String,
    val fromCode: String,
    val fromTime: String,
    val toCode: String,
    val toTime: String,
    val duration: String,
    val price: String,
    val coupon: String
)
