package com.example.flight


import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var rvFlights: RecyclerView
    private lateinit var adapter: FlightAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        rvFlights = findViewById(R.id.rvFlights)
        rvFlights.layoutManager = LinearLayoutManager(this)


        val flightList = listOf(
            Flight(
                airline = "Indigo",
                fromCode = "DEL",
                fromTime = "06:30",
                toCode = "BLR",
                toTime = "10:45",
                duration = "04h 15m",
                price = "7,319 MAD",
                coupon = "Use code FLY60 and get 60% cashback"
            ), Flight(
                airline = "Indigo",
                fromCode = "DEL",
                fromTime = "06:30",
                toCode = "BLR",
                toTime = "10:45",
                duration = "04h 15m",
                price = "7,319 MAD",
                coupon = "Use code FLY60 and get 60% cashback"
            ), Flight(
                airline = "Indigo",
                fromCode = "DEL",
                fromTime = "06:30",
                toCode = "BLR",
                toTime = "10:45",
                duration = "04h 15m",
                price = "7,319 MAD",
                coupon = "Use code FLY60 and get 60% cashback"
            ),
            Flight(
                airline = "Air India",
                fromCode = "BOM",
                fromTime = "09:15",
                toCode = "DEL",
                toTime = "12:05",
                duration = "02h 50m",
                price = "8,199 MAD",
                coupon = "Get 20% off with AIR20"
            ),
            Flight(
                airline = "Vistara",
                fromCode = "BLR",
                fromTime = "15:30",
                toCode = "GOI",
                toTime = "16:25",
                duration = "00h 55m",
                price = "5,499 MAD",
                coupon = "Save 10% with VIST10"
            )
        )

        adapter = FlightAdapter(flightList)
        rvFlights.adapter = adapter
    }
}
