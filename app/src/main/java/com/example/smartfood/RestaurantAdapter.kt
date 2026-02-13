package com.example.smartfood

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class RestaurantsAdapter(
    private val restaurants: List<Restaurant>,
    private val onClick: (Restaurant) -> Unit
) : RecyclerView.Adapter<RestaurantsAdapter.VH>() {

    class VH(view: View) : RecyclerView.ViewHolder(view) {
        val img: ImageView = view.findViewById(R.id.imgRestaurant)
        val name: TextView = view.findViewById(R.id.tvRestaurantName)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val v = LayoutInflater.from(parent.context)
            .inflate(R.layout.restaurant_vertical_item_v2, parent, false)
        return VH(v)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val r = restaurants[position]
        holder.name.text = r.name
        holder.img.setImageResource(r.image)

        holder.itemView.setOnClickListener {
            onClick(r)
        }
    }

    override fun getItemCount(): Int = restaurants.size
}


