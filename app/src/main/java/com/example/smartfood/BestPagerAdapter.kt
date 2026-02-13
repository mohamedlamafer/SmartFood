package com.example.smartfood
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
class BestPagerAdapter(
    private val items: List<BestItem>
) : RecyclerView.Adapter<BestPagerAdapter.ViewHolder>() {
    data class BestItem(
        val image: Int,
        val title: String,
        val desc: String,
        val rating: Double,
        val time: String
    )
    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val imgFood: ImageView = view.findViewById(R.id.imgFood)
        val tvTitle: TextView = view.findViewById(R.id.tvTitle)
        val tvDesc: TextView = view.findViewById(R.id.tvDesc)
        val tvRating: TextView = view.findViewById(R.id.tvRating)
        val tvTime: TextView = view.findViewById(R.id.tvTime)
        val btnAdd: Button = view.findViewById(R.id.btnAdd)
    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.best_item, parent, false)
        return ViewHolder(view)
    }
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = items[position]
        holder.imgFood.setImageResource(item.image)
        holder.tvTitle.text = item.title
        holder.tvDesc.text = item.desc
        holder.tvRating.text = item.rating.toString()
        holder.tvTime.text = item.time
        holder.btnAdd.setOnClickListener {
        }
    }
    override fun getItemCount(): Int = items.size
}