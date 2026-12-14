package com.example.myapplication

import android.os.Bundle
import android.os.PersistableBundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class DialogThemedActivity: AppCompatActivity() {

    lateinit var mImageView: ImageView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dialogtheme)

        mImageView= findViewById<ImageView>(R.id.imageCross)

        clickListener()
    }

    private fun clickListener(){
        mImageView.setOnClickListener {
            finish()
        }
    }
}