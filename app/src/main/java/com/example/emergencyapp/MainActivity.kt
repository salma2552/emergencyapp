package com.example.emergencyapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.RecyclerView
import kotlin.random.Random

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val emergencies = arrayListOf<Emergency>()
        //ctrl + p
        emergencies.add(Emergency(R.drawable.child, getString(R.string.child),16000))
        emergencies.add(Emergency(R.drawable.fire, getString(R.string.fire),180))
        emergencies.add(Emergency(R.drawable.police, getString(R.string.police),123))
        emergencies.add(Emergency(R.drawable.ambulance, getString(R.string.ambulance),122))
        emergencies.add(Emergency(R.drawable.internets, getString(R.string.cybercrimes),108))
        emergencies.add(Emergency(R.drawable.water, getString(R.string.water),125))






        val adapter = EmergencyAdapter(this,emergencies)
        val rv : RecyclerView = findViewById(R.id.rv)
        rv.adapter = adapter

    }

    override fun onBackPressed() {
        val exit = ExitDialog()
        exit.isCancelable = false
        exit.show(supportFragmentManager,null)
    }

}