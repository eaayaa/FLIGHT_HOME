package com.example.flight

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.card.MaterialCardView

class FlightAdapter(
    private val flightList: List<Flight>
) : RecyclerView.Adapter<FlightAdapter.FlightViewHolder>() {

    class FlightViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvAirline: TextView = itemView.findViewById(R.id.tvAirline)
        val tvFromCode: TextView = itemView.findViewById(R.id.tvFromCode)
        val tvFromTime: TextView = itemView.findViewById(R.id.tvFromTime)
        val tvToCode: TextView = itemView.findViewById(R.id.tvToCode)
        val tvToTime: TextView = itemView.findViewById(R.id.tvToTime)
        val tvDuration: TextView = itemView.findViewById(R.id.tvDuration)
        val tvPrice: TextView = itemView.findViewById(R.id.tvPrice)
        val tvCoupon: TextView = itemView.findViewById(R.id.tvCoupon)
        val imgAirline: ImageView = itemView.findViewById(R.id.imgAirline)
        val cardView: MaterialCardView = itemView as MaterialCardView
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FlightViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_flight_result, parent, false)
        return FlightViewHolder(view)
    }

    override fun onBindViewHolder(holder: FlightViewHolder, position: Int) {
        val flight = flightList[position]

        holder.tvAirline.text = flight.airline
        holder.tvFromCode.text = flight.fromCode
        holder.tvFromTime.text = flight.fromTime
        holder.tvToCode.text = flight.toCode
        holder.tvToTime.text = flight.toTime
        holder.tvDuration.text = flight.duration
        holder.tvPrice.text = flight.price
        holder.tvCoupon.text = flight.coupon


        holder.cardView.setOnClickListener {
            holder.cardView.strokeColor =
                holder.itemView.context.getColor(R.color.brand_purple)
        }
    }

    override fun getItemCount(): Int = flightList.size
}
