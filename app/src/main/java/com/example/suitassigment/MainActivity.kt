package com.example.suitassigment

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.suitassigment.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT)
        )

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { view, insets ->
            val bars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.ime()
            )
            view.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }
        binding.btnCheck.setOnClickListener {
            val sentence = binding.txtPalindrome.text.toString()

            if (sentence.isBlank()) {
                binding.txtPalindrome.error = "Masukkan kalimat"
                return@setOnClickListener
            }

            val result = isPalindrome(sentence)

            val message = if (result) {
                "isPalindrome"
            } else {
                "not palindrome"
            }

            AlertDialog.Builder(this)
                .setMessage(message)
                .setPositiveButton("OK", null)
                .show()
        }

        binding.btnNext.setOnClickListener {
            val name = binding.txtName.text.toString().trim()

            if (name.isEmpty()) {
                binding.txtName.error = "Masukkan nama"
                return@setOnClickListener
            }

            val intent = Intent(
                this,
                WelcomeActivity::class.java
            )
            intent.putExtra("EXTRA_NAME", name)
            startActivity(intent)
        }
    }

    private fun isPalindrome(sentence: String): Boolean {
        val cleanText = sentence
            .lowercase()
            .filter { it.isLetterOrDigit() }

        return cleanText.isNotEmpty() &&
                cleanText == cleanText.reversed()
    }
}