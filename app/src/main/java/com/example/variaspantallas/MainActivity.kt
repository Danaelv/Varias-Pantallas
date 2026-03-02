package com.example.variaspantallas

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.ComponentActivity

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btn: Button = findViewById(R.id.button2)
        btn.setOnClickListener {
            val intent : Intent = Intent(this, MenuAdmin::class.java)
            startActivity(intent)
        }
    }
}