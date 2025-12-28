package com.yuyan.imemodule.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.yuyan.imemodule.R

data class SalesActionItem(
    val name: String,
    val iconRes: Int,
    val isAddButton: Boolean = false
)

class SalesActionAdapter(
    private val context: Context,
    private val items: List<SalesActionItem>,
    private val onItemClick: (SalesActionItem, Int) -> Unit
) : RecyclerView.Adapter<SalesActionAdapter.ViewHolder>() {

    private val inflater: LayoutInflater = LayoutInflater.from(context)

    inner class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val icon: ImageView = view.findViewById(R.id.iv_sales_icon)
        val name: TextView = view.findViewById(R.id.tv_sales_name)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = inflater.inflate(R.layout.sdk_item_sales_action, parent, false)
        return ViewHolder(view)
    }

    override fun getItemCount(): Int = items.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = items[position]
        holder.name.text = item.name
        holder.icon.setImageResource(item.iconRes)

        if (item.isAddButton) {
            holder.name.setTextColor(ContextCompat.getColor(context, R.color.brand_green))
            holder.icon.drawable?.setTint(ContextCompat.getColor(context, R.color.brand_green))
        } else {
            holder.name.setTextColor(0xFF333333.toInt())
            holder.icon.drawable?.setTint(0xFF666666.toInt())
        }

        holder.itemView.setOnClickListener {
            onItemClick(item, position)
        }
    }
}
