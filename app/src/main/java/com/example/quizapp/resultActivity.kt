package com.example.quizapp

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class resultActivity : AppCompatActivity() {
    private lateinit var tv_username: TextView
    private lateinit var tv_score: TextView
    private lateinit var btn_finsh: Button


    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_result)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        tv_username = findViewById(R.id.tv_username)
        tv_score = findViewById(R.id.tv_score)
        btn_finsh = findViewById(R.id.btn_finsh)

        window.decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_FULLSCREEN



        val username = intent.getStringExtra(Costant.USER_NAME)
        tv_username.text = username
        val totalQuestion = intent.getIntExtra(Costant.TOTAL_QUESTIONS,0)
        val correctAnswer = intent.getIntExtra(Costant.CORRECT_ANSWERS,0)

        tv_score.text = "Your score is $correctAnswer out of $totalQuestion"

        btn_finsh.setOnClickListener{
            startActivity(Intent(this,MainActivity::class.java))
            finish()
        }
    }
}