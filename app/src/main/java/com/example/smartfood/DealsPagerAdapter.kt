package com.example.smartfood

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class DealsPagerAdapter(
    private val deals: List<Deal>
) : RecyclerView.Adapter<DealsPagerAdapter.VH>() {

    class VH(view: View) : RecyclerView.ViewHolder(view) {
        val title: TextView = view.findViewById(R.id.tvDealTitle)
        val sub: TextView = view.findViewById(R.id.tvDealSub)
        val tag: TextView = view.findViewById(R.id.tvDealTag)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val v = LayoutInflater.from(parent.context).inflate(R.layout.deal_item, parent, false)
        return VH(v)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val d = deals[position]
        holder.title.text = d.title
        holder.sub.text = d.sub
        holder.tag.text = d.tag
    }

    override fun getItemCount(): Int = deals.size
}
