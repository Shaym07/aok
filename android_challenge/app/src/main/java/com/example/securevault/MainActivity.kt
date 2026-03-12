package com.example.securevault

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val inputEditText = findViewById<EditText>(R.id.keyInput)
        val unlockButton = findViewById<Button>(R.id.unlockButton)
        val statusTextView = findViewById<TextView>(R.id.statusLabel)

        unlockButton.setOnClickListener {
            val userInput = inputEditText.text.toString()

            if (KeyValidator.validate(userInput)) {
                val flag = SecretManager.getFlag(KeyValidator.getEncryptionKey())
                statusTextView.text = "Vault Unlocked!\nFlag: $flag"
                Toast.makeText(this, "Welcome, Admin!", Toast.LENGTH_SHORT).show()
            } else {
                statusTextView.text = "Access Denied: Invalid Key"
                Toast.makeText(this, "Wrong Key!", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
