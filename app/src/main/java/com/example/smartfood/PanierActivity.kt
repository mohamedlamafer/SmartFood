package com.example.smartfood

import android.content.Intent
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.bottomnavigation.BottomNavigationView
import android.graphics.drawable.Drawable
import androidx.core.content.ContextCompat
import androidx.appcompat.app.AppCompatDelegate
class PanierActivity : AppCompatActivity() {
    private lateinit var tvTotal: TextView
    private lateinit var adapter: CartAdapter
    private lateinit var rv: RecyclerView
    override fun onCreate(savedInstanceState: Bundle?) {
        AppCompatDelegate.setDefaultNightMode(
            if (ThemePrefs.isDark(this)) AppCompatDelegate.MODE_NIGHT_YES
            else AppCompatDelegate.MODE_NIGHT_NO
        )
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_panier)
        tvTotal = findViewById(R.id.tvTotal)
        rv = findViewById(R.id.rvCart)
        rv.layoutManager = LinearLayoutManager(this)
        adapter = CartAdapter(
            onPlus = {
                CartManager.increase(it)
                refresh()
            },
            onMinus = {
                CartManager.decrease(it)
                refresh()
            }
        )
        rv.adapter = adapter
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNav)
        bottomNav.selectedItemId = R.id.nav_cart
        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    startActivity(Intent(this, MainActivity::class.java))
                    true
                }
                R.id.nav_restaurants -> {
                    startActivity(Intent(this, RestaurantsActivity::class.java))
                    true
                }
                R.id.nav_cart -> true
                R.id.nav_settings -> {
                    startActivity(Intent(this, SettingsActivity::class.java))
                    true
                }
                else -> false
            }
        }
        val deleteIcon: Drawable? =
            ContextCompat.getDrawable(this@PanierActivity, android.R.drawable.ic_menu_delete)
        val swipeHandler = object : ItemTouchHelper.SimpleCallback(
            0,
            ItemTouchHelper.LEFT or ItemTouchHelper.RIGHT
        ) {
            private val paint = Paint().apply {
                color = Color.RED
            }
            override fun onMove(
                recyclerView: RecyclerView,
                viewHolder: RecyclerView.ViewHolder,
                target: RecyclerView.ViewHolder
            ): Boolean = false
            override fun onSwiped(viewHolder: RecyclerView.ViewHolder, direction: Int) {
                val position = viewHolder.adapterPosition
                val item = CartManager.getItems()[position]
                CartManager.remove(item.meal)
                refresh()
                Toast.makeText(
                    this@PanierActivity,
                    "${item.meal.name} removed from cart",
                    Toast.LENGTH_SHORT
                ).show()
            }
            override fun onChildDraw(
                c: Canvas,
                recyclerView: RecyclerView,
                viewHolder: RecyclerView.ViewHolder,
                dX: Float,
                dY: Float,
                actionState: Int,
                isCurrentlyActive: Boolean
            ) {
                val itemView = viewHolder.itemView
                if (dX != 0f) {
                    val left = if (dX > 0) itemView.left.toFloat() else itemView.right + dX
                    val right = if (dX > 0) itemView.left + dX else itemView.right.toFloat()
                    c.drawRect(
                        left,
                        itemView.top.toFloat(),
                        right,
                        itemView.bottom.toFloat(),
                        paint
                    )
                    deleteIcon?.let { icon ->
                        val iconSize = 64
                        val iconTop = itemView.top + (itemView.height - iconSize) / 2
                        val iconBottom = iconTop + iconSize
                        val iconLeft: Int
                        val iconRight: Int
                        if (dX > 0) {
                            iconLeft = itemView.left + 32
                            iconRight = iconLeft + iconSize
                        } else {
                            iconRight = itemView.right - 32
                            iconLeft = iconRight - iconSize
                        }
                        icon.setBounds(iconLeft, iconTop, iconRight, iconBottom)
                        icon.draw(c)
                    }
                }
                super.onChildDraw(
                    c, recyclerView, viewHolder,
                    dX, dY, actionState, isCurrentlyActive
                )
            }
        }
        ItemTouchHelper(swipeHandler).attachToRecyclerView(rv)
        findViewById<Button>(R.id.btnCheckout).setOnClickListener {
            CartManager.clear()
            refresh()
            Toast.makeText(this, "Order placed successfully", Toast.LENGTH_SHORT).show()
        }
        refresh()
    }
    override fun onResume() {
        super.onResume()
        refresh()
    }
    private fun refresh() {
        adapter.submit(CartManager.getItems())
        tvTotal.text = "Total: $%.2f".format(CartManager.getTotal())
    }
}