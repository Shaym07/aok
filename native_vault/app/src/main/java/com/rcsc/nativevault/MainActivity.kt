package com.rcsc.nativevault

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast

class MainActivity : AppCompatActivity() {

    // Native method declaration
    external fun checkLicense(key: String): String

    companion object {
        init {
            System.loadLibrary("native-lib")
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val inputEditText = findViewById<EditText>(R.id.licenseInput)
        val verifyButton = findViewById<Button>(R.id.verifyButton)
        val resultTextView = findViewById<TextView>(R.id.resultLabel)

        verifyButton.setOnClickListener {
            val userInput = inputEditText.text.toString()
            if (userInput.isEmpty()) {
                Toast.makeText(this, "Please enter a license key", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val result = checkLicense(userInput)

            if (result != "INVALID") {
                resultTextView.text = "License Verified!\nFlag: $result"
                resultTextView.setTextColor(getColor(android.R.color.holo_green_light))
            } else {
                resultTextView.text = "Incorrect License Key"
                resultTextView.setTextColor(getColor(android.R.color.holo_red_light))
            }
        }
    }
}
