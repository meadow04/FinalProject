package com.example.cointoss

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class FlipActivity : AppCompatActivity() {

    private lateinit var coinImage: ImageView
    private lateinit var resultText: TextView
    private lateinit var flipButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_flip)

        try {
            coinImage = findViewById(R.id.coinImage)
            resultText = findViewById(R.id.resultText)
            flipButton = findViewById(R.id.flipButton)

            // Try to load head image, show error if not found
            try {
                coinImage.setImageResource(R.drawable.heads)
            } catch (e: Exception) {
                Toast.makeText(this, "Head image not found", Toast.LENGTH_LONG).show()
            }

            flipButton.setOnClickListener {
                flipCoin()
            }
        } catch (e: Exception) {
            Toast.makeText(this, "Error: ${e.message}", Toast.LENGTH_LONG).show()
        }
    }

    private fun flipCoin() {
        val result = Random.nextInt(2)

        try {
            if (result == 0) {
                coinImage.setImageResource(R.drawable.heads)
                resultText.text = "HEADS!"
            } else {
                coinImage.setImageResource(R.drawable.tails)
                resultText.text = "TAILS!"
            }
        } catch (e: Exception) {
            resultText.text = "Error: Images missing"
        }
    }
}