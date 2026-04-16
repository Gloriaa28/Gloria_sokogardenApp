package com.example.gloria_sokogardenapp

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ContactUsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_contact_us)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        //code comes here

        //callBtn
        val callBtn : Button = findViewById(R.id.call_btn)
        callBtn.setOnClickListener {
            val intent = Intent(Intent.ACTION_DIAL, Uri.parse("Tel:0111313322"))
            startActivity(intent)
        }
        //end of callBtn

        //textBtn
        val textBtn : Button = findViewById(R.id.text_btn)
        textBtn.setOnClickListener {
            val intent = Intent(Intent.ACTION_SENDTO).apply{
                data = Uri.parse("sms to:0111313322")
                putExtra("sms_body","Hello this is a test message")
            }
            startActivity(intent)
        }
        //end of textBtn
        //whatsappBtn
        val whatsappBtn : Button = findViewById(R.id.whatapp_btn)
        whatsappBtn.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://wa.me/254111313322"))
            startActivity(intent)
        }
        //end of whatsappBtn
    }
}