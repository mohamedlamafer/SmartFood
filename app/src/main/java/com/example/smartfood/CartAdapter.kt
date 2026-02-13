package com.example.smartfood

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class CartAdapter(
    private val onPlus: (Meal) -> Unit,
    private val onMinus: (Meal) -> Unit
) : RecyclerView.Adapter<CartAdapter.VH>() {

    private var items: List<CartItem> = emptyList()

    fun submit(newItems: List<CartItem>) {
        items = newItems
        notifyDataSetChanged()
    }

    class VH(view: View) : RecyclerView.ViewHolder(view) {
        val img: ImageView = view.findViewById(R.id.img)
        val name: TextView = view.findViewById(R.id.tvName)
        val price: TextView = view.findViewById(R.id.tvPrice)
        val qty: TextView = view.findViewById(R.id.tvQty)
        val plus: TextView = view.findViewById(R.id.btnPlus)
        val minus: TextView = view.findViewById(R.id.btnMinus)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val v = LayoutInflater.from(parent.context)
            .inflate(R.layout.cart_item, parent, false)
        return VH(v)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = items[position]
        holder.img.setImageResource(item.meal.image)
        holder.name.text = "${item.meal.name} (${item.meal.restaurant})"
        holder.price.text = item.meal.price
        holder.qty.text = item.quantity.toString()

        holder.plus.setOnClickListener { onPlus(item.meal) }
        holder.minus.setOnClickListener { onMinus(item.meal) }
    }

    override fun getItemCount(): Int = items.size
}
