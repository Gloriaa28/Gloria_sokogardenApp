package com.example.gloria_sokogardenapp

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.RecyclerView
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.MobileAds

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        //code comes here
        MobileAds.initialize(applicationContext)

        val adView : AdView = findViewById(R.id.adview)
        val adRequest = AdRequest.Builder().build()

        adView.loadAd(adRequest)
        //signup btn
        val signUpBtn : Button = findViewById(R.id.signup)
        signUpBtn.setOnClickListener {
            val intent = Intent(applicationContext, SignUpActivity::class.java)
            startActivity(intent)

        }
        //end of signup btn

        //signin btn
        val signInBtn : Button = findViewById(R.id.signin)
        signInBtn.setOnClickListener {
            val intent = Intent(applicationContext, SignInActivity::class.java)
            startActivity(intent)
        }
        //end of signin btn

        //contact us btn
        val contactUsBtn : Button = findViewById(R.id.contact)
        contactUsBtn.setOnClickListener {
            val intent = Intent(applicationContext, ContactUsActivity::class.java)
            startActivity(intent)

        }
        //end of contactus btn
            //about us btn
        val aboutBtn : Button = findViewById(R.id.about)
        aboutBtn.setOnClickListener {
            val intent = Intent(applicationContext, AboutUsActivity::class.java)
            startActivity(intent)
        }
      //end of about btn

        val prefs = getSharedPreferences("user_session",MODE_PRIVATE)
        val username = prefs.getString("username","")

        val usernameTXt : TextView =findViewById(R.id.username_txt)
        val logoutBtn : Button = findViewById(R.id.logout)
        logoutBtn.setOnClickListener {
            getSharedPreferences("user_session",MODE_PRIVATE).edit().clear().apply()
            recreate()
        }
        if (username != ""){
          usernameTXt.text = "Welcome $username"
          signInBtn.visibility =View.GONE
          signUpBtn.visibility =View.GONE

        }else {
            usernameTXt.visibility =View.GONE
            signUpBtn.visibility =View.VISIBLE
            signInBtn.visibility = View.VISIBLE
            logoutBtn.visibility =View.GONE
        }

        //find views
        val progressBar : ProgressBar = findViewById(R.id.progress_bar)
        val recyclerView : RecyclerView = findViewById(R.id.recycler_view)

        //api endpoint for get products
        val api = "https://gloria.alwaysdata.net/api/get_products"

        //use helper to fetch the products from the api
        val helper = ApiHelper(applicationContext)
        helper.loadProducts(api,recyclerView,progressBar)



    }

}