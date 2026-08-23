package com.example.mvvmdemo.ui.adapter

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.mvvmdemo.R
import com.example.mvvmdemo.model.Vehicle

class VehicleAdapter(private var vehicles: List<Vehicle>) : RecyclerView.Adapter<VehicleAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val icon: ImageView = view.findViewById(R.id.ivVehicle)
        val title: TextView = view.findViewById(R.id.tvVehicleTitle)
        val status: TextView = view.findViewById(R.id.tvVehicleStatus)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_vehicle, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val vehicle = vehicles[position]
        holder.title.text = vehicle.title
        holder.status.text = vehicle.status
        
        Glide.with(holder.itemView.context)
            .load(vehicle.icon)
            .placeholder(R.mipmap.ic_launcher)
            .into(holder.icon)
    }

    override fun getItemCount() = vehicles.size

    @SuppressLint("NotifyDataSetChanged")
    fun updateData(newVehicles: List<Vehicle>) {
        vehicles = newVehicles
        notifyDataSetChanged()
    }
}
