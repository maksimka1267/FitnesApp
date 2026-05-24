package com.example.fitnessapp.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.fitnessapp.R
import com.example.fitnessapp.data.FakeDatabase
import com.example.fitnessapp.data.SessionManager

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)
        val session = SessionManager(this)

        if (session.getUser() != null) {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }
        val email = findViewById<EditText>(R.id.emailInput)
        val password = findViewById<EditText>(R.id.passwordInput)
        val loginBtn = findViewById<Button>(R.id.loginBtn)
        val registerBtn = findViewById<Button>(R.id.goRegisterBtn)

        loginBtn.setOnClickListener {

            val userEmail = email.text.toString()
            val userPassword = password.text.toString()

            val success = FakeDatabase.login(
                userEmail,
                userPassword
            )

            if (success) {

                val session = SessionManager(this)
                session.saveUser(userEmail)

                startActivity(Intent(this, MainActivity::class.java))
                finish()

            } else {

                Toast.makeText(
                    this,
                    "Wrong email or password",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
        registerBtn.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }
    }
}