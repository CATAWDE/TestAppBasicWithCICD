package com.example.myapplication

import android.Manifest
import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.widget.Toolbar
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout

class MainActivity : AppCompatActivity() {
    private val TAG = "ActivityLifecycle"
    lateinit var tvText: TextView
    lateinit var tvButton: Button
    lateinit var tvButtonTwo: Button

    // 1. Register the permission launcher
    private val requestPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted: Boolean ->
        Log.d(TAG, "Permission granted: $isGranted")
    }


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        /*************************************
        //Change Status Bar color
        window.statusBarColor = Color.RED

        //Light icons (white)
        WindowInsetsControllerCompat(window, window.decorView)
            .isAppearanceLightStatusBars = false
        *************************************/


        setContentView(R.layout.activity_main)


        val toolbar = findViewById< Toolbar>(R.id.myToolbar)
        toolbar.setBackgroundColor(Color.CYAN)
        tvButton = findViewById<Button>(R.id.buttonOne)
        tvButtonTwo = findViewById<Button>(R.id.buttonTwo)



        ViewCompat.setOnApplyWindowInsetsListener(
            findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.
            getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        clickListner()
        Log.d(TAG, "onCreate() called")
    }

    private fun clickListner() {
        tvButton.setOnClickListener {
            val intentCheck = Intent(this, SecondActivity::class.java)
            startActivity(intentCheck)
        }
        tvButtonTwo.setOnClickListener {
            val intentCheck = Intent(this, DialogThemedActivity::class.java)
            startActivity(intentCheck)

          //  requestPermissionLauncher.launch(Manifest.permission.CAMERA)

        }
    }


    override fun onStart() {
        super.onStart()
        Log.d(TAG, "onStart() called")
    }


    override fun onResume() {
        super.onResume()
        Log.d(TAG, "onResume() called")
    }


    override fun onPause() {
        super.onPause()
        Log.d(TAG, "onPause() called")
    }


    override fun onStop() {
        super.onStop()
        Log.d(TAG, "onStop() called")
    }

    override fun onRestart() {
        super.onRestart()
        Log.d(TAG, "onRestart() called")
    }


    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "onDestroy() called")
    }
}