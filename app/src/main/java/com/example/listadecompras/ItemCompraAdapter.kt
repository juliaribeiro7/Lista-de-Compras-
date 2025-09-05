package com.example.listadecompras

import android.graphics.Paint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.ImageButton
import androidx.recyclerview.widget.RecyclerView

class ItemCompraAdapter(
    private val itens: MutableList<ItemCompra>,
    private val onItemClicked: (ItemCompra) -> Unit,
    private val onDeleteClicked: (ItemCompra) -> Unit
) : RecyclerView.Adapter<ItemCompraAdapter.ItemViewHolder>() {

    class ItemViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val checkBox: CheckBox = itemView.findViewById(R.id.checkBoxItem)
        val deleteButton: ImageButton = itemView.findViewById(R.id.imageButtonDelete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ItemViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_compra, parent, false)
        return ItemViewHolder(view)
    }

    override fun onBindViewHolder(holder: ItemViewHolder, position: Int) {
        val item = itens[position]
        holder.checkBox.text = item.nome
        holder.checkBox.isChecked = item.comprado
        
        // Aplica estilo riscado se o item estiver marcado como comprado
        if (item.comprado) {
            holder.checkBox.paintFlags = holder.checkBox.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
        } else {
            holder.checkBox.paintFlags = holder.checkBox.paintFlags and Paint.STRIKE_THRU_TEXT_FLAG.inv()
        }

        holder.checkBox.setOnClickListener {
            item.comprado = holder.checkBox.isChecked
            onItemClicked(item)
            notifyItemChanged(position)
        }

        holder.deleteButton.setOnClickListener {
            onDeleteClicked(item)
        }
    }

    override fun getItemCount() = itens.size

    fun adicionarItem(item: ItemCompra) {
        itens.add(item)
        notifyItemInserted(itens.size - 1)
    }

    fun removerItem(item: ItemCompra) {
        val position = itens.indexOfFirst { it.id == item.id }
        if (position != -1) {
            itens.removeAt(position)
            notifyItemRemoved(position)
        }
    }
}