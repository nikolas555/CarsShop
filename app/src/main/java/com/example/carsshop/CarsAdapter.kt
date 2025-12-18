package com.example.carsshop


import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class CarsAdapter(
    private val cars: List<Car>,
    private val onItemClick: (Car) -> Unit
) : RecyclerView.Adapter<CarsAdapter.CarViewHolder>() {

    inner class CarViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val brand: TextView = itemView.findViewById(R.id.carBrand)
        val model: TextView = itemView.findViewById(R.id.carModel)
        val carPrice: TextView = itemView.findViewById(R.id.carPrice)
        val carYear: TextView = itemView.findViewById(R.id.carYear)
        val carImage: ImageView = itemView.findViewById(R.id.carImage)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CarViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.car_item, parent, false)
        return CarViewHolder(view)
    }

    override fun onBindViewHolder(holder: CarViewHolder, position: Int) {
        val car = cars[position]

        holder.brand.text = car.brand
        holder.model.text = car.model
        holder.carYear.text = car.year?.toString() ?: "N/A"
        holder.carPrice.text = car.price?.let { "$$it" } ?: "N/A"

        Glide.with(holder.itemView.context)
            .load(car.imageUrl)
            .placeholder(android.R.drawable.progress_indeterminate_horizontal)
            .error(android.R.drawable.stat_notify_error)
            .into(holder.carImage)

        holder.itemView.setOnClickListener {
            onItemClick(car)
        }
    }

    override fun getItemCount(): Int = cars.size
}
