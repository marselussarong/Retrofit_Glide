package com.example.retrofitglide

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide

class DetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)


        val name = intent.getStringExtra("EXTRA_NAME")
        val image = intent.getStringExtra("EXTRA_IMAGE")


        val tvName: TextView = findViewById(R.id.tvDetailName)
        val imgDetail: ImageView = findViewById(R.id.imgDetailAvatar)

        tvName.text = name

        if (image != null) {
            Glide.with(this).load(image).into(imgDetail)
        }
    }
}