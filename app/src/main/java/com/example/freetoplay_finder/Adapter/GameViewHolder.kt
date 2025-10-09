package com.example.freetoplay_finder.Adapter

import android.view.View
import androidx.recyclerview.widget.RecyclerView
import com.example.freetoplay_finder.data.Games
import com.example.freetoplay_finder.databinding.ItemGameBinding
import com.squareup.picasso.Picasso

class GameViewHolder(val binding: ItemGameBinding) : RecyclerView.ViewHolder(binding.root) {

    fun render(game: Games){
        binding.nameTextView.text = game.title
        Picasso.get().load(game.thumbnail).into(binding.thumbNailImageView)
        binding.shortDescriptionTextView.text = game.shortDescription
        binding.genreTextView.text = game.genre

    }
}