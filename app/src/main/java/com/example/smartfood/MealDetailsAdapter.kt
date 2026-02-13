package com.example.smartfood

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView


class MealDetailsAdapter(
    private val meals: List<Meal>,
    private val onAdd: (Meal) -> Unit
) : RecyclerView.Adapter<MealDetailsAdapter.VH>() {

    class VH(view: View) : RecyclerView.ViewHolder(view) {
        val img: ImageView = view.findViewById(R.id.imgMeal)
        val name: TextView = view.findViewById(R.id.tvMealName)
        val info: TextView = view.findViewById(R.id.tvMealInfo)
        val price: TextView = view.findViewById(R.id.tvMealPrice)
        val btnAdd: TextView = view.findViewById(R.id.btnAdd)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val v = LayoutInflater.from(parent.context)
            .inflate(R.layout.meal_detail_item, parent, false)
        return VH(v)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val m = meals[position]

        holder.name.text = m.name
        holder.price.text = m.price
        holder.img.setImageResource(m.image)
        holder.info.text = "⭐ ${m.rating}   ⏱ ${m.time}"

        holder.itemView.setOnClickListener {
            val context = holder.itemView.context
            val intent = Intent(context, MealDetailsActivity::class.java)
            intent.putExtra("meal", m)
            context.startActivity(intent)
        }
    }


    override fun getItemCount(): Int = meals.size
}
