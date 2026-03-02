package com.example.variaspantallas

import androidx.activity.ComponentActivity
import android.os.Bundle
import android.content.Intent
import android.widget.Button

class AgendaADMIN : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.admin_agenda)

        val btn: Button = findViewById(R.id.button)
        btn.setOnClickListener {
            val intent: Intent = Intent(this, MenuAdmin::class.java)
            startActivity(intent)
        }
    }
}

