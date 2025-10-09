package com.example.freetoplay_finder.Adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.freetoplay_finder.Adapter.GameViewHolder
import com.example.freetoplay_finder.data.Games
import com.example.freetoplay_finder.databinding.ItemGameBinding

class GameAdapter(var items: List<Games>): RecyclerView.Adapter<GameViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): GameViewHolder {
        val layoutInflater = LayoutInflater.from(parent.context)
        val binding = ItemGameBinding.inflate(layoutInflater, parent, false)
        return GameViewHolder(binding)
    }

    override fun onBindViewHolder(holder: GameViewHolder, position: Int) {
        val item = items[position]
        holder.render(item)
    }

    override fun getItemCount(): Int { return items.size }

    fun updateItems(items: List<Games>) {
        this.items = items
        notifyDataSetChanged()
    }


}