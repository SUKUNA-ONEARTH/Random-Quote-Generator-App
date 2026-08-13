package com.example.ramdomquoteapp

import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.view.View
import android.view.animation.AlphaAnimation
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    // Simple data class to hold quote information
    private data class Quote(val text: String, val author: String)
    
    // Data class to hold theme colors for dynamic UI updates
    private data class AppTheme(val startColor: Int, val endColor: Int, val primaryColor: Int)

    private val quotes = listOf(
        Quote("The only way to do great work is to love what you do.", "Steve Jobs"),
        Quote("Success is not final, failure is not fatal: it is the courage to continue that counts.", "Winston Churchill"),
        Quote("Believe you can and you're halfway there.", "Theodore Roosevelt"),
        Quote("The future belongs to those who believe in the beauty of their dreams.", "Eleanor Roosevelt"),
        Quote("It does not matter how slowly you go as long as you do not stop.", "Confucius"),
        Quote("Everything you've ever wanted is on the other side of fear.", "George Addair"),
        Quote("Hardships often prepare ordinary people for an extraordinary destiny.", "C.S. Lewis"),
        Quote("The only limit to our realization of tomorrow will be our doubts of today.", "Franklin D. Roosevelt"),
        Quote("Do what you can, with what you have, where you are.", "Theodore Roosevelt"),
        Quote("The best way to predict the future is to create it.", "Abraham Lincoln"),
        Quote("The mind is everything. What you think you become.", "Buddha"),
        Quote("Don't watch the clock; do what it does. Keep going.", "Sam Levenson"),
        Quote("Keep your face always toward the sunshine—and shadows will fall behind you.", "Walt Whitman"),
        Quote("Happiness is not something readymade. It comes from your own actions.", "Dalai Lama")
    )

    private lateinit var themes: List<AppTheme>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // Initialize our 10 colorful themes mapping to colors.xml
        themes = listOf(
            AppTheme(R.color.indigo_start, R.color.indigo_end, R.color.indigo_primary),
            AppTheme(R.color.emerald_start, R.color.emerald_end, R.color.emerald_primary),
            AppTheme(R.color.rose_start, R.color.rose_end, R.color.rose_primary),
            AppTheme(R.color.amber_start, R.color.amber_end, R.color.amber_primary),
            AppTheme(R.color.violet_start, R.color.violet_end, R.color.violet_primary),
            AppTheme(R.color.cyan_start, R.color.cyan_end, R.color.cyan_primary),
            AppTheme(R.color.orange_start, R.color.orange_end, R.color.orange_primary),
            AppTheme(R.color.pink_start, R.color.pink_end, R.color.pink_primary),
            AppTheme(R.color.lime_start, R.color.lime_end, R.color.lime_primary),
            AppTheme(R.color.teal_start, R.color.teal_end, R.color.teal_primary)
        )

        val mainLayout = findViewById<View>(R.id.main)
        val quoteTextView = findViewById<TextView>(R.id.quoteTextView)
        val authorTextView = findViewById<TextView>(R.id.authorTextView)
        val newQuoteButton = findViewById<Button>(R.id.newQuoteButton)

        ViewCompat.setOnApplyWindowInsetsListener(mainLayout) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Helper function to apply colors to the UI dynamically
        fun applyTheme(theme: AppTheme) {
            val start = ContextCompat.getColor(this, theme.startColor)
            val end = ContextCompat.getColor(this, theme.endColor)
            val primary = ContextCompat.getColor(this, theme.primaryColor)

            // Update background gradient
            val gradient = GradientDrawable(
                GradientDrawable.Orientation.TL_BR,
                intArrayOf(start, end)
            )
            mainLayout.background = gradient

            // Update button color with matching primary color and rounded corners
            val buttonDrawable = GradientDrawable().apply {
                shape = GradientDrawable.RECTANGLE
                cornerRadius = 30f * resources.displayMetrics.density 
                setColor(primary)
            }
            newQuoteButton.background = buttonDrawable
        }

        fun showRandomQuote(animate: Boolean = true) {
            val randomQuote = quotes[Random.nextInt(quotes.size)]
            val randomTheme = themes[Random.nextInt(themes.size)]

            // Change colors along with the quote
            applyTheme(randomTheme)

            if (animate) {
                val fadeOut = AlphaAnimation(1f, 0f).apply {
                    duration = 300
                    fillAfter = true
                }
                
                val fadeIn = AlphaAnimation(0f, 1f).apply {
                    duration = 500
                }

                fadeOut.setAnimationListener(object : android.view.animation.Animation.AnimationListener {
                    override fun onAnimationStart(animation: android.view.animation.Animation?) {}
                    override fun onAnimationRepeat(animation: android.view.animation.Animation?) {}
                    override fun onAnimationEnd(animation: android.view.animation.Animation?) {
                        // Update text when it is invisible
                        quoteTextView.text = getString(R.string.quote_placeholder, randomQuote.text)
                        authorTextView.text = getString(R.string.author_placeholder, randomQuote.author)
                        
                        // Fade text back in
                        quoteTextView.startAnimation(fadeIn)
                        authorTextView.startAnimation(fadeIn)
                    }
                })
                
                quoteTextView.startAnimation(fadeOut)
                authorTextView.startAnimation(fadeOut)
            } else {
                quoteTextView.text = getString(R.string.quote_placeholder, randomQuote.text)
                authorTextView.text = getString(R.string.author_placeholder, randomQuote.author)
            }
        }

        // Show a random colorful quote when the app starts
        showRandomQuote(animate = false)

        // Show a new colorful quote whenever the button is clicked
        newQuoteButton.setOnClickListener {
            showRandomQuote(animate = true)
        }
    }
}
