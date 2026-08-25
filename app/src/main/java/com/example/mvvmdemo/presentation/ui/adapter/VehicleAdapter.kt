package com.example.mvvmdemo.presentation.ui.adapter

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.mvvmdemo.R
import com.example.mvvmdemo.databinding.ItemVehicleBinding
import com.example.mvvmdemo.domain.model.Vehicle

class VehicleAdapter(private var vehicles: List<Vehicle>) : RecyclerView.Adapter<VehicleAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemVehicleBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemVehicleBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val vehicle = vehicles[position]

        holder.binding.apply {
            tvVehicleTitle.text = vehicle.title
            tvVehicleStatus.text = vehicle.status

            Glide.with(holder.itemView.context)
                .load(vehicle.icon)
                .placeholder(R.mipmap.ic_launcher)
                .into(ivVehicle)
        }
    }

    override fun getItemCount() = vehicles.size

    @SuppressLint("NotifyDataSetChanged")
    fun updateData(newVehicles: List<Vehicle>) {
        vehicles = newVehicles
        notifyDataSetChanged()
    }
}
