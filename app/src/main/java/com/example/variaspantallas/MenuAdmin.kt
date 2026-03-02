package com.example.variaspantallas

import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import androidx.activity.ComponentActivity

class MenuAdmin : ComponentActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.menu_admin)

        val imgButton: ImageButton = findViewById(R.id.imageButton)
        imgButton.setOnClickListener {
            val intent : Intent = Intent(this, QrADMIN::class.java)
            startActivity(intent)
        }

        val imgButton2: ImageButton = findViewById(R.id.imageButton2)
        imgButton2.setOnClickListener {
            val intent : Intent = Intent(this, camaraADMIN::class.java)
            startActivity(intent)
        }

        val imgButton3: ImageButton = findViewById(R.id.imageButton3)
        imgButton3.setOnClickListener {
            val intent : Intent = Intent(this, TecnicosADMIN::class.java)
            startActivity(intent)
        }
        val imgButton4: ImageButton = findViewById(R.id.imageButton4)
        imgButton4.setOnClickListener {
            val intent : Intent = Intent(this, GpsADMIN::class.java)
            startActivity(intent)
        }
        val imgButton5: ImageButton = findViewById(R.id.imageButton5)
        imgButton5.setOnClickListener {
            val intent : Intent = Intent(this, AgendaADMIN::class.java)
            startActivity(intent)
        }

    }

}
