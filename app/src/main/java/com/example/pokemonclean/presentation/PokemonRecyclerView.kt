package com.example.pokemonclean.presentation

import android.content.Context
import android.media.Image
import android.net.Uri
import android.text.Layout
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.pokemonclean.R
import com.example.pokemonclean.domain.dto.Pokemon
import com.squareup.picasso.Picasso
import retrofit2.http.Url

class PokemonRecyclerView(val context: Context, var list :List<Pokemon>) : RecyclerView.Adapter<PokemonRecyclerView.CustomViewHolder>(){

    fun updateList( newList :List<Pokemon>){
        list = newList
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): CustomViewHolder {
       val view = LayoutInflater.from(context).inflate(R.layout.item_pokemon,parent,false)
        return CustomViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: CustomViewHolder,
        position: Int
    ) {
        val item = list[position]
        holder.name.text = item.name
        Picasso.get()
            .load(item.url)
            .into(holder.img)

    }

    override fun getItemCount(): Int {
       return list.size
    }

    class CustomViewHolder(val itemView: View) : RecyclerView.ViewHolder(itemView){
        val name = itemView.findViewById<TextView>(R.id.pokemonName)
        val img = itemView.findViewById<ImageView>(R.id.pokemonImage)
    }
}