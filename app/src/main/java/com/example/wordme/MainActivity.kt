package com.example.wordme

import android.content.Context
import android.os.Bundle
import android.view.View
import android.view.inputmethod.InputMethodManager
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import android.text.Spannable
import android.text.SpannableString
import android.text.style.ForegroundColorSpan

class MainActivity : AppCompatActivity() {

    private lateinit var wordToGuess: String
    private var guessCount = 0
    private var streak = 0
    private var bestStreak = 0
    private var roundOver = false

    private lateinit var etGuess: EditText
    private lateinit var btnAction: Button
    private lateinit var tvStreak: TextView

    private lateinit var tvChancesLeft: TextView
    private lateinit var tvCelebration: TextView
    private lateinit var tvTargetWord: TextView
    private lateinit var guessViews: List<TextView>
    private lateinit var checkViews: List<TextView>

    companion object {
        private const val PREFS_NAME = "wordme_prefs"
        private const val KEY_BEST_STREAK = "best_streak"
        private const val MAX_GUESSES = 3
        private const val WORD_LENGTH = 4
        private const val GREEN = 0xFF2E7D32.toInt()   // right letter, right place
        private const val AMBER = 0xFFF9A825.toInt()   // right letter, wrong place
        private const val RED = 0xFFC62828.toInt()     // letter not in the word
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etGuess = findViewById(R.id.etGuess)
        btnAction = findViewById(R.id.btnAction)
        tvStreak = findViewById(R.id.tvStreak)
        tvChancesLeft = findViewById(R.id.tvChancesLeft)
        tvCelebration = findViewById(R.id.tvCelebration)
        tvTargetWord = findViewById(R.id.tvTargetWord)

        guessViews = listOf(
            findViewById(R.id.tvGuess1),
            findViewById(R.id.tvGuess2),
            findViewById(R.id.tvGuess3)
        )
        checkViews = listOf(
            findViewById(R.id.tvCheck1),
            findViewById(R.id.tvCheck2),
            findViewById(R.id.tvCheck3)
        )

        // Additional feature: best streak survives closing the app
        bestStreak = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .getInt(KEY_BEST_STREAK, 0)

        updateStreakLabel()
        startNewRound()

        btnAction.setOnClickListener {
            if (roundOver) startNewRound() else submitGuess()
        }
    }

    private fun startNewRound() {
        wordToGuess = FourLetterWordList.getRandomFourLetterWord()
        guessCount = 0
        roundOver = false

        for (i in 0 until MAX_GUESSES) {
            guessViews[i].text = ""
            checkViews[i].text = ""
        }
        updateChancesLabel()

        tvCelebration.visibility = View.GONE
        tvTargetWord.visibility = View.GONE
        tvTargetWord.text = ""

        etGuess.setText("")
        etGuess.isEnabled = true
        btnAction.text = "GUESS!"
    }

    private fun submitGuess() {
        val guess = etGuess.text.toString().trim().uppercase()

        // Stretch feature: error message on an invalid guess
        if (guess.length != WORD_LENGTH) {
            Toast.makeText(this, "Your guess must be exactly 4 letters", Toast.LENGTH_SHORT).show()
            return
        }
        if (!guess.all { it in 'A'..'Z' }) {
            Toast.makeText(this, "Letters A–Z only, please", Toast.LENGTH_SHORT).show()
            return
        }

        val result = checkGuess(guess)
        guessViews[guessCount].text = guess
        checkViews[guessCount].text = colorizeGuess(guess, result)
        guessCount++
        updateChancesLabel()

        etGuess.setText("")
        hideKeyboard()

        when {
            guess == wordToGuess -> endRound(won = true)
            guessCount == MAX_GUESSES -> endRound(won = false)
        }
    }

    private fun endRound(won: Boolean) {
        roundOver = true
        etGuess.isEnabled = false
        btnAction.text = "PLAY AGAIN"

        // Required feature: reveal the target word once the round is over
        tvTargetWord.text = wordToGuess
        tvTargetWord.setTextColor(if (won) GREEN else RED)
        tvTargetWord.visibility = View.VISIBLE

        if (won) {
            // Stretch feature: visual change after guessing the correct word
            tvCelebration.visibility = View.VISIBLE
            tvCelebration.scaleX = 0f
            tvCelebration.scaleY = 0f
            tvCelebration.animate().scaleX(1f).scaleY(1f).setDuration(450).start()

            streak++
            if (streak > bestStreak) {
                bestStreak = streak
                getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
                    .edit()
                    .putInt(KEY_BEST_STREAK, bestStreak)
                    .apply()
            }
        } else {
            streak = 0
            Toast.makeText(this, "Out of guesses! The word was $wordToGuess", Toast.LENGTH_LONG).show()
        }

        updateStreakLabel()
    }

    // Stretch feature: streak record
    private fun updateStreakLabel() {
        tvStreak.text = "Streak: $streak    |    Best: $bestStreak"
    }

    private fun hideKeyboard() {
        val imm = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
        imm.hideSoftInputFromWindow(etGuess.windowToken, 0)
        etGuess.clearFocus()
    }

    /**
     * Parameters / Fields:
     *   wordToGuess : String - the target word the user is trying to guess
     *   guess : String - what the user entered as their guess
     *
     * Returns a String of 'O', '+', and 'X', where:
     *   'O' represents the right letter in the right place
     *   '+' represents the right letter in the wrong place
     *   'X' represents a letter not in the target word
     */
    // Colors each letter of the guess based on its correctness
    private fun colorizeGuess(guess: String, result: String): SpannableString {
        val spannable = SpannableString(guess)
        for (i in guess.indices) {
            val color = when (result[i]) {
                'O' -> GREEN
                '+' -> AMBER
                else -> RED
            }
            spannable.setSpan(
                ForegroundColorSpan(color),
                i, i + 1,
                Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
            )
        }
        return spannable
    }

    // Visual count of remaining guesses: ●●● -> ●●○ -> ●○○
    private fun updateChancesLabel() {
        val left = MAX_GUESSES - guessCount
        val dots = "●".repeat(left) + "○".repeat(MAX_GUESSES - left)
        tvChancesLeft.text = "Guesses left: $dots"
        tvChancesLeft.setTextColor(if (left == 0) RED else GREEN)
    }
    private fun checkGuess(guess: String): String {
        var result = ""
        for (i in 0..3) {
            if (guess[i] == wordToGuess[i]) {
                result += "O"
            } else if (guess[i] in wordToGuess) {
                result += "+"
            } else {
                result += "X"
            }
        }
        return result
    }
}