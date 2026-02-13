package com.example.smartfood

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class PopularMealsAdapter(
    private val meals: List<Meal>
) : RecyclerView.Adapter<PopularMealsAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val imgMeal: ImageView = view.findViewById(R.id.imgMeal)
        val tvName: TextView = view.findViewById(R.id.tvMealName)
        val tvPrice: TextView = view.findViewById(R.id.tvMealPrice)
        val tvRating: TextView = view.findViewById(R.id.tvMealRating)
        val tvTime: TextView = view.findViewById(R.id.tvMealTime)
        val btnAdd: Button = view.findViewById(R.id.btnAddMeal)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.meal_item, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val meal = meals[position]

        holder.imgMeal.setImageResource(meal.image)
        holder.tvName.text = meal.name
        holder.tvPrice.text = meal.price
        holder.tvRating.text = "⭐ ${meal.rating}"
        holder.tvTime.text = "⏱ ${meal.time}"

        holder.btnAdd.setOnClickListener {
        }
    }

    override fun getItemCount(): Int = meals.size
}
