package org.setu.barberportfolio

import android.os.Bundle
import android.util.Patterns
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import timber.log.Timber

class SignupActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        AppData.initialize(this)
        setContentView(R.layout.activity_signup)

        val email = findViewById<EditText>(R.id.signupEmail)
        val password = findViewById<EditText>(R.id.signupPassword)
        val confirm = findViewById<EditText>(R.id.signupConfirm)

        findViewById<Button>(R.id.signupButton).setOnClickListener {
            val e = email.text.toString().trim()
            val p = password.text.toString()
            val c = confirm.text.toString()

            when {
                !Patterns.EMAIL_ADDRESS.matcher(e).matches() ->
                    email.error = "Enter a valid email"
                p.length < 6 ->
                    password.error = "At least 6 characters"
                p != c ->
                    confirm.error = "Passwords do not match"
                else -> {
                    val user = AppData.users.register(e, p)
                    if (user == null) {
                        email.error = "Email already registered"
                    } else {
                        Timber.d("Registered user id=${user.id}")
                        Toast.makeText(this, "Account created. Please log in.", Toast.LENGTH_SHORT).show()
                        finish()
                    }
                }
            }
        }

        findViewById<TextView>(R.id.goLoginText).setOnClickListener { finish() }
    }
}