package com.example.emergencyapp

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView
import kotlin.random.Random

class EmergencyAdapter (val activity: Activity, val emergecies : ArrayList<Emergency>) :
        RecyclerView.Adapter<EmergencyAdapter.MVH>(){
    class MVH (view: View): RecyclerView.ViewHolder(view){
        val parent: CardView =view.findViewById(R.id.parent)
        val image: ImageView =view.findViewById(R.id.image)
        val tv: TextView =view.findViewById(R.id.tv)

    }

    override fun onCreateViewHolder(parent : ViewGroup,ViewType: Int): EmergencyAdapter.MVH {
        val  view= activity.layoutInflater.inflate(R.layout.emergency_list_item,parent,false)
        return MVH(view)
    }



    override fun onBindViewHolder(holder: EmergencyAdapter.MVH, position: Int) {
        holder.image.setImageResource(emergecies[position].pic)
        holder.tv.text = emergecies[position].name

        holder.parent.setOnClickListener {
            val i = Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + emergecies[position].number))
            activity.startActivity(i)
        }

    }

    override fun getItemCount() = emergecies.size
    }


