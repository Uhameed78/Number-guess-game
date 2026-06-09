package com.example.numberguessgame

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.TextView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val randomNumber = (1..100).random()
        var guessCount   = 0
        Log.d("", "Random number: $randomNumber")

        val edtGuess = findViewById<EditText>(R.id.edtGuess)
        val btnGuess = findViewById<Button>(R.id.btnGuess)
        val tvResult = findViewById<TextView>(R.id.tvResult)

        btnGuess.setOnClickListener {

            // Check if player already lost
            if (guessCount >= 5) {
                tvResult.text = "Game over! You have no guesses left."
                Log.d("", "Game already over")
                return@setOnClickListener
            }

            val guess = edtGuess.text.toString().toIntOrNull()

            if (guess == null) {
                tvResult.text = "Please enter a valid number!"
                return@setOnClickListener
            }

            // Increment guess counter every time button is clicked
            guessCount++
            val guessesLeft = 5 - guessCount
            Log.d("", "Guess $guessCount: $guess")

            val message = when {
                guess == randomNumber ->
                    "Correct! You got it in $guessCount guess(es)!"

                guessCount >= 5 ->
                    "Game over! The number was $randomNumber."

                guess < randomNumber ->
                    "Too low! $guessesLeft guess(es) left."

                else ->
                    "Too high! $guessesLeft guess(es) left."
            }

            tvResult.text = message
            Log.d("", "Result: $message")

            // Disable button when game is over
            if (guess == randomNumber || guessCount >= 5) {
                btnGuess.isEnabled = false
                btnGuess.alpha     = 0.5f
            }
        }
    }
}