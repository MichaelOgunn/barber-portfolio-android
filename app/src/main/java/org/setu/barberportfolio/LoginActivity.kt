package org.setu.barberportfolio

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import timber.log.Timber

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        AppData.initialize(this)

        val prefs = getSharedPreferences("session", MODE_PRIVATE)
        if (prefs.getLong("userId", -1L) != -1L) {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
            return
        }

        setContentView(R.layout.activity_login)

        val email = findViewById<EditText>(R.id.loginEmail)
        val password = findViewById<EditText>(R.id.loginPassword)

        findViewById<Button>(R.id.loginButton).setOnClickListener {
            val user = AppData.users.login(
                email.text.toString(),
                password.text.toString()
            )
            if (user == null) {
                password.error = "Wrong email or password"
            } else {
                Timber.d("Logged in user id=${user.id}")
                prefs.edit()
                    .putLong("userId", user.id)
                    .putString("email", user.email)
                    .apply()
                Timber.d("Logged in user id=${user.id}")
                AppData.openCuts(this, user.id)
                prefs.edit()
                startActivity(Intent(this, MainActivity::class.java))
                finish()
            }
        }

        findViewById<TextView>(R.id.goSignupText).setOnClickListener {
            startActivity(Intent(this, SignupActivity::class.java))
        }
    }
}